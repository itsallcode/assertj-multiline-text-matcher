# Architecture Constraints

## Technical Constraints

### Use Java 17 or Later
`constr~java-17-minimum~1`

Status: draft

The migrated library targets Java 17 or later. The approved `req~runtime-java~2` and the product owner's migration decision establish this constraint.

Needs: dsn

### Integrate With AssertJ
`constr~assertj-integration~1`

Status: draft

The migrated library integrates its multiline comparison with AssertJ assertions. The product owner requested an AssertJ migration.

Needs: dsn

The copied build still targets Java 11 and declares Hamcrest; these describe the starting point, not the target constraints.
