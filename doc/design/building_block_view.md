# Building Block View

## Current Components

| Building block | Responsibility | Evidence |
| --- | --- | --- |
| `MultilineTextMatcher` | Stores the expected string, creates matchers from lines, performs exact comparison, and describes expected and actual text. | `src/main/java/org/itsallcode/matcher/MultilineTextMatcher.java` |
| Hamcrest `TypeSafeMatcher` and `Description` | Invoke matching and collect expected and mismatch descriptions. | Matcher superclass, overrides, and imports in the same source file. |
| Unit and integration tests | Exercise direct descriptions and matching through Hamcrest assertions. | `TestMultilineTextMatcher.java` and `ITestMultilineTextMatcher.java` |
| Maven build | Declares dependencies, Java target, test plugins, packaging, and release configuration. | `pom.xml` |

## Migration Boundary

The AssertJ-facing assertion integration receives expected and actual strings and delegates or provides comparison and diagnostics. Display-line segmentation and formatting are responsibilities of the library, not separate deployed services. This is a responsibility view; it does not prescribe classes, method names, or an AssertJ extension mechanism.

### Connect Assertions to Multiline Comparison
`dsn~assertj-comparison-integration~1`

Status: draft

An AssertJ-facing integration obtains the expected and actual text, invokes exact comparison, and supplies the expected and actual diagnostic descriptions when the assertion fails.

Covers:
- `constr~assertj-integration~1`

Needs: impl, itest
