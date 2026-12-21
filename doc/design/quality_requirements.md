# Quality Requirements

## Verification

The project uses JUnit Jupiter. Existing unit tests retain Hamcrest assertions for the formatted diagnostic strings; integration tests use AssertJ conditions. The Maven Surefire configuration includes both test classes. The tests cover exact comparisons, line-ending differences, CRLF segmentation, empty input, control-picture ambiguity, and failure diagnostics.

The Maven build targets Java 17 and includes JaCoCo, compiler warnings as errors, and dependency and analysis plugins. OFT links describe design coverage; implementation and test markers have not yet been added.
