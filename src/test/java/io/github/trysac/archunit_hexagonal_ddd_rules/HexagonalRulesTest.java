package io.github.trysac.archunit_hexagonal_ddd_rules;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

/** Tests of {@link HexagonalRules} on the sample projects. */
class HexagonalRulesTest {

  private static final String SAMPLES = "io.github.trysac.archunit_hexagonal_ddd_rules.samples";

  private static JavaClasses compliant() {
    return new ClassFileImporter().importPackages(SAMPLES + ".compliant");
  }

  private static JavaClasses violating(String sample) {
    return new ClassFileImporter().importPackages(SAMPLES + ".violating." + sample);
  }

  private static String failureMessage(ArchRule rule, JavaClasses classes) {
    AssertionError error = assertThrows(AssertionError.class, () -> rule.check(classes));
    String message = error.getMessage();
    assertNotNull(message);
    return message;
  }

  private static String ruleName(ArchRule rule) {
    String description = rule.getDescription();
    int separator = description.indexOf(':');
    assertTrue(separator > 0, description);
    return description.substring(0, separator);
  }

  @Test
  void domainIsFrameworkFreePassesOnTheCompliantSample() {
    HexagonalRules.domainIsFrameworkFree().check(compliant());
  }

  @Test
  void domainIsFrameworkFreeFailsOnTheViolatingSample() {
    String message = failureMessage(HexagonalRules.domainIsFrameworkFree(), violating("framework"));
    assertTrue(message.contains("SpringOrderRepository"), message);
  }

  @Test
  void dependenciesPointInwardPassesOnTheCompliantSample() {
    HexagonalRules.dependenciesPointInward().check(compliant());
  }

  @Test
  void dependenciesPointInwardFailsOnTheViolatingSample() {
    String message = failureMessage(HexagonalRules.dependenciesPointInward(), violating("inward"));
    assertTrue(message.contains("OrderApplicationService"), message);
  }

  @Test
  void portsAreInterfacesPassesOnTheCompliantSample() {
    HexagonalRules.portsAreInterfaces().check(compliant());
  }

  @Test
  void portsAreInterfacesFailsOnTheViolatingSample() {
    String message = failureMessage(HexagonalRules.portsAreInterfaces(), violating("ports"));
    assertTrue(message.contains("OrderRepositoryClass"), message);
  }

  @Test
  void adaptersNotUsedByCorePassesOnTheCompliantSample() {
    HexagonalRules.adaptersNotUsedByCore().check(compliant());
  }

  @Test
  void adaptersNotUsedByCoreFailsOnTheViolatingSample() {
    String message =
        failureMessage(HexagonalRules.adaptersNotUsedByCore(), violating("adaptersusedbycore"));
    assertTrue(message.contains("InMemoryOrderRepository"), message);
  }

  @Test
  void valueObjectsAreRecordsPassesOnTheCompliantSample() {
    HexagonalRules.valueObjectsAreRecords().check(compliant());
  }

  @Test
  void valueObjectsAreRecordsFailsOnTheViolatingSample() {
    String message =
        failureMessage(HexagonalRules.valueObjectsAreRecords(), violating("valueobjects"));
    assertTrue(message.contains("Money"), message);
  }

  @Test
  void aggregatesReferenceByIdentityPassesOnTheCompliantSample() {
    HexagonalRules.aggregatesReferenceByIdentity().check(compliant());
  }

  @Test
  void aggregatesReferenceByIdentityFailsOnTheViolatingSample() {
    String message =
        failureMessage(HexagonalRules.aggregatesReferenceByIdentity(), violating("aggregates"));
    assertTrue(message.contains("CustomerAggregate"), message);
  }

  @Test
  void allRulesPassOnTheCompliantSample() {
    JavaClasses classes = compliant();
    for (ArchRule rule : HexagonalRules.all()) {
      rule.check(classes);
    }
  }

  @Test
  void allReturnsTheSixDocumentedRules() {
    List<String> expected =
        List.of(
            "domainIsFrameworkFree",
            "dependenciesPointInward",
            "portsAreInterfaces",
            "adaptersNotUsedByCore",
            "valueObjectsAreRecords",
            "aggregatesReferenceByIdentity");
    List<String> actual = HexagonalRules.all().stream().map(HexagonalRulesTest::ruleName).toList();
    assertEquals(expected, actual);
    assertEquals(6, actual.size());
  }

  @Test
  void forbidsTheThreeFrameworksByDefault() {
    assertEquals(
        List.of("org.springframework..", "jakarta..", "io.micronaut.."),
        HexagonalRules.DEFAULT_FORBIDDEN_FRAMEWORK_PACKAGES);
  }

  @Test
  void failsOnSpringInTheDomain() {
    String message =
        failureMessage(HexagonalRules.domainIsFrameworkFree(), violating("framework.spring"));
    assertTrue(message.contains("SpringOrderRepository"), message);
  }

  @Test
  void failsOnJakartaInTheDomain() {
    String message =
        failureMessage(HexagonalRules.domainIsFrameworkFree(), violating("framework.jakarta"));
    assertTrue(message.contains("JakartaOrderRepository"), message);
  }

  @Test
  void failsOnMicronautInTheDomain() {
    String message =
        failureMessage(HexagonalRules.domainIsFrameworkFree(), violating("framework.micronaut"));
    assertTrue(message.contains("MicronautOrderRepository"), message);
  }

  @Test
  void acceptsCustomForbiddenPackages() {
    String[] forbidden = {"org.springframework.."};
    ArchRule rule = HexagonalRules.domainIsFrameworkFree(HexagonalLayout.DEFAULT, forbidden);
    String message = failureMessage(rule, violating("framework.spring"));
    assertTrue(message.contains("SpringOrderRepository"), message);
  }

  @Test
  void honoursACustomLayout() {
    HexagonalLayout layout = HexagonalLayout.of("core", "usecases", "infra", "wiring");
    JavaClasses classes = violating("customlayout");
    String message = failureMessage(HexagonalRules.domainIsFrameworkFree(layout), classes);
    assertTrue(message.contains("CoreOrderService"), message);
    HexagonalRules.domainIsFrameworkFree().check(classes);
  }

  @Test
  void rejectsANullLayout() {
    Executable call = () -> HexagonalRules.all(null);
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals(HexagonalRulesException.INVALID_RULE, error.code());
    assertEquals("layout must not be null", error.getMessage());
  }

  @Test
  void rejectsANullForbiddenPackageArray() {
    String[] forbidden = null;
    Executable call =
        () -> HexagonalRules.domainIsFrameworkFree(HexagonalLayout.DEFAULT, forbidden);
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals("forbidden packages must not be null", error.getMessage());
  }

  @Test
  void rejectsAnEmptyForbiddenPackageArray() {
    String[] forbidden = new String[0];
    Executable call =
        () -> HexagonalRules.domainIsFrameworkFree(HexagonalLayout.DEFAULT, forbidden);
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals("forbidden packages must not be empty", error.getMessage());
  }

  @Test
  void rejectsANullForbiddenPackage() {
    String[] forbidden = {"a..", null};
    Executable call =
        () -> HexagonalRules.domainIsFrameworkFree(HexagonalLayout.DEFAULT, forbidden);
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals("forbidden packages must not contain null", error.getMessage());
  }

  @Test
  void rejectsABlankForbiddenPackage() {
    String[] forbidden = {" "};
    Executable call =
        () -> HexagonalRules.domainIsFrameworkFree(HexagonalLayout.DEFAULT, forbidden);
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals("forbidden package must not be blank", error.getMessage());
  }

  @Test
  void rejectsATooLongForbiddenPackage() {
    String[] forbidden = {"a".repeat(HexagonalRules.MAX_PACKAGE_PATTERN_LENGTH + 1)};
    Executable call =
        () -> HexagonalRules.domainIsFrameworkFree(HexagonalLayout.DEFAULT, forbidden);
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals("forbidden package is too long", error.getMessage());
  }
}
