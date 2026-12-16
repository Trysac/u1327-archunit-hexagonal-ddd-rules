package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.ports;

/** Inbound port of the ordering context. */
public interface PlaceOrderUseCase {

  /**
   * Places a new order.
   *
   * @param customerId the identity of the customer
   * @param amountInCents the amount in cents
   */
  void placeOrder(String customerId, long amountInCents);
}
