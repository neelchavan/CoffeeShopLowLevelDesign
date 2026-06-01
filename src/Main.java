import main.java.com.airtribe.lld.*;
import main.java.com.airtribe.lld.enums.OrderStatus;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String[] args) {
    System.out.println("Hello and welcome to Java Programming!");

    Beverage beverage = new Milk(new Latte());
        System.out.println(beverage.getDescription());
        System.out.println("Total Cost: $" + beverage.getCost());

    Order order = new Order(1, beverage);

    order.addObserver(new CustomerNotifier());

    order.addObserver(new KitchenNotifier());

    order.addObserver(new BillingNotifier());

    OrderManager orderManager = OrderManager.getInstance();

    orderManager.placeOrder(order);

    order.updateStatus(OrderStatus.PREPARING);

    order.updateStatus(OrderStatus.READY);

    order.updateStatus(OrderStatus.DELIVERED);
}
