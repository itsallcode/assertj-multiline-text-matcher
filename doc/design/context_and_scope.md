# Context and Scope

## System Boundary

The library compares text supplied by a test and produces expected and actual diagnostics for the surrounding assertion framework. The test author owns the text and invokes the assertion; the host test framework runs the test and presents a failure. The later migration replaces the Hamcrest integration with an AssertJ integration; its public API shape is not prescribed by the approved requirements.

## Interfaces and State

The current public entry points are the `MultilineTextMatcher(String)` constructor and `matchesAllLines(String...)` factory. Hamcrest calls its matching and description methods. The matcher retains expected text in an instance field; it has no configuration, external persistence, or network calls in its implementation. The platform line separator affects factory joining and diagnostic formatting.

The future AssertJ adapter and artifact naming are migration work; the current source provides no AssertJ API to reverse-engineer.
