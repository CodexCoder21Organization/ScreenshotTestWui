@KotlinBuildScript("https://tools.kotlin.build/")
@file:WithArtifact("kompile:build-kotlin-jvm:0.0.40")
package screenshottest.wui

import build.kotlin.withartifact.WithArtifact
import java.io.File
import build.kotlin.jvm.*
import build.kotlin.annotations.MavenArtifactCoordinates

val dependencies = resolveDependencies2(
    // Current resolver release and its published dependency set, used to reproduce the consumer contract.
    MavenPrebuilt2("org.eclipse.jetty:jetty-server:11.0.20", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.eclipse.jetty:jetty-servlet:11.0.20", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.eclipse.jetty:jetty-http:11.0.20", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.eclipse.jetty:jetty-io:11.0.20", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.eclipse.jetty:jetty-util:11.0.20", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.eclipse.jetty:jetty-security:11.0.20", resolveTransitiveDependencies = false),
    MavenPrebuilt2("jakarta.servlet:jakarta.servlet-api:5.0.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("foundation.url:resolver:0.0.1403", resolveTransitiveDependencies = false),
    MavenPrebuilt2("foundation.url:protocol:0.0.1493", resolveTransitiveDependencies = false),
    MavenPrebuilt2("net.javadeploy.sjvm:libSJVM-jvm:0.0.65", resolveTransitiveDependencies = false),
    MavenPrebuilt2("net.javadeploy.sjvm:avianStdlibHelper-jvm:0.0.65", resolveTransitiveDependencies = false),
    MavenPrebuilt2("net.javadeploy.sjvm:stdlibHelperCommon-jvm:0.0.65", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.ow2.asm:asm:9.7", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.ow2.asm:asm-commons:9.6", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.ow2.asm:asm-util:9.8", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.ow2.asm:asm-tree:9.6", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.clocks.simple:community-kotlin-clocks-simple:0.0.22", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.clocks.hierarchical:community-kotlin-clocks-hierarchical:0.0.6", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.rpc:protocol-api:0.0.2", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.rpc:protocol-impl:0.0.11", resolveTransitiveDependencies = false),
    MavenPrebuilt2("screenshottest.api:screenshottest-api:0.0.3", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.json:json:20231013", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.squareup.okio:okio-jvm:3.4.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlin:kotlin-stdlib:1.9.25", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlin:kotlin-stdlib-jdk7:1.8.22", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.8.22", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlin:kotlin-reflect:1.8.22", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.8.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.slf4j:slf4j-api:2.0.9", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.slf4j:slf4j-simple:2.0.9", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.libp2p:jvm-libp2p:1.3.0-codexcoder21-snapshot-54", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.google.protobuf:protobuf-java:3.25.5", resolveTransitiveDependencies = false),
    MavenPrebuilt2("tech.pegasys:noise-java:22.1.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-buffer:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec-http:4.2.10.Final", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec-http2:4.2.10.Final", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-common:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-handler:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-resolver:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-transport:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-transport-classes-epoll:4.2.10.Final", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-transport-classes-kqueue:4.2.10.Final", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-transport-native-unix-common:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.bouncycastle:bcpkix-jdk18on:1.78.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.bouncycastle:bcprov-jdk18on:1.78.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.bouncycastle:bcutil-jdk18on:1.78.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.google.guava:guava:33.3.1-jre", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.google.guava:failureaccess:1.0.2", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.observable:core-jvm:0.3.25", resolveTransitiveDependencies = false),
    MavenPrebuilt2("util.stacktrace:util-stacktrace:0.0.2", resolveTransitiveDependencies = false),
    MavenPrebuilt2("kompile.effects:kompile-effects:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.logging:community-kotlin-logging:0.0.3", resolveTransitiveDependencies = false),
    MavenPrebuilt2("util.cache.hashtofile:hash-to-file-cache:0.0.4", resolveTransitiveDependencies = false),
    MavenPrebuilt2("cache.key.builder:cache-key-builder:0.0.3", resolveTransitiveDependencies = false),
    MavenPrebuilt2("file.utils:file-utils:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("util.string:stringutils:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("resource.arena:resource-arena:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("kotlinc.diagnostic.collector:kotlinc-diagnostic-collector:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("kompile.buildrule.enhancer:kompile-buildrule-enhancer:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("refcounted:refcounted:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("util.jar:jarutils:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("kompile.interfaces.internal:kompile-interfaces-internal:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("tools.kotlin.build.compile.interfaces.executionenvironment:tools-kotlin-build-compile-interfaces-executionenvironment:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("tools.kotlin.build.compile.interfaces.diagnostics:tools-kotlin-build-compile-interfaces-diagnostics:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.coursier.bldbinary:community-kotlin-coursier-bldbinary:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.get-coursier:interface:0.0.0+481-d9800bd9-SNAPSHOT", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.get-coursier:coursier-util_2.13:2.1.30", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.get-coursier:coursier-core_2.13:2.1.30", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.get-coursier:coursier_2.13:2.1.30", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.get-coursier:coursier-cache_2.13:2.1.30", resolveTransitiveDependencies = false),
    MavenPrebuilt2("algebraic.effects.v1.runtime:algebraic-effects-v1-runtime:0.0.8", resolveTransitiveDependencies = false),
    MavenPrebuilt2("w3wallet.api:w3wallet-api:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlin:kotlin-stdlib-common:1.9.21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("VpnUrlRegistrarApiClient:vpn-url-registrar-client:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("VpnUrlRegistrarApi:vpn-url-registrar-api:0.0.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.squareup.okhttp3:okhttp:4.11.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains:annotations:23.0.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec-native-quic:4.2.10.Final", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-tcnative-boringssl-static:2.0.76.Final", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec-base:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec-compression:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec-marshalling:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlinx:kotlinx-serialization-core-jvm:1.6.2", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlinx:kotlinx-serialization-json-jvm:1.6.2", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlinx:kotlinx-coroutines-jdk8:1.7.3", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.squareup.okio:okio:3.2.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.google.guava:listenablefuture:9999.0-empty-to-avoid-conflict-with-guava", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.google.code.findbugs:jsr305:3.0.2", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.checkerframework:checker-qual:3.43.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.google.errorprone:error_prone_annotations:2.28.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.google.j2objc:j2objc-annotations:3.0.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.google.protobuf.nano:protobuf-javanano:3.0.0-alpha-5", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec-classes-quic:4.2.10.Final", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-tcnative-classes:2.0.76.Final", resolveTransitiveDependencies = false),
    MavenPrebuilt2("community.kotlin.url.resolver:cache:0.0.2", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.jetbrains.kotlinx:kotlinx-metadata-jvm:0.9.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.javaslang:javaslang:2.0.6", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.netty:netty-codec-protobuf:4.2.10.2-codexcoder21", resolveTransitiveDependencies = false),
    MavenPrebuilt2("com.github.multiformats:java-multibase:v1.1.1", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.apache.commons:commons-compress:1.28.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("io.javaslang:javaslang-match:2.0.6", resolveTransitiveDependencies = false),
    MavenPrebuilt2("commons-codec:commons-codec:1.19.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("commons-io:commons-io:2.20.0", resolveTransitiveDependencies = false),
    MavenPrebuilt2("org.apache.commons:commons-lang3:3.18.0", resolveTransitiveDependencies = false),
)

@MavenArtifactCoordinates("screenshottest.wui:screenshottest-wui:")
fun buildMaven(): File {
    return buildSimpleKotlinMavenArtifact(
        // 0.0.1: Initial release.
        //        - Minimal session gallery / diff viewer for url://screenshottest/:
        //          "/" sessions list, "/session?id=" detail with the per-key verdict
        //          table and inline actual/golden/diff thumbnails, "/image?id=&key=&kind="
        //          chunk-streamed PNG endpoint (bounded heap for the -Xmx128m WUI),
        //          and "/health".
        //        - createServer(port, api, clock) hermetic seam (community.kotlin.clocks.simple);
        //          relative "createdAt" times are anchored to the injected clock so pages are
        //          time-stable for golden-screenshot capture.
        //        - Dogfoods the ScreenshotTest service via ScreenshotFixtureServer +
        //          tests/goldenScreenshots.kts (its own committed goldens under screenshots/).
        // 0.0.2: Management UI against screenshottest-api 0.0.3 (bounded render worker pool, added in api 0.0.2).
        //        - "/" gains phase (Queued #n / Rendering / Completed / Failed), duration, and
        //          per-row Cancel / Delete actions; "/session" gains phase, queue position,
        //          started/finished/duration, and the Cancel / Delete panel.
        //        - New "/workers" page: pool status, rendering + queued tables, set max workers.
        //        - POST /session/cancel, /session/delete, /workers/max with 303 + enumerated notice
        //          on success and 400/404/409/502 error banners carrying the service's message.
        // 0.0.3: Session pages load their thumbnails promptly again.
        //        - Bump the url:// client stack to resolver 0.0.1171 / protocol 0.0.503 /
        //          libp2p snapshot-26 / SJVM 0.0.50. With SJVM 0.0.38 a page's concurrent
        //          thumbnail requests took 40-75 s each inside the sandbox, so ContainerNursery
        //          answered most of them with 503 "Read timed out".
        //        - Only DIFF keys get a diff thumbnail; the service writes no diff heatmap for
        //          MATCH keys, so that <img> always failed.
        // 0.0.4: Action errors get their documented statuses through the real url:// client.
        //        - Classify a SandboxException by the service-reported remoteExceptionClassName
        //          (IllegalArgumentException -> 400/404, IllegalStateException -> 409, else 502)
        //          and show the service's own message instead of the sandbox wrapper text.
        //        - Bump to resolver 0.0.1261 / protocol 0.0.532 / libp2p snapshot-27 / SJVM 0.0.50.
        coordinates = "screenshottest.wui:screenshottest-wui:0.0.4",
        src = File("src"),
        compileDependencies = dependencies
    )
}

fun buildSkinnyJar(): File {
    return buildMaven().jar
}

fun buildFatJar(): File {
    val manifest = Manifest("screenshottest.wui.MainKt")
    return BuildJar(manifest, dependencies.map { it.jar } + buildSkinnyJar())
}

// Test fixture: the SJVM client bytecode an in-process url:// provider serves to the WUI's sandbox
// in tests/imageEndpointConcurrentSandboxedLoadsTest.kts. Same shape as the production client jar
// (client class + screenshottest-api + service-bridge-stub + kotlin-stdlib).
val sandboxClientFixtureDependencies = resolveDependencies2(
    MavenPrebuilt2("org.jetbrains.kotlin:kotlin-stdlib:1.9.22"),
    MavenPrebuilt2("screenshottest.api:screenshottest-api:0.0.3"),
    MavenPrebuilt2("foundation.url:service-bridge-stub:0.0.1"),
)

fun buildSandboxClientFixtureJar(): File {
    val artifact = buildSimpleKotlinMavenArtifact(
        // 0.0.3: forwards image, management, and session-detail calls with the production argument maps and response keys.
        coordinates = "screenshottest.wui:screenshottest-wui-sandbox-client-fixture:0.0.3",
        src = File("test-fixtures/sandbox-client"),
        compileDependencies = sandboxClientFixtureDependencies
    )
    return artifact.jar
}

/** Wraps the fat sandbox client fixture as the classpath resource `sandbox-client-impl.jar`. */
fun buildSandboxClientFixtureResourcesJar(): File {
    val clientFatJar = BuildJar(null, sandboxClientFixtureDependencies.map { it.jar } + buildSandboxClientFixtureJar())
    val tempFile = java.io.File.createTempFile("sandbox-client-fixture-resources", ".jar")
    java.util.jar.JarOutputStream(tempFile.outputStream()).use { jos ->
        jos.putNextEntry(java.util.jar.JarEntry("sandbox-client-impl.jar"))
        jos.write(clientFatJar.readBytes())
        jos.closeEntry()
    }
    return tempFile
}

/** Provider exception for the single test that checks class names containing an expected class. */
@MavenArtifactCoordinates("screenshottest.wui:screenshottest-wui-cancel-containing-class-name-test-support:")
fun buildCancelContainingClassNameTestSupport(): File {
    return buildSimpleKotlinMavenArtifact2(
        coordinates = "screenshottest.wui:screenshottest-wui-cancel-containing-class-name-test-support:0.0.1",
        src = File("tests/cancelContainingClassNameThroughRealSandboxTest"),
        compileDependencies = listOf(
            MavenPrebuilt2("org.jetbrains.kotlin:kotlin-stdlib:1.9.22"),
        ),
    ).jar
}
