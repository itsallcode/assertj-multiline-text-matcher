# Runtime View

The runtime items below describe the AssertJ condition and its diagnostic renderer.

### Compare Identical Strings
`dsn~compare-identical~1`

The assertion compares the entire actual string with the stored or supplied expected string using exact string equality; equal strings produce a successful result.

Covers:
- `scn~equal-text~1`

Needs: impl, utest

### Reject Different Strings
`dsn~compare-different~1`

The full-string comparison returns a mismatch for changed characters or ordering, before any display conversion.

Covers:
- `scn~different-text~1`

Needs: impl, utest

### Compare Line-Ending Characters
`dsn~compare-line-endings~1`

The full-string comparison retains CR and LF characters, so LF and CRLF do not compare equal.

Covers:
- `scn~different-endings~1`

Needs: impl, utest

### Segment CRLF as One Ending
`dsn~segment-crlf~1`

The diagnostic segmentation consumes CR followed immediately by LF as one ending and retains both characters in the same display line.
The final unterminated segment is retained, and a terminal separator adds no extra segment.

Covers:
- `scn~count-crlf~1`

Needs: impl, utest

### Render Line-Ending Variants
`dsn~render-line-ending-variants~1`

The diagnostic renderer substitutes control pictures after segmentation and compares corresponding rendered lines for markers, preserving the distinction between the LF, CR, and CRLF representations in this scenario.

Covers:
- `scn~show-line-ending-differences~1`

Needs: impl, utest

### Join Supplied Expected Lines
`dsn~join-expected-lines~1`

The `equalToLines` factory constructs the expected text by joining the supplied sequence with `System.lineSeparator()`, with no trailing separator added.

Covers:
- `scn~join-expected-lines~1`

Needs: impl, itest

### Render Expected Lines
`dsn~render-expected~1`

The expected-text renderer segments the expected string, emits its segment count, and appends the rendered segments in their original order with the ordinary indentation.

Covers:
- `scn~describe-expected~1`

Needs: impl, utest

### Render a Shorter Actual Text
`dsn~render-shorter-actual~1`

Status: draft

The mismatch renderer iterates actual segments only, compares each with the expected segment at the same index, and reports the actual segment count.

Covers:
- `scn~describe-shorter-actual~1`

Needs: impl, utest

### Render a Longer Actual Text
`dsn~render-longer-actual~1`

The mismatch renderer emits actual segments in their original order and includes segments beyond the expected segment count in the actual count.

Covers:
- `scn~describe-longer-actual~1`

Needs: impl, utest

### Select Line Prefixes
`dsn~select-line-prefixes~1`

For each rendered actual segment, the renderer selects:

* `+>>` and a space if there is no corresponding expected segment,
* four spaces if the rendered segments are equal, and
* `>>>` and a space otherwise.

Covers:
- `scn~mark-lines~1`

Needs: impl, utest

### Render Control Pictures
`dsn~render-controls~1`

After segmentation the renderer substitutes `␍`, `␊`, and `␉` for CR, LF, and TAB in each segment used by both descriptions.

Covers:
- `scn~display-control-characters~1`

Needs: impl, utest

### Compare Rendered Lines for Markers
`dsn~compare-rendered-lines~1`

Full-string comparison uses the original input.
The marker selection compares the rendered line strings, so a literal control picture and its corresponding control character can yield equal displayed lines even after the full comparison fails.

Covers:
- `scn~control-picture-ambiguity~1`

Needs: impl, utest

### Format Diagnostic Output
`dsn~format-diagnostic~1`

Each renderer writes the count as `(N lines)` followed by `System.lineSeparator()`, then appends that separator after each rendered and prefixed line.

Covers:
- `scn~format-description~1`

Needs: impl, utest

### Segment Empty Input
`dsn~segment-empty-input~1`

The segmenter represents an empty string as one empty display line, so the actual diagnostic reports a count of one.

Covers:
- `scn~empty-text~1`

Needs: impl, utest

### Build for Java 17
`dsn~support-java-17~1`

The build selects a Java 17-compatible compilation and test environment, and the packaged library and assertion integration execute on Java 17.

Covers:
- `scn~java-17~1`
- `constr~java-17-minimum~1`

Needs: bld, itest
