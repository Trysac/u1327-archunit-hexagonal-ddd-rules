package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.aggregates.domain.order;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.aggregates.domain.customer.CustomerAggregate;

/** Inherits the offending field from its base aggregate. */
public final class OrderAggregate extends BaseOrderAggregate {

  private final String reference;

  /**
   * Creates the aggregate.
   *
   * @param customer the other aggregate
   * @param reference the order reference
   */
  public OrderAggregate(CustomerAggregate customer, String reference) {
    super(customer);
    this.reference = reference;
  }

  /**
   * Returns the order reference.
   *
   * @return the reference
   */
  public String reference() {
    return reference;
  }
}
