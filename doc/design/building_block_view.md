# Building Block View

## Current Components

| Building block | Responsibility | Evidence |
| --- | --- | --- |
| `MultilineTextMatcher` | Stores the expected string, creates matchers from lines, performs exact comparison, and describes expected and actual text. | `src/main/java/org/itsallcode/matcher/MultilineTextMatcher.java` |
| AssertJ `Condition<String>` | Invokes the matcher and reports its description when an assertion fails. | Matcher superclass and `matches` override. |
| Unit and integration tests | Exercise direct descriptions with Hamcrest assertions and integration through AssertJ. | `TestMultilineTextMatcher.java` and `ITestMultilineTextMatcher.java` |
| Maven build | Declares dependencies, Java target, test plugins, packaging, and release configuration. | `pom.xml` |

## Assertion Integration

`MultilineTextMatcher` extends AssertJ `Condition<String>`. Callers use `assertThat(actual).is(equalToLines(...))` or construct the condition with a complete expected string. The condition formats expected and actual diagnostics in its AssertJ description for a failed assertion. The `equalToLines` factory joins expected lines using the platform line separator.

### Connect Assertions to Multiline Comparison
`dsn~assertj-comparison-integration~1`

Status: draft

The AssertJ condition stores the expected text, receives actual text through `matches`, performs an exact comparison, and places expected and actual diagnostics in its condition description.

Covers:
- `constr~assertj-integration~1`

Needs: impl, itest
