package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.ports.application.ports;

/** Violates the rule: a port must be an interface. */
public final class OrderRepositoryClass {

  private final String name;

  /**
   * Creates the sample.
   *
   * @param name the sample name
   */
  public OrderRepositoryClass(String name) {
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
