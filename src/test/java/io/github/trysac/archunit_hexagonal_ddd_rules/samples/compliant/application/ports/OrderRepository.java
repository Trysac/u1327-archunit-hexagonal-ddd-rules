package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.ports;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.order.OrderAggregate;

/** Outbound port of the ordering context. */
public interface OrderRepository {

  /**
   * Stores an order.
   *
   * @param order the order to store
   */
  void save(OrderAggregate order);
}
