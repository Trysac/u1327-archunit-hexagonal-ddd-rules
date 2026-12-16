package io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.adaptersusedbycore.domain;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.violating.adaptersusedbycore.adapters.persistence.InMemoryOrderRepository;

/** Violates the rule: the domain depends on an adapter. */
public final class OrderAggregate {

  private final InMemoryOrderRepository repository;

  /**
   * Creates the sample.
   *
   * @param repository the adapter
   */
  public OrderAggregate(InMemoryOrderRepository repository) {
    this.repository = repository;
  }

  /**
   * Returns the adapter.
   *
   * @return the adapter
   */
  public InMemoryOrderRepository repository() {
    return repository;
  }
}
