package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.framework.spring.domain;

import org.springframework.stereotype.Component;

/** Violates the rule: the domain layer imports a framework. */
@Component
public final class SpringOrderRepository {

  private final String name;

  /**
   * Creates the sample.
   *
   * @param name the sample name
   */
  public SpringOrderRepository(String name) {
    this.name = name;
  }

  /**
   * Returns the sample name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }
}
