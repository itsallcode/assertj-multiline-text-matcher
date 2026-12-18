# System Requirements

## Introduction

The multiline text matcher helps a test author compare text and understand differences when an assertion fails. This draft uses the existing Hamcrest library as a baseline for a future AssertJ migration, with the agreed correction that CRLF counts as one line ending. It does not prescribe an AssertJ API.

## Goals

- Compare expected and actual multiline text exactly.
- Make differing lines, line counts, and invisible characters easier to inspect.

## Evidence Base

The primary intent comes from [README.md](../../README.md), especially its usage and feature descriptions, and the public JavaDoc in `MultilineTextMatcher.java`. The scenarios are refined using `ITestMultilineTextMatcher.java`, `TestMultilineTextMatcher.java`, the implementation, and `doc/changes/changes_2.0.0.md`. The CRLF line-count behavior incorporates the migration decision to treat CRLF as one line ending while displaying differing line-ending variants. The source snapshot is commit `846e49f5d8e30f8e001456ea505fd55c1e854cea` of `itsallcode/hamcrest-multiline-text-matcher`.

## Notation

OpenFastTrace items express features (`feat`), requirements (`req`), and acceptance scenarios (`scn`). Scenarios need design (`dsn`) coverage in a later pass. All items are drafts pending review.

## Terms and Abbreviations

###### Expected Text

The reference text supplied by the test author.

###### Actual Text

The text checked against the expected text.

###### Display Line

A diagnostic segment ending at a CRLF, standalone CR, or standalone LF line ending, or at the end of the input. CRLF is one line ending. CR, LF, and TAB appear as visible symbols in the segment. A terminating separator does not add a trailing empty segment; an empty input produces one empty segment.

## User Roles

###### Test Author

A developer who supplies expected and actual text and reads assertion diagnostics.

## Features

### Compare Multiline Text
`feat~compare-text~1`

Status: draft

Compare actual and expected text exactly, so tests detect content and line-ending changes.

Needs: req

### Explain Text Differences
`feat~explain-differences~1`

Status: draft

Present line-oriented diagnostics that help test authors locate differences and see invisible characters.

Needs: req

## User Requirements

### Compare Complete Text
`req~exact-comparison~1`

Status: draft

The comparison succeeds exactly when the actual and expected strings are equal, including their line separators.

Covers:
- `feat~compare-text~1`

Needs: scn

### Accept Expected Lines
`req~expected-lines~1`

Status: draft

A test author can supply expected lines in order; the expected text joins them with the current platform line separator and adds no separator after the last line.

Covers:
- `feat~compare-text~1`

Needs: scn

### Count Line Endings
`req~count-line-endings~1`

Status: draft

The reported line count treats CRLF as one line ending and standalone CR and standalone LF each as one line ending.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Display Line Endings
`req~line-ending-differences~3`

Status: draft

Descriptions display the respective line endings of the expected and actual lines.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Mark Displayed Line-Ending Differences
`req~mark-line-ending-differences~1`

Status: draft

When corresponding displayed lines differ because of their line endings, the diagnostics mark the actual line as different.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Describe Expected Text
`req~expected-description~2`

Status: draft

The diagnostic shows the expected text one line at a time, in the same order as the expected text, and reports its line count.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Describe Actual Text
`req~actual-description~2`

Status: draft

The mismatch diagnostic shows the actual text one line at a time, in the same order as the actual text, and reports its line count.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Indent Matching Lines
`req~indent-matching-lines~1`

Status: draft

The mismatch diagnostic prefixes an actual display line with four spaces when it equals the corresponding expected display line.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Mark Different Lines
`req~mark-different-lines~1`

Status: draft

The mismatch diagnostic prefixes an actual display line with `>>> ` when it differs from the corresponding expected display line.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Mark Additional Lines
`req~mark-additional-lines~1`

Status: draft

The mismatch diagnostic prefixes an actual display line with `+>> ` when no corresponding expected display line exists.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Show Invisible Characters
`req~visible-controls~1`

Status: draft

Both descriptions display carriage return as `␍`, line feed as `␊`, and tab as `␉` in each display line.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Format the Diagnostic Header
`req~diagnostic-header-format~1`

Status: draft

Each diagnostic begins with `(N lines)` followed by the platform line separator, where N is the number of display lines.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Terminate Diagnostic Lines
`req~diagnostic-line-termination~1`

Status: draft

Each display line in the diagnostic ends with the platform line separator.

Covers:
- `feat~explain-differences~1`

Needs: scn

### Run on Java 17
`req~runtime-java~2`

Status: draft

The library requires Java 17 or later to run.

Covers:
- `feat~compare-text~1`

Needs: scn

## Acceptance Scenarios

### Match Identical Text
`scn~equal-text~1`

Status: draft

**Given** expected text `foo\nbar` and identical actual text

**When** the test author compares them

**Then** the comparison succeeds.

Covers:
- `req~exact-comparison~1`

Needs: dsn

### Reject Changed Text
`scn~different-text~1`

Status: draft

**Given** expected text `foo\nbar` and actual text `bar\nfoo`

**When** the test author compares them

**Then** the comparison fails.

Covers:
- `req~exact-comparison~1`

Needs: dsn

### Reject Different Line Endings
`scn~different-endings~1`

Status: draft

**Given** expected text `a\nb` and actual text `a\r\nb`

**When** the test author compares them

**Then** the comparison fails even though their visible words are the same.

Covers:
- `req~exact-comparison~1`

Needs: dsn

### Count CRLF as One Line Ending
`scn~count-crlf~1`

Status: draft

**Given** expected text `a\r\nb` and actual text `a\r\nc`

**When** the failed comparison describes both texts

**Then** each description reports two display lines, and the first line ends with `␍␊`.

Covers:
- `req~count-line-endings~1`

Needs: dsn

### Show Different Line-Ending Variants
`scn~show-line-ending-differences~1`

Status: draft

**Given** expected text `a\nb\rc` and actual text `a\r\nb\nc`

**When** the comparison fails and describes both texts

**Then** both descriptions report three display lines; the expected first and second lines end with `␊` and `␍`, the actual first and second lines end with `␍␊` and `␊`, and both actual lines are marked `>>> `.

Covers:
- `req~line-ending-differences~3`
- `req~mark-line-ending-differences~1`

Needs: dsn

### Join Expected Lines
`scn~join-expected-lines~1`

Status: draft

**Given** expected lines `foo` and `bar`

**When** the test author creates a comparison from those lines

**Then** the expected text is `foo`, followed by the platform line separator, followed by `bar`.

Covers:
- `req~expected-lines~1`

Needs: dsn

### List Expected Lines
`scn~describe-expected~1`

Status: draft

**Given** expected text `Line 1\nLine 2`

**When** the test author requests its description

**Then** the description reports two lines and lists `    Line 1␊` and `    Line 2`, in order.

Covers:
- `req~expected-description~2`

Needs: dsn

### Report Fewer Actual Lines
`scn~describe-shorter-actual~1`

Status: draft

**Given** expected text `Line 1\nLine 2` and actual text `different`

**When** the comparison fails and the actual text is described

**Then** the description reports one line and lists `>>> different`.

Covers:
- `req~actual-description~2`

Needs: dsn

### Report Extra Actual Lines
`scn~describe-longer-actual~1`

Status: draft

**Given** expected text `Line 1\nLine 2` and actual text `Line 1\nLine 2\nLine 3`

**When** the comparison fails and the actual text is described

**Then** the description reports three lines and shows `Line 1`, `Line 2`, and `Line 3` in that order.

Covers:
- `req~actual-description~2`

Needs: dsn

### Mark Equal Changed and Extra Lines
`scn~mark-lines~1`

Status: draft

**Given** expected text `Line 1\nLine 2` and actual text `Line 1\nLine 2\nLine 3`

**When** the actual text is described

**Then** the lines are prefixed with four spaces, `>>> `, and `+>> ` respectively; the second line differs because its line ending differs.

Covers:
- `req~indent-matching-lines~1`
- `req~mark-different-lines~1`
- `req~mark-additional-lines~1`

Needs: dsn

### Render Control Characters
`scn~display-control-characters~1`

Status: draft

**Given** a display line containing CR, LF, and TAB characters

**When** it appears in an expected or actual description

**Then** the characters appear as `␍`, `␊`, and `␉` respectively.

Covers:
- `req~visible-controls~1`

Needs: dsn

### Accept Ambiguous Control Pictures
`scn~control-picture-ambiguity~1`

Status: draft

**Given** an expected line containing a tab and an actual line containing the literal character `␉` in its place

**When** the comparison fails and describes both texts

**Then** both lines display `␉` at that position, and the actual line is not marked as different when the displayed lines are otherwise identical.

Covers:
- `req~indent-matching-lines~1`
- `req~visible-controls~1`

Needs: dsn

### Format Description
`scn~format-description~1`

Status: draft

**Given** an expected or actual text with two display lines

**When** the text is described

**Then** the description begins with `(2 lines)` and the platform line separator and terminates each listed line with that separator.

Covers:
- `req~diagnostic-header-format~1`
- `req~diagnostic-line-termination~1`

Needs: dsn

### Describe Empty Text
`scn~empty-text~1`

Status: draft

**Given** actual text is empty

**When** the actual text is described

**Then** the description reports one display line.

Covers:
- `req~actual-description~2`

Needs: dsn

### Use Java 17
`scn~java-17~1`

Status: draft

**Given** a Java 17 runtime with the library and its runtime dependencies

**When** a test author runs a comparison

**Then** the library can execute the comparison.

Covers:
- `req~runtime-java~2`

Needs: dsn
