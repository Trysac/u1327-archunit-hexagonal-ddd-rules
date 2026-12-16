package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.framework.jakarta.domain;

import jakarta.persistence.Entity;

/** Violates the rule: the domain layer imports Jakarta EE. */
@Entity
public final class JakartaOrderRepository {

  private final String name;

  /**
   * Creates the sample.
   *
   * @param name the sample name
   */
  public JakartaOrderRepository(String name) {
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
