# Risks and Technical Debt

## Accepted Risk

Literal control-picture characters may be indistinguishable from rendered control characters in diagnostics. [The recorded decision](architecture_decisions.md) accepts this in exchange for readable output; exact text equality still detects the mismatch.

## Migration Work

- The current `splitPreservingNewLines` implementation splits after CR and LF separately, so a CRLF sequence can be reported as two display lines. The approved requirements intentionally change that behavior.
- The current Maven build targets Java 11 and the public implementation extends Hamcrest. Java 17 and AssertJ integration are migration targets, not current implementation facts.
- The copied tests do not exercise CRLF segmentation or the literal control-picture ambiguity; the migration needs targeted verification.
- The copied artifact metadata and release settings still name the Hamcrest project.
