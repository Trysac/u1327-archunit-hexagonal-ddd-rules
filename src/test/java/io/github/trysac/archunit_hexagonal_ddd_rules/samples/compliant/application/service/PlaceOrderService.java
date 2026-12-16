package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.service;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.ports.OrderRepository;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.ports.PlaceOrderUseCase;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.customer.CustomerId;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.order.OrderAggregate;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.order.OrderId;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.valueobjects.Money;

/** Application service that implements the inbound port. */
public final class PlaceOrderService implements PlaceOrderUseCase {

  private final OrderRepository orderRepository;

  /**
   * Creates the service.
   *
   * @param orderRepository the outbound port
   */
  public PlaceOrderService(OrderRepository orderRepository) {
    this.orderRepository = orderRepository;
  }

  @Override
  public void placeOrder(String customerId, long amountInCents) {
    OrderId orderId = new OrderId("order-1");
    CustomerId id = new CustomerId(customerId);
    Money total = new Money(amountInCents, "EUR");
    orderRepository.save(new OrderAggregate(orderId, id, total));
  }
}
