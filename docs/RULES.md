# Hexagonal and DDD rules

`HexagonalRules` packages ArchUnit rules that a Java project runs in its own test suite. The
rules read bytecode, so they also see dependencies that only exist in annotations or field types.

## The six rules

| Rule | Fails when |
|---|---|
| `domainIsFrameworkFree` | a class in a `domain` package depends on `org.springframework`, `jakarta` or `io.micronaut` |
| `dependenciesPointInward` | the domain depends on the application, adapters or bootstrap layer, the application depends on adapters or bootstrap, or adapters depend on bootstrap |
| `portsAreInterfaces` | a class in a `port` or `ports` package is not an interface |
| `adaptersNotUsedByCore` | a class in the domain or application layer depends on an adapter class |
| `valueObjectsAreRecords` | a class in a `valueobject` or `valueobjects` package is not a record |
| `aggregatesReferenceByIdentity` | an aggregate holds another aggregate in a field instead of its identity |

A class is an aggregate when its simple name ends with `Aggregate` or when its package contains
the segment `aggregate` or `aggregates`.

## Using the rules

```java
JavaClasses classes = new ClassFileImporter().importPackages("com.acme.shop");
for (ArchRule rule : HexagonalRules.all()) {
  rule.check(classes);
}
```

`check` throws `AssertionError` with every violation, so a JUnit test fails on the first broken
rule and prints the offending classes.

## Layer names

`HexagonalLayout.of("domain", "application", "adapters", "bootstrap")` is the default. Each
name is a single Java package segment that the rules match anywhere in the package tree, so a
project below `com.acme.shop` needs no further configuration. A project that calls its core
`core` uses `HexagonalLayout.of("core", "usecases", "infra", "wiring")` and passes the layout
to the rule methods that take one.

A rule that selects no class passes. That keeps the set usable for libraries without a bootstrap
layer, but it also means a misspelled layer name silently checks nothing; `HexagonalLayout`
rejects names that are not Java identifiers, blank, repeated or longer than
`MAX_LAYER_NAME_LENGTH` characters.

## Errors

`HexagonalRulesException` is the only error the library raises. It extends
`IllegalArgumentException` and carries a stable `code()`: `hexagonal-layout-invalid` for a bad
layout and `hexagonal-rule-invalid` for a bad rule configuration. Messages never repeat more than
the validated input, which is bounded by `MAX_LAYER_NAME_LENGTH` and `MAX_PACKAGE_PATTERN_LENGTH`.

## Design decisions

**Single module, packages as layers.** The build is one Maven module, so the four layers are
top-level packages below the base package rather than separate modules. The layer names stay
configurable so the rule library is not tied to one spelling.

**Samples instead of synthetic fixtures.** Every rule has a compliant and a violating sample
under `src/test/java/.../samples`; the violating ones are compiled Java, so the rules are tested
against real bytecode, including annotation dependencies. The Spring, Jakarta and Micronaut
annotations used by the samples are stand-ins in the test sources, so the suite runs offline.

**Adapters and events in the sample project.** The compliant sample has an in-memory repository
as the outbound adapter, a controller as the inbound adapter, and a sealed `OrderEvent`
interface whose records are the domain events. Adapters depend on ports, never the other way
round, and the bootstrap package is the only place that wires implementations to ports.
