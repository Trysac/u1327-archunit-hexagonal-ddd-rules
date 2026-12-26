# archunit-hexagonal-ddd-rules

[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![CI](https://github.com/Trysac/u1327-archunit-hexagonal-ddd-rules/actions/workflows/ci.yml/badge.svg)](https://github.com/Trysac/u1327-archunit-hexagonal-ddd-rules/actions/workflows/ci.yml)

ArchUnit rule library for hexagonal architecture and DDD: framework-free domain, inward dependencies, aggregates, ports and adapters

## Problem

A hexagonal architecture erodes one import at a time: a Spring annotation reaches the domain, or a use case calls an
adapter directly. This library turns those boundaries into six [ArchUnit](https://www.archunit.org/) rules, so a normal
unit test fails when a class crosses one.

## Install

Maven coordinates `io.github.trysac:archunit-hexagonal-ddd-rules`. Until it is published to Maven Central, build
it from a checkout with `mvn install`, then declare:

```xml
<dependency>
  <groupId>io.github.trysac</groupId>
  <artifactId>archunit-hexagonal-ddd-rules</artifactId>
  <version>0.1.0</version>
</dependency>
```

Requires Java 21 or newer. It depends on ArchUnit.

## Usage

```java
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import io.github.trysac.archunit_hexagonal_ddd_rules.HexagonalRules;
import org.junit.jupiter.api.Test;

class ArchitectureTest {
  @Test
  void keepsTheBoundaries() {
    JavaClasses classes = new ClassFileImporter().importPackages("com.example.shop");
    HexagonalRules.all().forEach(rule -> rule.check(classes));
  }
}
```

The layers are the packages `domain`, `application`, `adapters` and `bootstrap`, anywhere in the package tree. With other
names, use `HexagonalRules.all(HexagonalLayout.of("core", "usecases", "infra", "main"))`.

## Rules

| Rule | Fails when |
|---|---|
| `domainIsFrameworkFree` | the domain depends on Spring, Jakarta or Micronaut, or on the packages you pass instead |
| `dependenciesPointInward` | a layer depends on one further out: `domain`, `application`, `adapters`, `bootstrap` |
| `portsAreInterfaces` | a class in a `port` or `ports` package is not an interface |
| `adaptersNotUsedByCore` | the domain or the application depends on an adapter |
| `valueObjectsAreRecords` | a class in a `valueobject` or `valueobjects` package is not a record |
| `aggregatesReferenceByIdentity` | an aggregate has a field whose type is another aggregate |

An aggregate is a class whose name ends in `Aggregate` or that lives in an `aggregate` or `aggregates` package.

## Limits

- A rule that selects no class passes. A misspelled layer name therefore checks nothing.
- `aggregatesReferenceByIdentity` looks at the declared type of the field: it does not see an aggregate inside a
  collection, such as `List<OrderAggregate>`.
- An unusable layout or package pattern throws `HexagonalRulesException`.

## Documentation

- [Architecture](docs/ARCHITECTURE.md) and [decisions](docs/decisions/)
- [Testing](docs/TESTING.md) and [security](docs/SECURITY.md)
- [Project record](docs/PROJECT.md) and [stack](docs/STACK.md)
- [Changelog](CHANGELOG.md) and [contributing guide](CONTRIBUTING.md)

## How to verify

The release build (sources and javadoc jars, no upload) runs with `mvn -Prelease verify`.

Run `make ci` from the repository root. It runs the same gate as the factory and CI, and it must pass before a pull request.

## License

[MIT](LICENSE) (c) 2026 Miguel Gomez
