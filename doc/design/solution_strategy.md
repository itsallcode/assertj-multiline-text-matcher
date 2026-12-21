# Solution Strategy

The AssertJ condition compares complete strings before returning a result.
It derives display lines for the two texts, renders selected control characters, and uses line-by-line positions to annotate the actual output.
This keeps comparison exact while making invisible characters visible.

The segmenter treats CRLF as one ending while preserving both characters for rendering.
The condition places the expected and actual diagnostics in its AssertJ description.
Java 17 is the minimum runtime; Hamcrest is retained only for existing unit test assertions.
