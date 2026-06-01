package main.java.com.airtribe.lld;

public class KitchenNotifier implements Observer {
    @Override
    public void notify(Order order) {
        System.out.println(
                "[Kitchen] Order "
                        + order.getOrderId()
                        + " is "
                        + order.getStatus());
    }
}
