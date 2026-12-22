# Runtime View

The runtime items below describe the AssertJ condition and its diagnostic renderer.

### Isolate Concurrent Assertion Descriptions
`dsn~concurrent-assertion-descriptions~1`

The matcher stores the most recent condition description separately for each calling thread in a synchronized map with weak thread keys and returns it when AssertJ reads it after matching.
The map belongs to the matcher and can be collected with it; weak keys allow terminated threads to be collected.
A thread without a comparison uses the inherited initial description.
Sequential comparisons on the same thread replace that thread's previous description.

Covers:
- `scn~concurrent-assertion-diagnostics~1`

Needs: impl, itest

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

### Treat CRLF as One Line Ending
`dsn~segment-crlf~1`

The diagnostic renderer splits the text into lines, treating CR followed immediately by LF as one ending and retaining both characters in the same display line.
It retains the final unterminated line; a terminal separator adds no extra line.

Covers:
- `scn~count-crlf~1`

Needs: impl, utest

### Render Line-Ending Variants
`dsn~render-line-ending-variants~1`

The diagnostic renderer substitutes control pictures while splitting the text into lines and compares corresponding rendered lines for markers, preserving the distinction between the LF, CR, and CRLF representations in this scenario.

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

The expected-text renderer splits the expected string into lines, emits the line count, and appends the rendered lines in their original order with the ordinary indentation.

Covers:
- `scn~describe-expected~1`

Needs: impl, utest

### Render a Shorter Actual Text
`dsn~render-shorter-actual~1`

Status: draft

The mismatch renderer iterates actual lines only, compares each with the expected line at the same index, and reports the actual line count.

Covers:
- `scn~describe-shorter-actual~1`

Needs: impl, utest

### Render a Longer Actual Text
`dsn~render-longer-actual~1`

The mismatch renderer emits actual lines in their original order and includes lines beyond the expected line count in the actual count.

Covers:
- `scn~describe-longer-actual~1`

Needs: impl, utest

### Select Line Prefixes
`dsn~select-line-prefixes~1`

For each rendered actual line, the renderer selects:

* `+>>` and a space if there is no corresponding expected line,
* four spaces if the rendered lines are equal, and
* `>>>` and a space otherwise.

Covers:
- `scn~mark-lines~1`

Needs: impl, utest

### Render Control Pictures
`dsn~render-controls~1`

While splitting the text into lines, the renderer substitutes `␍`, `␊`, and `␉` for CR, LF, and TAB in each line used by both descriptions.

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

### Render Empty Input as One Line
`dsn~segment-empty-input~1`

The renderer represents an empty string as one empty display line, so the actual diagnostic reports a count of one.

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
