# Risks and Technical Debt

## Accepted Risk

Literal control-picture characters may be indistinguishable from rendered control characters in diagnostics. [The recorded decision](architecture_decisions.md) accepts this in exchange for readable output; exact text equality still detects the mismatch.

## Runtime Considerations

Matchers are confined to their creating thread, including when their use is sequential. Construct each matcher on the thread that uses it.
