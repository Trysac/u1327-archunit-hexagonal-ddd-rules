package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.customlayout.core;

import org.springframework.stereotype.Component;

/** Violates the rule for a custom layout: the core imports a framework. */
@Component
public final class CoreOrderService {

  private final String name;

  /**
   * Creates the service.
   *
   * @param name the service name
   */
  public CoreOrderService(String name) {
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
