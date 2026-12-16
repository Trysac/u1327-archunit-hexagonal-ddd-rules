package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.valueobjects;

/** Amount of money in an ISO 4217 currency. */
public record Money(long amountInCents, String currency) {

  public Money {
    if (amountInCents < 0) {
      throw new IllegalArgumentException("amount must not be negative");
    }
    if (currency == null || currency.length() != 3) {
      throw new IllegalArgumentException("currency must be an ISO 4217 code");
    }
  }
}
