package io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.bootstrap;

import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.adapters.persistence.InMemoryOrderRepository;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.adapters.web.OrderController;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.ports.OrderRepository;
import io.github.trysac.archunit_hexagonal_ddd_rules.samples.compliant.application.service.PlaceOrderService;

/** Wires the sample application. */
public final class Application {

  private final OrderController orderController;

  private Application(OrderController orderController) {
    this.orderController = orderController;
  }

  /**
   * Creates the wired application.
   *
   * @return the application
   */
  public static Application create() {
    OrderRepository repository = new InMemoryOrderRepository();
    return new Application(new OrderController(new PlaceOrderService(repository)));
  }

  /**
   * Places an order through the wired adapter.
   *
   * @param customerId the identity of the customer
   * @param amountInCents the amount in cents
   */
  public void placeOrder(String customerId, long amountInCents) {
    orderController.handle(customerId, amountInCents);
  }
}
