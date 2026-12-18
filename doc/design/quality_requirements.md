# Quality Requirements

## Verification

The copied project uses JUnit Jupiter and Hamcrest, with direct unit tests and a Hamcrest-facing integration test. The Maven configuration includes Surefire, JaCoCo, compiler warnings as errors, license checks, and dependency and analysis plugins. The developer guide describes local analysis and dependency-update checks. These are observations of the copied build, not guarantees about the future build.

The migration needs tests for exact comparisons, diagnostic formatting, distinct line endings, CRLF segmentation, empty input, and the chosen AssertJ integration on Java 17. Existing tests do not establish all of these cases. OFT links identify requested downstream implementation and test evidence; they do not prove that the copied code supplies it.
