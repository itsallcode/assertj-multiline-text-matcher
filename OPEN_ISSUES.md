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
