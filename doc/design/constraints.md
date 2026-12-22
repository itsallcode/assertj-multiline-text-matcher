# Architecture Constraints

## Technical Constraints

### Use Java 17 or Later
`constr~java-17-minimum~1`

Status: draft

The library targets Java 17 or later.

Needs: dsn

### Integrate With AssertJ
`constr~assertj-integration~1`

Status: draft

The library integrates its multiline comparison with AssertJ assertions.

Needs: dsn

The build uses Java 17 and AssertJ Core. Hamcrest remains a test-only dependency for existing unit assertions.
