package io.github.trysac.archunit_hexagonal_ddd_rules;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import org.junit.jupiter.api.Test;

/** The rules applied to this library itself: it has no frameworks in its core. */
class LibraryArchitectureTest {

  @Test
  void theLibraryImportsNoForbiddenFramework() {
    HexagonalLayout layout =
        HexagonalLayout.of("archunit_hexagonal_ddd_rules", "application", "adapters", "bootstrap");
    JavaClasses classes =
        new ClassFileImporter()
            .importClasses(
                HexagonalRules.class, HexagonalLayout.class, HexagonalRulesException.class);
    HexagonalRules.domainIsFrameworkFree(layout).check(classes);
    HexagonalRules.dependenciesPointInward(layout).check(classes);
  }
}
