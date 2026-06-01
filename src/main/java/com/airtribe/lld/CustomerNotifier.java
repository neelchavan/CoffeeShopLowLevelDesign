package main.java.com.airtribe.lld;

public class CustomerNotifier implements Observer {
    private String customerName;

    @Override
    public void notify(Order order) {
        System.out.println(
                "[Customer] Order "
                        + order.getOrderId()
                        + " is "
                        + order.getStatus());
    }
}
