# Architecture Decisions

This chapter records decisions that guide the AssertJ migration.

## Diagnostic Readability

### Use Readable Control Pictures
`dsn~readable-control-pictures~1`

Status: draft

Diagnostics represent control characters with their corresponding Unicode control pictures and compare the resulting display lines when choosing line markers. Literal control-picture characters are not escaped.

Rationale:

Readable, concise diagnostics are more useful in ordinary test failures than extra escaping to distinguish rare literal control-picture characters.

Consequences: A literal control-picture character and the control character it depicts can have the same diagnostic representation. A comparison can fail while a differing line appears unchanged; the diagnostic can also conceal a difference in line endings when the display representations coincide. This ambiguity is an accepted risk. The full-text comparison still distinguishes the original characters.

Covers:
- `scn~control-picture-ambiguity~1`

Needs: impl, utest
