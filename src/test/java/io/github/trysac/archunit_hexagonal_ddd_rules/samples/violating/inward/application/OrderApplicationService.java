package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.inward.application;

/** Application service the domain must not use. */
public final class OrderApplicationService {

  private final String name;

  /**
   * Creates the service.
   *
   * @param name the service name
   */
  public OrderApplicationService(String name) {
    this.name = name;
  }

  /**
   * Returns the service name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }
}
