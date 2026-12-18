# Design

This design records the existing multiline matcher and the approved behavior for its later AssertJ migration. The [system requirements](../requirements/requirements.md) define the user-facing contract. Draft design items describe a proposed realization, not a claim that the copied implementation already provides it.

## Goals

Preserve exact text comparison and useful line-oriented diagnostics, integrate with AssertJ in the later migration, and support Java 17 or later. Treat CRLF as one line ending while displaying the characters that form it.

## Evidence Base

The primary behavior comes from the approved requirements, README usage and feature list, and the public JavaDoc. The existing decomposition and runtime flow come from `src/main/java/org/itsallcode/matcher/MultilineTextMatcher.java`; verification evidence comes from `TestMultilineTextMatcher.java` and `ITestMultilineTextMatcher.java`. The build environment and packaging come from `pom.xml` and `doc/developer_guide/developer_guide.md`. The user explicitly selected the CRLF correction, Java 17 minimum, AssertJ migration, and readable control pictures.

The runtime chapter maps each scenario to its supporting implementation or tests, or labels the item as a target change. Links to current source describe evidence, not completed migration work.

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
- [Glossary](glossary.md)
