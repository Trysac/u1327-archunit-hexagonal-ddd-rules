package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.order;

/** Identity of an order. */
public record OrderId(String value) {

  public OrderId {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("order id must not be blank");
    }
  }
}
