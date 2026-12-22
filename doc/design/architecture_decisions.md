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

#### Confine Each Matcher to Its Creating Thread
`dsn~matcher-owned-concurrent-descriptions~2`

Record the creating thread and reject matching or reading or changing the condition description from another thread with an `IllegalStateException`. Each concurrent assertion creates its own matcher on its own thread.

Consequences:

A matcher cannot be handed to another thread, even for sequential use. Creating a matcher inside each assertion thread avoids this restriction. Each matcher keeps a reference to its creating thread for the matcher's lifetime.

Rationale:

AssertJ reads the condition description after `matches()` returns. Thread confinement protects the whole assertion lifecycle without maintaining per-thread descriptions. In AssertJ 3.27.7, the base `Condition` uses a mutable, unsynchronized description, and the built-in `Join` condition recalculates its description when read.


Covers:
- `scn~concurrent-assertion-diagnostics~2`

Needs: impl, itest

#### Alternatives considered

* A synchronized map with weak thread keys supports shared matchers but adds state and synchronization for a use case that does not require sharing.
* A `ThreadLocal` without removal can retain diagnostic text on long-lived threads after the matcher is discarded; removing it when `matches()` returns discards it before AssertJ reads it.
* A single shared description, even with synchronized updates, can be overwritten before another assertion reads it.
