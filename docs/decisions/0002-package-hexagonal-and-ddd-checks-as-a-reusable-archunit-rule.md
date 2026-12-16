# Package hexagonal and DDD checks as a reusable ArchUnit rule library

Status: accepted (generated, pending human review)

## Context

Hexagonal architecture and domain-driven design erode silently: nothing fails when a domain class starts importing Spring, when an adapter is called from the core, or when a value object becomes a mutable class. Projects either repeat hand-written ArchUnit rules or check nothing. The factory renders a single Maven module, so the library cannot ship as several artifacts.

## Decision

Ship one class, `HexagonalRules`, with one static method per rule plus `all()`; every rule is built from ArchUnit's fluent API, composed with `CompositeArchRule` where a rule has several clauses, and named through `as(...)` so reports start with the rule name. Layers are matched by package segment anywhere in the tree, configurable through the immutable value type `HexagonalLayout` (`domain`, `application`, `adapters`, `bootstrap` by default). Aggregates are recognised by the `Aggregate` name suffix or an `aggregate`/`aggregates` package segment, value objects by a `valueobject`/`valueobjects` package, ports by a `port`/`ports` package. Rules allow an empty selection so partial layouts keep working, and every configuration error is a `HexagonalRulesException` with a stable code.

## Consequences

Projects add one dependency and one test to enforce the architecture, without configuring a base package. Because the rules match package segments instead of full package names, a project that renames its layers must pass a custom `HexagonalLayout`, and a layer name that matches no class is silently accepted; the documentation states both. The rules see annotation and field-type dependencies, so a framework annotation on a domain class is enough to fail the build. Compliant and violating samples live in the test sources and double as living documentation, which keeps the rule set honest at the cost of a larger test tree.
