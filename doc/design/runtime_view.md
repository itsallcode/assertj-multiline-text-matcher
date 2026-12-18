# Runtime View

The runtime items below describe the approved target behavior. Evidence notes distinguish the copied implementation from changes needed for the migration.

### Compare Identical Strings
`dsn~compare-identical~1`

Status: draft

The assertion integration compares the entire actual string with the stored or supplied expected string using exact string equality; equal strings produce a successful result.

Evidence: Current evidence: `matchesSafely` and `testMatchesSafely`.

Covers:
- `scn~equal-text~1`

Needs: impl, utest

### Reject Different Strings
`dsn~compare-different~1`

Status: draft

The full-string comparison returns a mismatch for changed characters or ordering, before any display conversion.

Evidence: Current evidence: `matchesSafely`, `testDoesNotMatchSafely`, and `testDoesNotMatchAllLines`.

Covers:
- `scn~different-text~1`

Needs: impl, utest

### Compare Line-Ending Characters
`dsn~compare-line-endings~1`

Status: draft

The full-string comparison retains CR and LF characters, so LF and CRLF do not compare equal.

Evidence: Current evidence: `String.equals` in `matchesSafely`; a dedicated line-ending test is not present.

Covers:
- `scn~different-endings~1`

Needs: impl, utest

### Segment CRLF as One Ending
`dsn~segment-crlf~1`

Status: draft

The diagnostic segmentation consumes CR followed immediately by LF as one ending and retains both characters in the same display line. The final unterminated segment is retained, and a terminal separator adds no extra segment.

Evidence: Target change: the current lookbehind also splits after CR and therefore divides CRLF; existing tests do not cover the correction.

Covers:
- `scn~count-crlf~1`

Needs: impl, utest

### Render Line-Ending Variants
`dsn~render-line-ending-variants~1`

Status: draft

The diagnostic renderer substitutes control pictures after segmentation and compares corresponding rendered lines for markers, preserving the distinction between the LF, CR, and CRLF representations in this scenario.

Evidence: Current evidence: replacement and positional comparison in `splitPreservingNewLines` and `describeMismatchSafely`; corrected CRLF segmentation is migration work.

Covers:
- `scn~show-line-ending-differences~1`

Needs: impl, utest

### Join Supplied Expected Lines
`dsn~join-expected-lines~1`

Status: draft

The line-based entry point constructs the expected text by joining the supplied sequence with `System.lineSeparator()`, with no trailing separator added.

Evidence: Current evidence: `matchesAllLines` and `testMatchesAllLines`.

Covers:
- `scn~join-expected-lines~1`

Needs: impl, itest

### Render Expected Lines
`dsn~render-expected~1`

Status: draft

The expected-text renderer segments the expected string, emits its segment count, and appends the rendered segments in their original order with the ordinary indentation.

Evidence: Current evidence: `describeTo` and `testDescribeTo`.

Covers:
- `scn~describe-expected~1`

Needs: impl, utest

### Render a Shorter Actual Text
`dsn~render-shorter-actual~1`

Status: draft

The mismatch renderer iterates actual segments only, compares each with the expected segment at the same index, and reports the actual segment count.

Evidence: Current evidence: `describeMismatchSafely` and `testDescribeMismatchSafelyLine1Different`.

Covers:
- `scn~describe-shorter-actual~1`

Needs: impl, utest

### Render a Longer Actual Text
`dsn~render-longer-actual~1`

Status: draft

The mismatch renderer emits actual segments in their original order and includes segments beyond the expected segment count in the actual count.

Evidence: Current evidence: `describeMismatchSafely` and `testDescribeMismatchSafelyDifferentLineCount`.

Covers:
- `scn~describe-longer-actual~1`

Needs: impl, utest

### Select Line Prefixes
`dsn~select-line-prefixes~1`

Status: draft

For each rendered actual segment, the renderer selects `+>> ` if there is no corresponding expected segment, four spaces if the rendered segments are equal, and `>>> ` otherwise.

Evidence: Current evidence: `describeMismatchSafely` and `testDescribeMismatchSafelyDifferentLineCount`.

Covers:
- `scn~mark-lines~1`

Needs: impl, utest

### Render Control Pictures
`dsn~render-controls~1`

Status: draft

After segmentation the renderer substitutes `␍`, `␊`, and `␉` for CR, LF, and TAB in each segment used by both descriptions.

Evidence: Current evidence: `splitPreservingNewLines` and the LF examples in `TestMultilineTextMatcher`; there are no separate CR or TAB tests.

Covers:
- `scn~display-control-characters~1`

Needs: impl, utest

### Compare Rendered Lines for Markers
`dsn~compare-rendered-lines~1`

Status: draft

Full-string comparison uses the original input. The marker selection compares the rendered line strings, so a literal control picture and its corresponding control character can yield equal displayed lines even after the full comparison fails.

Evidence: Current evidence: `matchesSafely`, `splitPreservingNewLines`, and `describeMismatchSafely`; the ambiguity is an accepted decision.

Covers:
- `scn~control-picture-ambiguity~1`

Needs: impl, utest

### Format Diagnostic Output
`dsn~format-diagnostic~1`

Status: draft

Each renderer writes the count as `(N lines)` followed by `System.lineSeparator()`, then appends that separator after each rendered and prefixed line.

Evidence: Current evidence: `describeLineCount`, `describeTo`, `describeMismatchSafely`, and their description tests.

Covers:
- `scn~format-description~1`

Needs: impl, utest

### Segment Empty Input
`dsn~segment-empty-input~1`

Status: draft

The segmenter represents an empty string as one empty display line, so the actual diagnostic reports a count of one.

Evidence: Current evidence: the Java `String.split` behavior used by `splitPreservingNewLines`; there is no dedicated test.

Covers:
- `scn~empty-text~1`

Needs: impl, utest

### Build for Java 17
`dsn~support-java-17~1`

Status: draft

The migrated build selects a Java 17-compatible compilation and test environment, and the packaged library and assertion integration execute on Java 17.

Evidence: Target change: `pom.xml` currently selects Java 11; Java 17 is the approved migration baseline.

Covers:
- `scn~java-17~1`
- `constr~java-17-minimum~1`

Needs: bld, itest
