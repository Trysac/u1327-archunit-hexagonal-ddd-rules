package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.order;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.customer.CustomerId;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.valueobjects.Money;

/** Aggregate root of the ordering context. */
public final class OrderAggregate {

  private final OrderId id;
  private final CustomerId customerId;
  private final Money total;

  /**
   * Creates an order.
   *
   * @param id the order identity
   * @param customerId the identity of the customer that placed it
   * @param total the total amount
   */
  public OrderAggregate(OrderId id, CustomerId customerId, Money total) {
    this.id = id;
    this.customerId = customerId;
    this.total = total;
  }

  /**
   * Returns the order identity.
   *
   * @return the identity
   */
  public OrderId id() {
    return id;
  }

  /**
   * Returns the identity of the customer that placed the order.
   *
   * @return the customer identity
   */
  public CustomerId customerId() {
    return customerId;
  }

  /**
   * Returns the current total.
   *
   * @return the total
   */
  public Money total() {
    return total;
  }

  /**
   * Returns a copy of this order with a new total.
   *
   * @param newTotal the new total
   * @return the updated order
   */
  public OrderAggregate withTotal(Money newTotal) {
    return new OrderAggregate(id, customerId, newTotal);
  }
}
