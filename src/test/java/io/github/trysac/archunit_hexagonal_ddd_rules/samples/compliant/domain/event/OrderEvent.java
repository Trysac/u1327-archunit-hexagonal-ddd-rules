package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.domain.event;

/** Events of the ordering context. */
public sealed interface OrderEvent permits OrderPlaced {}
