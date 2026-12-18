# Solution Strategy

The copied matcher compares complete strings before generating diagnostics. On failure it derives display lines for the two texts, renders selected control characters, and uses line-by-line positions to annotate the actual output. This keeps comparison exact while making invisible characters visible.

For the migration, keep those user-visible semantics and the accepted control-picture ambiguity. Treat a CRLF sequence as a single display-line ending while preserving both characters for rendering. Integrate the result into AssertJ and retain Java 17 compatibility. The design describes responsibilities and behavior rather than committing to an unapproved public AssertJ API.
