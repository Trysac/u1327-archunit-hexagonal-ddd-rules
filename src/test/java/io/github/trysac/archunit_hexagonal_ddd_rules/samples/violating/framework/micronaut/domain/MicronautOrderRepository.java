package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.framework.micronaut.domain;

import io.micronaut.core.annotation.Introspected;

/** Violates the rule: the domain layer imports Micronaut. */
@Introspected
public final class MicronautOrderRepository {

  private final String name;

  /**
   * Creates the sample.
   *
   * @param name the sample name
   */
  public MicronautOrderRepository(String name) {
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
