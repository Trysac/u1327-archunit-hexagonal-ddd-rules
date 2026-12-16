package io.github.trysac.archunit_hexagonal_ddd_rules;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaField;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.CompositeArchRule;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * ArchUnit rules that keep a hexagonal architecture and DDD from eroding.
 *
 * <p>Every rule matches layer package names anywhere in the package tree.
 *
 * <p>Rules that select no class pass, so partial layouts are allowed.
 */
public final class HexagonalRules {

  /** Name of the {@code domainIsFrameworkFree} rule. */
  public static final String DOMAIN_IS_FRAMEWORK_FREE = "domainIsFrameworkFree";

  /** Name of the {@code dependenciesPointInward} rule. */
  public static final String DEPENDENCIES_POINT_INWARD = "dependenciesPointInward";

  /** Name of the {@code portsAreInterfaces} rule. */
  public static final String PORTS_ARE_INTERFACES = "portsAreInterfaces";

  /** Name of the {@code adaptersNotUsedByCore} rule. */
  public static final String ADAPTERS_NOT_USED_BY_CORE = "adaptersNotUsedByCore";

  /** Name of the {@code valueObjectsAreRecords} rule. */
  public static final String VALUE_OBJECTS_ARE_RECORDS = "valueObjectsAreRecords";

  /** Name of the {@code aggregatesReferenceByIdentity} rule. */
  public static final String AGGREGATES_REFERENCE_BY_IDENTITY = "aggregatesReferenceByIdentity";

  /** Framework packages the domain layer must not depend on by default. */
  public static final List<String> DEFAULT_FORBIDDEN_FRAMEWORK_PACKAGES =
      List.of("org.springframework..", "jakarta..", "io.micronaut..");

  /** Maximum length, in characters, of one forbidden package pattern. */
  public static final int MAX_PACKAGE_PATTERN_LENGTH = 200;

  /** Suffix that marks a class as an aggregate root. */
  private static final String AGGREGATE_SUFFIX = "Aggregate";

  private HexagonalRules() {}

  /**
   * Returns the six rules with the default layout.
   *
   * @return an immutable list with the six rules
   */
  public static List<ArchRule> all() {
    return all(HexagonalLayout.DEFAULT);
  }

  /**
   * Returns the six rules with a custom layout.
   *
   * @param layout the layer names to check
   * @return an immutable list with the six rules
   * @throws HexagonalRulesException when {@code layout} is null
   */
  public static List<ArchRule> all(HexagonalLayout layout) {
    if (layout == null) {
      throw HexagonalRulesException.invalidRule("layout must not be null");
    }
    return List.of(
        domainIsFrameworkFree(layout),
        dependenciesPointInward(layout),
        portsAreInterfaces(),
        adaptersNotUsedByCore(layout),
        valueObjectsAreRecords(),
        aggregatesReferenceByIdentity());
  }

  /**
   * Returns the rule that keeps the domain free of frameworks.
   *
   * @return the rule
   */
  public static ArchRule domainIsFrameworkFree() {
    return domainIsFrameworkFree(HexagonalLayout.DEFAULT);
  }

  /**
   * Returns the rule that keeps the domain free of frameworks, with a custom layout.
   *
   * @param layout the layer names to check
   * @return the rule
   * @throws HexagonalRulesException when {@code layout} is null
   */
  public static ArchRule domainIsFrameworkFree(HexagonalLayout layout) {
    if (layout == null) {
      throw HexagonalRulesException.invalidRule("layout must not be null");
    }
    return frameworkFreeRule(layout, DEFAULT_FORBIDDEN_FRAMEWORK_PACKAGES);
  }

  /**
   * Returns the rule that keeps the domain free of the given packages.
   *
   * @param layout the layer names to check
   * @param forbiddenPackages package identifiers of the forbidden frameworks
   * @return the rule
   * @throws HexagonalRulesException when the layout or a pattern is unusable
   */
  public static ArchRule domainIsFrameworkFree(
      HexagonalLayout layout, String... forbiddenPackages) {
    if (layout == null) {
      throw HexagonalRulesException.invalidRule("layout must not be null");
    }
    return frameworkFreeRule(layout, validateForbiddenPackages(forbiddenPackages));
  }

  /**
   * Returns the rule that keeps dependencies pointing inwards.
   *
   * @return the rule
   */
  public static ArchRule dependenciesPointInward() {
    return dependenciesPointInward(HexagonalLayout.DEFAULT);
  }

  /**
   * Returns the rule that keeps dependencies pointing inwards, with a custom layout.
   *
   * @param layout the layer names to check
   * @return the rule
   * @throws HexagonalRulesException when {@code layout} is null
   */
  public static ArchRule dependenciesPointInward(HexagonalLayout layout) {
    if (layout == null) {
      throw HexagonalRulesException.invalidRule("layout must not be null");
    }
    String domain = layout.domainPackage();
    String application = layout.applicationPackage();
    String adapters = layout.adaptersPackage();
    String bootstrap = layout.bootstrapPackage();
    ArchRule domainRule =
        noClasses()
            .that()
            .resideInAPackage(domain)
            .should()
            .dependOnClassesThat()
            .resideInAnyPackage(application, adapters, bootstrap)
            .allowEmptyShould(true);
    ArchRule applicationRule =
        noClasses()
            .that()
            .resideInAPackage(application)
            .should()
            .dependOnClassesThat()
            .resideInAnyPackage(adapters, bootstrap)
            .allowEmptyShould(true);
    ArchRule adaptersRule =
        noClasses()
            .that()
            .resideInAPackage(adapters)
            .should()
            .dependOnClassesThat()
            .resideInAPackage(bootstrap)
            .allowEmptyShould(true);
    return CompositeArchRule.of(domainRule)
        .and(applicationRule)
        .and(adaptersRule)
        .as(DEPENDENCIES_POINT_INWARD + ": dependencies must point inwards")
        .because("the domain must not know its surroundings");
  }

  /**
   * Returns the rule that makes every port an interface.
   *
   * @return the rule
   */
  public static ArchRule portsAreInterfaces() {
    return classes()
        .that()
        .resideInAnyPackage("..port..", "..ports..")
        .should()
        .beInterfaces()
        .as(PORTS_ARE_INTERFACES + ": ports must be interfaces")
        .because("ports are contracts, not implementations")
        .allowEmptyShould(true);
  }

  /**
   * Returns the rule that keeps the core away from the adapters.
   *
   * @return the rule
   */
  public static ArchRule adaptersNotUsedByCore() {
    return adaptersNotUsedByCore(HexagonalLayout.DEFAULT);
  }

  /**
   * Returns the rule that keeps the core away from the adapters, with a custom layout.
   *
   * @param layout the layer names to check
   * @return the rule
   * @throws HexagonalRulesException when {@code layout} is null
   */
  public static ArchRule adaptersNotUsedByCore(HexagonalLayout layout) {
    if (layout == null) {
      throw HexagonalRulesException.invalidRule("layout must not be null");
    }
    String adapters = layout.adaptersPackage();
    return noClasses()
        .that()
        .resideInAnyPackage(layout.domainPackage(), layout.applicationPackage())
        .should()
        .dependOnClassesThat()
        .resideInAPackage(adapters)
        .as(ADAPTERS_NOT_USED_BY_CORE + ": the core must not depend on adapters")
        .because("adapters are plugins around the core")
        .allowEmptyShould(true);
  }

  /**
   * Returns the rule that makes every value object a record.
   *
   * @return the rule
   */
  public static ArchRule valueObjectsAreRecords() {
    return classes()
        .that()
        .resideInAnyPackage("..valueobject..", "..valueobjects..")
        .should()
        .beRecords()
        .as(VALUE_OBJECTS_ARE_RECORDS + ": value objects must be records")
        .because("value objects are immutable and have no identity")
        .allowEmptyShould(true);
  }

  /**
   * Returns the rule that makes aggregates reference each other by identity.
   *
   * @return the rule
   */
  public static ArchRule aggregatesReferenceByIdentity() {
    return classes()
        .that(aggregates())
        .should(referenceOtherAggregatesByIdentity())
        .as(AGGREGATES_REFERENCE_BY_IDENTITY + ": reference other aggregates by identity")
        .because("aggregates are consistency boundaries and share no object graph")
        .allowEmptyShould(true);
  }

  private static ArchRule frameworkFreeRule(HexagonalLayout layout, List<String> forbidden) {
    String domain = layout.domainPackage();
    return noClasses()
        .that()
        .resideInAPackage(domain)
        .should()
        .dependOnClassesThat()
        .resideInAnyPackage(forbidden.toArray(new String[0]))
        .as(DOMAIN_IS_FRAMEWORK_FREE + ": the domain must not depend on frameworks")
        .because("the domain is the core of the application")
        .allowEmptyShould(true);
  }

  private static List<String> validateForbiddenPackages(String[] forbiddenPackages) {
    if (forbiddenPackages == null) {
      throw HexagonalRulesException.invalidRule("forbidden packages must not be null");
    }
    if (forbiddenPackages.length == 0) {
      throw HexagonalRulesException.invalidRule("forbidden packages must not be empty");
    }
    List<String> copy = new ArrayList<>(forbiddenPackages.length);
    for (String packageIdentifier : forbiddenPackages) {
      if (packageIdentifier == null) {
        throw HexagonalRulesException.invalidRule("forbidden packages must not contain null");
      }
      if (packageIdentifier.isBlank()) {
        throw HexagonalRulesException.invalidRule("forbidden package must not be blank");
      }
      if (packageIdentifier.length() > MAX_PACKAGE_PATTERN_LENGTH) {
        throw HexagonalRulesException.invalidRule("forbidden package is too long");
      }
      copy.add(packageIdentifier);
    }
    return List.copyOf(copy);
  }

  private static DescribedPredicate<JavaClass> aggregates() {
    return new DescribedPredicate<>("aggregates") {
      @Override
      public boolean test(JavaClass javaClass) {
        return isAggregate(javaClass);
      }
    };
  }

  private static ArchCondition<JavaClass> referenceOtherAggregatesByIdentity() {
    return new ArchCondition<>("reference other aggregates by identity") {
      @Override
      public void check(JavaClass javaClass, ConditionEvents events) {
        for (JavaField field : javaClass.getFields()) {
          if (!field.getOwner().getName().equals(javaClass.getName())) {
            continue;
          }
          JavaClass fieldType = field.getRawType();
          if (isAggregate(fieldType) && !fieldType.getName().equals(javaClass.getName())) {
            String message = javaClass.getName() + " holds " + fieldType.getName();
            events.add(new SimpleConditionEvent(field, false, message));
          }
        }
      }
    };
  }

  private static boolean isAggregate(JavaClass javaClass) {
    if (javaClass.getSimpleName().endsWith(AGGREGATE_SUFFIX)) {
      return true;
    }
    String packageName = "." + javaClass.getPackageName() + ".";
    return packageName.contains(".aggregate.") || packageName.contains(".aggregates.");
  }
}
