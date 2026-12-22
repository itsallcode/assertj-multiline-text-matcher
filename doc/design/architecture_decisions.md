# Architecture Decisions

This chapter records decisions that guide the AssertJ migration.

## Diagnostic Readability

### How do we Make Control Characters Visible to Users?

#### Use Readable Control Pictures
`dsn~readable-control-pictures~1`

Diagnostics represent control characters with their corresponding Unicode control pictures and compare the resulting display lines when choosing line markers. Literal control-picture characters are not escaped.


 A literal control-picture character and the control character it depicts can have the same diagnostic representation. A comparison can fail while a differing line appears unchanged; the diagnostic can also conceal a difference in line endings when the display representations coincide. This ambiguity is an accepted risk. The full-text comparison still distinguishes the original characters.

Rationale:

Readable, concise diagnostics are more useful in ordinary test failures than extra escaping to distinguish rare literal control-picture characters.


Covers:
- `scn~control-picture-ambiguity~1`

Needs: impl, utest

## Concurrency

### How do we Handle Concurrent use of the Same Matcher?

#### Keep Descriptions in the Matcher
`dsn~matcher-owned-concurrent-descriptions~1`

Store each calling thread's latest description in a synchronized, [matcher-owned map with weak thread keys](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/WeakHashMap.html).
This keeps the description available for AssertJ after matching while allowing the matcher and unused threads to be collected.

A description can remain while both its matcher and thread are reachable; stale map entries are removed during subsequent map operations.

Rationale:

AssertJ reads the description after `matches()` returns, so the matcher cannot reliably identify when a description is no longer needed.

Covers:
- `scn~concurrent-assertion-diagnostics~1`

Needs: impl, itest

#### Alternatives considered

* A `ThreadLocal` without removal can retain diagnostic text on long-lived threads after the matcher is discarded. Removing it when `matches()` returns would discard it before AssertJ reads it.
* A single shared description, even with synchronized updates, can be overwritten before another assertion reads it.
* Rejecting concurrent use would avoid mixed diagnostics but would not support sharing a matcher across concurrent assertions.
