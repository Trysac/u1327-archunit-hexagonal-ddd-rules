package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.customer;

/** Identity of a customer. */
public record CustomerId(String value) {

  public CustomerId {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("customer id must not be blank");
    }
  }
}
