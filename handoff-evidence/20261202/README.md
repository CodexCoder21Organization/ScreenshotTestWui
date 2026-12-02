Current resolver consumer reproduction
======================================

Source candidate: 79ecbc7066cf1ec18f6be9703f6babe56a486214, rebased on ScreenshotTestWui main d8f6ac76db818636057334cd8540973656cd7708.

Command: scripts/test.bash --local --test cancelWrongStateThroughRealSandboxTest --log <receipt>

The scenario starts a real isolated UrlProtocol provider, serves real sandbox client bytecode, opens a real UrlResolver connection, starts the WUI through createServer, and POSTs /session/cancel. The provider throws IllegalStateException with its complete session-state message. The HTTP contract requires 409 and a clean service-message banner.

Result: all three automatic runner attempts failed the same assertion, expected HTTP 409, actual HTTP 502. Durations: 5359, 5320, 5931 ms. Raw XML contains each attempt. The response wraps the provider message in a sandbox InternalError / ServiceBridge / UrlResolutionException with INTERNAL_ERROR. It does not provide the structured class/message to the WUI classifier.

Dependencies: resolver 0.0.1403 and its full published POM set, including protocol 0.0.1493, SJVM 0.0.65 and libp2p snapshot-54. Original PR body/source pins to resolver 0.0.1261 are historical and are not the chosen dependency. No old resolver pair is adopted. Current resolver main fd5d4c8002acee26e18aaa1e46a333d651358671 constructs SandboxException(message, cause) in TypeMarshaling.fromJvmResult, leaving the class/message fields unfilled; protocol 0.0.1493 still defines the fields.

This branch is a failing consumer reproducer, not a merge candidate. Stop this PR until current-main upstream propagation is implemented and released, then apply its matching POM pins and rerun this public consumer scenario before the rest of the suite. No upstream implementation, publication or deployment was performed.

The independent manual remote submission df51ef69 remained PENDING until the client's existing 30-minute wait ended naturally with exit 2, producing no XML. It was not cancelled or used as validation. The local three-attempt HTTP failure above is the consumer reproduction. Its report-only watcher was stopped after recording the blocker; no owned test/client/watcher process remains.
