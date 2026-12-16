package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.inward.domain;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.inward.application.OrderApplicationService;

/** Violates the rule: the domain depends on the application layer. */
public final class OrderAggregate {

  private final OrderApplicationService service;

  /**
   * Creates the sample.
   *
   * @param service the application service
   */
  public OrderAggregate(OrderApplicationService service) {
    this.service = service;
  }

  /**
   * Returns the application service.
   *
   * @return the service
   */
  public OrderApplicationService service() {
    return service;
  }
}
