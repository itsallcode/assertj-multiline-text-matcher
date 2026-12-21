# Context and Scope

## System Boundary

The library compares text supplied by a test and produces expected and actual diagnostics for AssertJ. The host test framework runs the test and presents an assertion failure.

## Interfaces and State

`MultilineTextMatcher` is an AssertJ `Condition<String>`. Callers pass an expected string to its constructor or supply expected lines to `equalToLines(String...)`, then use the condition with AssertJ's `is` or `isNot`. The matcher stores expected text and updates its description with diagnostics for the most recent comparison. It has no configuration, external persistence, or network calls.

The platform line separator affects factory joining and diagnostic formatting.
