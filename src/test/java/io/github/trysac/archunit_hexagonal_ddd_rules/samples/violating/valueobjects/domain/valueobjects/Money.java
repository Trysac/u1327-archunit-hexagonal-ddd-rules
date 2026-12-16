package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.valueobjects.domain.valueobjects;

/** Violates the rule: a value object must be a record. */
public final class Money {

  private final long amountInCents;

  /**
   * Creates the sample.
   *
   * @param amountInCents the amount in cents
   */
  public Money(long amountInCents) {
    this.amountInCents = amountInCents;
  }

  /**
   * Returns the amount.
   *
   * @return the amount in cents
   */
  public long amountInCents() {
    return amountInCents;
  }
}
