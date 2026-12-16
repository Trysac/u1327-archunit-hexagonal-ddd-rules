package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.event;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.order.OrderId;

/** Domain event raised when an order is placed. */
public record OrderPlaced(OrderId orderId) implements OrderEvent {}
