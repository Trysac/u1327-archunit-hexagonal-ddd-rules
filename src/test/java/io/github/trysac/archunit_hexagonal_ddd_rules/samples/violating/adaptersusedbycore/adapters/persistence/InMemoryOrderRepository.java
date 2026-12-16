package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.adaptersusedbycore.adapters.persistence;

/** Violates the rule: the core must not use an adapter. */
public final class InMemoryOrderRepository {

  private final String name;

  /**
   * Creates the adapter.
   *
   * @param name the adapter name
   */
  public InMemoryOrderRepository(String name) {
    this.name = name;
  }

  /**
   * Returns the adapter name.
   *
   * @return the name
   */
  public String name() {
    return name;
  }
}
