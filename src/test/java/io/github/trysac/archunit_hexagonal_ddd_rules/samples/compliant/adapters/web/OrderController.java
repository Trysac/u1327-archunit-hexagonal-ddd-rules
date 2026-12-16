package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.adapters.web;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.ports.PlaceOrderUseCase;

/** Inbound adapter that drives the use case. */
public final class OrderController {

  private final PlaceOrderUseCase placeOrderUseCase;

  /**
   * Creates the adapter.
   *
   * @param placeOrderUseCase the inbound port
   */
  public OrderController(PlaceOrderUseCase placeOrderUseCase) {
    this.placeOrderUseCase = placeOrderUseCase;
  }

  /**
   * Handles one request.
   *
   * @param customerId the identity of the customer
   * @param amountInCents the amount in cents
   */
  public void handle(String customerId, long amountInCents) {
    placeOrderUseCase.placeOrder(customerId, amountInCents);
  }
}
