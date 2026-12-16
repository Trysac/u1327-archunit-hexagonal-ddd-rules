package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.aggregates.domain.customer;

/** Aggregate the order holds by object reference. */
public final class CustomerAggregate {

  private final String name;

  /**
   * Creates the aggregate.
   *
   * @param name the customer name
   */
  public CustomerAggregate(String name) {
    this.name = name;
  }

  /**
   * Returns the customer name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }
}
