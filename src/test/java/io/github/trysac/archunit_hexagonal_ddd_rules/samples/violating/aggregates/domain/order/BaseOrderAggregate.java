package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.aggregates.domain.order;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.aggregates.domain.customer.CustomerAggregate;

/** Violates the rule: it holds another aggregate by object reference. */
public abstract class BaseOrderAggregate {

  private final CustomerAggregate customer;

  /**
   * Creates the base aggregate.
   *
   * @param customer the other aggregate
   */
  protected BaseOrderAggregate(CustomerAggregate customer) {
    this.customer = customer;
  }

  /**
   * Returns the other aggregate.
   *
   * @return the customer aggregate
   */
  public CustomerAggregate customer() {
    return customer;
  }
}
