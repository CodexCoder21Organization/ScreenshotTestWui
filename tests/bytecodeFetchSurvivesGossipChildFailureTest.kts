@file:WithArtifact("foundation.url:resolver:0.0.1408")
@file:WithArtifact("foundation.url:protocol:0.0.1512")
@file:WithArtifact("org.jetbrains.kotlin:kotlin-stdlib:1.9.22")
@file:WithArtifact("org.jetbrains.kotlin:kotlin-test:1.9.22")
@file:WithArtifact("build.kotlin.annotations:build-kotlin-annotations:0.0.4")
package screenshottest.wui

import build.kotlin.withartifact.WithArtifact
import foundation.url.protocol.EffectPropagator
import foundation.url.protocol.GossipProtocol
import foundation.url.protocol.Libp2pPeer
import foundation.url.protocol.Libp2pRpcController
import foundation.url.protocol.Libp2pRpcProtocol
import foundation.url.protocol.RpcRequestHandler
import foundation.url.protocol.UnifiedRpcProtocolBinding
import foundation.url.protocol.sandbox.BytecodeProtocol
import foundation.url.protocol.sandbox.BytecodeResponse
import foundation.url.resolver.UrlProtocol2
import io.libp2p.core.Connection
import io.libp2p.core.P2PChannel
import io.libp2p.core.dsl.host
import io.libp2p.core.multistream.ProtocolBinding
import io.libp2p.core.multistream.ProtocolDescriptor
import io.libp2p.core.mux.StreamMuxerProtocol
import io.libp2p.security.noise.NoiseXXSecureChannel
import io.libp2p.transport.tcp.TcpTransport
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

// The measured healthy run took 24.6 seconds; 60 seconds gives more than 2x headroom.
@build.kotlin.annotations.Timeout(60)
fun bytecodeFetchSurvivesGossipChildFailureTest() {
    val entered = CountDownLatch(1)
    val release = CountDownLatch(1)
    val bytecodeRequests = AtomicInteger()
    val refusedChildren = AtomicInteger()
    val connectionWithBytecode = AtomicReference<Connection>()
    val expected = byteArrayOf(1, 2, 3, 4)
    val rpcBinding = UnifiedRpcProtocolBinding(object : RpcRequestHandler {
        override suspend fun handleRequest(
            request: Libp2pRpcProtocol.RpcRequest,
            effectHandler: EffectPropagator
        ): Libp2pRpcProtocol.RpcResponse {
            check(request.method == BytecodeProtocol.METHOD_BYTECODE_REQUEST)
            bytecodeRequests.incrementAndGet()
            entered.countDown()
            check(release.await(20, TimeUnit.SECONDS)) { "Test did not release bytecode reply" }
            return Libp2pRpcProtocol.RpcResponse.success(
                request.id,
                BytecodeProtocol.createBinaryResponse(expected, "fixture.Implementation")
            )
        }
    })
    // A real TCP/Noise peer accepts gossip as current servers do. Its frames use the real RPC binding.
    val rawServer = host {
        transports { add(::TcpTransport) }
        secureChannels { add(::NoiseXXSecureChannel) }
        muxers { add(StreamMuxerProtocol.getYamux()) }
        network { listen("/ip4/127.0.0.1/tcp/0") }
        protocols {
            add(object : ProtocolBinding<Libp2pRpcController> {
                override val protocolDescriptor = ProtocolDescriptor(listOf(
                    GossipProtocol.PROTOCOL_ID,
                    Libp2pRpcProtocol.PROTOCOL_ID_V11,
                    Libp2pRpcProtocol.PROTOCOL_ID
                ))
                override fun initChannel(ch: P2PChannel, selectedProtocol: String) =
                    rpcBinding.initChannel(ch, selectedProtocol)
            })
        }
    }
    // Refuse only new children on the connection whose bytecode reply is already in flight.
    rawServer.addStreamVisitor { child ->
        if (child.connection === connectionWithBytecode.get()) {
            refusedChildren.incrementAndGet()
            child.reset()
        }
    }
    val server = rpcBinding.withHostLifecycle(rawServer)
    var client: UrlProtocol2? = null
    val worker = Executors.newSingleThreadExecutor()
    try {
        server.start().get(10, TimeUnit.SECONDS)
        val peer = Libp2pPeer.remote(
            server.peerId.toBase58(),
            server.listenAddresses().map { it.toString() },
            listOf("bytecode-close-fixture")
        )
        val node = UrlProtocol2(bootstrapPeers = listOf(peer), eagerlyJoinNetwork = false)
        client = node
        node.joinNetwork()
        node.awaitGossipIdle().get(10, TimeUnit.SECONDS)
        val pending = worker.submit<Result<BytecodeResponse>> {
            try {
                Result.success(node.requestBytecodeFromPeer(peer, "bytecode-close-fixture", null))
            } catch (failure: Exception) {
                Result.failure(failure)
            }
        }
        check(entered.await(10, TimeUnit.SECONDS)) { "Bytecode request did not reach local provider" }
        val originalConnection = server.network.connections.single()
        connectionWithBytecode.set(originalConnection)
        node.broadcastAnnouncement(
            "url://announcement-fixture/", "announcement-fixture", node.getPeerId(),
            emptyList(), emptyList(), emptyList(), emptyMap(), 1
        )
        node.awaitGossipIdle().get(10, TimeUnit.SECONDS)
        assertTrue(refusedChildren.get() > 0, "The server must refuse a new child on the bytecode connection")
        assertTrue(
            node.getGossipSendDiagnostics(peer.peerId).failures > 0,
            "An unrelated gossip child must actually fail while the bytecode reply is held"
        )
        assertFalse(originalConnection.closeFuture().isDone, "The original connection must survive the side failure")
        assertSame(originalConnection, server.network.connections.single())
        release.countDown()
        val reply = pending.get(10, TimeUnit.SECONDS)
        if (reply.isFailure) {
            throw AssertionError(
                "An accepted bytecode reply must survive failure of an unrelated gossip child on the same parent",
                reply.exceptionOrNull()
            )
        }
        assertEquals(1, bytecodeRequests.get(), "The provider must receive the bytecode request exactly once")
        assertContentEquals(expected, reply.getOrThrow().jarBytes)
    } finally {
        connectionWithBytecode.set(null)
        release.countDown()
        worker.shutdownNow()
        try { client?.close() } finally { server.stop().get(10, TimeUnit.SECONDS) }
    }
}
