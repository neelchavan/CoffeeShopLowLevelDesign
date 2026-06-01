package main.java.com.airtribe.lld;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private static final OrderManager INSTANCE =
            new OrderManager();

    private final List<Order> orders =
            new ArrayList<>();

    private OrderManager() {
    }

    public static OrderManager getInstance() {
        return INSTANCE;
    }

    public void placeOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }

    public Order findOrder(int orderId) {

        for (Order order : orders) {

            if (order.getOrderId() == orderId) {
                return order;
            }
        }

        return null;
    }
}
