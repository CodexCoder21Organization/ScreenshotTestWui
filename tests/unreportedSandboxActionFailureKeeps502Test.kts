@file:WithArtifact("screenshottest.wui.buildMaven()")
@file:WithArtifact("screenshottest.api:screenshottest-api:0.0.3")
@file:WithArtifact("org.eclipse.jetty:jetty-server:11.0.20")
@file:WithArtifact("org.eclipse.jetty:jetty-servlet:11.0.20")
@file:WithArtifact("org.eclipse.jetty:jetty-http:11.0.20")
@file:WithArtifact("org.eclipse.jetty:jetty-io:11.0.20")
@file:WithArtifact("org.eclipse.jetty:jetty-util:11.0.20")
@file:WithArtifact("org.eclipse.jetty:jetty-security:11.0.20")
@file:WithArtifact("jakarta.servlet:jakarta.servlet-api:5.0.0")
@file:WithArtifact("org.json:json:20250517")
@file:WithArtifact("community.kotlin.clocks.simple:community-kotlin-clocks-simple:0.0.11")
@file:WithArtifact("community.kotlin.clocks.hierarchical:community-kotlin-clocks-hierarchical:0.0.6")
@file:WithArtifact("org.jetbrains.kotlin:kotlin-stdlib:1.9.22")
@file:WithArtifact("org.jetbrains.kotlin:kotlin-stdlib-jdk7:1.9.22")
@file:WithArtifact("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.9.22")
@file:WithArtifact("org.jetbrains.kotlin:kotlin-test:1.9.22")
@file:WithArtifact("org.slf4j:slf4j-api:1.7.36")
@file:WithArtifact("org.slf4j:slf4j-simple:2.0.9")
@file:WithArtifact("foundation.url:protocol:0.0.1512")
@file:WithArtifact("screenshottest.embedded:screenshottest-embedded:0.0.26")
@file:WithArtifact("com.squareup.okio:okio-jvm:3.4.0")
@file:WithArtifact("com.squareup.okio:okio-fakefilesystem-jvm:3.4.0")
@file:WithArtifact("org.jetbrains.kotlinx:kotlinx-datetime-jvm:0.4.0")
@file:WithArtifact("algebraic.effects.v1.runtime:algebraic-effects-v1-runtime:0.0.4")
package screenshottest.wui

import build.kotlin.withartifact.WithArtifact
import community.kotlin.clocks.simple.ManualClock
import foundation.url.protocol.sandbox.SandboxException
import screenshottest.api.ScreenshotTestApi
import screenshottest.embedded.ScreenshotTestEmbeddedService
import screenshottest.embedded.RenderExecutor
import screenshottest.embedded.RenderRequest
import okio.fakefilesystem.FakeFileSystem
import okio.Path.Companion.toPath
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.atomic.AtomicInteger
import kotlin.test.assertEquals

/** A legacy transport diagnostic must not be interpreted as a service-reported exception type. */
fun unreportedSandboxActionFailureKeeps502Test() {
    val storage = FakeFileSystem()
    try {
        val clock = ManualClock(1_735_689_600_000L)
        val service = ScreenshotTestEmbeddedService(storage, "/screenshots".toPath(), object : RenderExecutor {
            override fun render(request: RenderRequest, onLog: (String) -> Unit) {
                error("This action test must not start a renderer.")
            }
        }, clock)
        val actions = AtomicInteger()
        // Current service failures carry a class report. Inject the legacy transport form at the
        // public dependency boundary; its page reads still use the real embedded service.
        val api = object : ScreenshotTestApi by service {
            override fun setMaxWorkers(maxWorkers: Int) {
                actions.incrementAndGet()
                throw SandboxException("diagnostic: java.lang.IllegalArgumentException appears only in transport text.", null)
            }
        }
        val server = createServer(0, api, clock)
        try {
            server.start()
            val port = (server.connectors[0] as org.eclipse.jetty.server.ServerConnector).localPort
            val connection = URL("http://127.0.0.1:$port/workers/max").openConnection() as HttpURLConnection
            try {
                connection.connectTimeout = 10_000
                connection.readTimeout = 10_000
                connection.instanceFollowRedirects = false
                connection.requestMethod = "POST"
                connection.doOutput = true
                connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
                connection.outputStream.use { it.write("maxWorkers=5".toByteArray(Charsets.UTF_8)) }
                val status = connection.responseCode
                val body = (if (status < 400) connection.inputStream else connection.errorStream)
                    .bufferedReader().use { it.readText() }
                assertEquals(502, status, body)
                assertEquals(null, connection.getHeaderField("Location"))
                assertEquals(
                    "The screenshot service failed to set max workers to 5: diagnostic: java.lang.IllegalArgumentException appears only in transport text.",
                    body.substringAfter("<span class=\"banner-text\">").substringBefore("</span>"),
                )
                assertEquals(1, actions.get())
            } finally { connection.disconnect() }
        } finally { server.stop() }
    } finally { storage.checkNoOpenFiles() }
}
