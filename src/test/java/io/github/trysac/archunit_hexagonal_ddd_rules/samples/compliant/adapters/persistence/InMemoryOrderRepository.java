package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.adapters.persistence;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.ports.OrderRepository;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.order.OrderAggregate;
import java.util.HashMap;
import java.util.Map;

/** Outbound adapter that stores orders in memory. */
public final class InMemoryOrderRepository implements OrderRepository {

  private final Map<String, OrderAggregate> orders = new HashMap<>();

  @Override
  public void save(OrderAggregate order) {
    orders.put(order.id().value(), order);
  }

  /**
   * Returns the number of stored orders.
   *
   * @return the number of stored orders
   */
  public int size() {
    return orders.size();
  }
}
