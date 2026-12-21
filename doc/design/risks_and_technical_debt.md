# Risks and Technical Debt

## Accepted Risk

Literal control-picture characters may be indistinguishable from rendered control characters in diagnostics. [The recorded decision](architecture_decisions.md) accepts this in exchange for readable output; exact text equality still detects the mismatch.

## Runtime Considerations

The AssertJ condition updates its description during matching. Sharing one condition across concurrent assertions can mix their descriptions; construct a separate condition for each concurrent assertion.
