package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.customer;

/** Aggregate root of the customer context. */
public final class CustomerAggregate {

  private final CustomerId id;
  private final String name;

  /**
   * Creates a customer.
   *
   * @param id the customer identity
   * @param name the display name
   */
  public CustomerAggregate(CustomerId id, String name) {
    this.id = id;
    this.name = name;
  }

  /**
   * Returns the customer identity.
   *
   * @return the identity
   */
  public CustomerId id() {
    return id;
  }

  /**
   * Returns the display name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }
}
