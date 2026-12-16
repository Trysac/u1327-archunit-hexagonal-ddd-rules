# Domain model of the samples

The name of this file is historical; the content is in English. It documents the small domain
that the compliant and violating samples under `src/test/java/.../samples` model, so the rules
have something concrete to check.

## Ubiquitous language

| Term | Meaning |
|---|---|
| Order | A request of a customer to buy something. |
| OrderId | Identity of an order; a record that rejects blank values. |
| Customer | The party that places orders. |
| CustomerId | Identity of a customer. |
| Money | Amount in cents plus an ISO 4217 currency; a record in the `valueobjects` package. |
| OrderPlaced | Domain event raised when an order is placed. |
| OrderRepository | Outbound port that stores orders. |
| PlaceOrderUseCase | Inbound port that the adapters drive. |

## Aggregates and their invariants

### OrderAggregate

Consistency boundary of one order.

- The identity is never null and never changes.
- The total is never null and never negative, because `Money` rejects negative amounts.
- Another aggregate is referenced by identity: the order stores a `CustomerId`, not a
  `CustomerAggregate`.

### CustomerAggregate

Consistency boundary of one customer.

- The identity is never null and never changes.
- The display name is never null.

## Context map

Two bounded contexts share no object graph:

- **Ordering** owns `OrderAggregate`, `OrderId`, `OrderPlaced`, `OrderRepository` and
  `PlaceOrderUseCase`.
- **Customer** owns `CustomerAggregate` and `CustomerId`.

The ordering context refers to the customer context by `CustomerId` only; `Money` is a shared
value object with no identity of its own.

## Events

`OrderEvent` is a sealed interface in the domain package and `OrderPlaced` is its only record.
Domain events stay in the domain layer: adapters may publish them, but the domain never depends
on a messaging library. The sample stops at raising the event, because the rule set checks
architecture, not delivery.
