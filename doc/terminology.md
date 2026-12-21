# Terminology

## A

###### Actual Text

The text checked against the expected text.

###### Assertion Integration

The framework-facing code that invokes the comparison and supplies diagnostics to the assertion framework.


## C

###### Control Picture

A visible Unicode symbol used in diagnostics to represent a control character, such as `␉` for TAB.


## D

###### Display Line

A diagnostic segment ending at a CRLF, standalone CR, or standalone LF line ending, or at the end of the input. CRLF is one line ending. CR, LF, and TAB appear as visible symbols in the segment. A terminating separator does not add a trailing empty segment; an empty input produces one empty segment.

The [requirements glossary](requirements/requirements.md) defines expected text, actual text, and display line.


## E

###### Expected Text

The reference text supplied by the test author.
