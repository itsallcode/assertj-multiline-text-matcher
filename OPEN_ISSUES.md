# Open Issues

## OI-1: Displayed Control Symbols Can Hide a Difference

Affected items:

- `req~line-prefixes~1` and `req~visible-controls~1` in `doc/requirements/requirements.md`
- `scn~mark-lines~1` and `scn~display-control-characters~1` in `doc/requirements/requirements.md`

Source evidence:

- `README.md` says mismatches are marked and invisible CR, LF, and TAB characters are made visible.
- `MultilineTextMatcher.java` replaces those characters with printable symbols before comparing display lines for their prefixes. A literal `␉` and a tab therefore yield identical display lines even though the full strings do not match.

Decision needed: For the AssertJ migration, should a line with a literal control-picture character versus the corresponding control character be marked as different, and should the two be distinguishable in the diagnostic?

Recommended default: Preserve the observed display-line comparison in this baseline draft; change it deliberately if the migration is intended to fix this ambiguity.

## OI-2: CRLF Counts as Two Display Lines

Affected items:

- `req~expected-description~1`, `req~actual-description~1`, and `req~expected-lines~1` in `doc/requirements/requirements.md`
- `scn~describe-expected~1`, `scn~describe-longer-actual~1`, and `scn~join-expected-lines~1` in `doc/requirements/requirements.md`

Source evidence:

- `README.md` promises reports of the number of lines, and the factory joins expected lines with the platform separator.
- `MultilineTextMatcher.java` splits immediately after CR and LF separately. For `a\r\nb`, this yields three display lines, and on a CRLF platform the factory's two expected lines are also displayed as three. Existing tests do not cover CRLF.

Decision needed: Should CRLF count as one line ending in the migration, even though that changes existing diagnostics?

Recommended default: Preserve the observed behavior in the baseline and treat correcting CRLF handling as a deliberate migration decision.
