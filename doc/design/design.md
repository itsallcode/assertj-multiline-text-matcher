# Design

This design describes the AssertJ multiline matcher and its behavior.
The [system requirements](../requirements/requirements.md) define the user-facing contract. Draft design items describe the implementation and remain open for design review.

## Goals

* Provide easy to debug diagnostic messages
* Java 17 compatibility
* AssertJ compatibility in both interface and usage convention
* Adapts to the platform it is used on, especially with line endings

## Structure

- [Architecture Constraints](constraints.md)
- [Context and Scope](context_and_scope.md)
- [Solution Strategy](solution_strategy.md)
- [Building Block View](building_block_view.md)
- [Runtime View](runtime_view.md)
- [Deployment View](deployment_view.md)
- [Crosscutting Concepts](crosscutting_concepts.md)
- [Architecture Decisions](architecture_decisions.md)
- [Quality Requirements](quality_requirements.md)
- [Risks and Technical Debt](risks_and_technical_debt.md)
- [Terminology](../terminology.md)
