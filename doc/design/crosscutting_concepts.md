# Crosscutting Concepts

## Text and Diagnostics

Exact string equality determines success; display conversion does not change the result. Diagnostics use CR, LF, and TAB control pictures, include line counts, and use the platform line separator between diagnostic lines. Display-line comparison chooses mismatch markers, with the accepted ambiguity documented in [Architecture Decisions](architecture_decisions.md).

## Error Handling and State

The host assertion framework reports failures using the produced descriptions. The current matcher stores the expected text in an instance and derives diagnostic data from the supplied strings.
A null expected string is rejected by the constructor; a null actual value does not match. The condition description is updated on each match, so callers use separate instances for concurrent assertions.

## Security and Observability

The matcher has no authentication, network access, logging, or persistent storage in its implementation. Diagnostic strings contain test input, so the host framework controls where those strings are displayed or stored.
