# Risks and Technical Debt

## Accepted Risk

Literal control-picture characters may be indistinguishable from rendered control characters in diagnostics. [The recorded decision](architecture_decisions.md) accepts this in exchange for readable output; exact text equality still detects the mismatch.

## Runtime Considerations

The matcher's per-thread description remains available for subsequent reads on the same thread and is replaced by the next comparison on that thread. It can remain in the matcher's weak-key map while both matcher and thread remain reachable.
