package main.java.com.airtribe.lld;

public class BillingNotifier implements Observer{
    @Override
    public void notify(Order order) {
        System.out.println(
                "[Billing] Order "
                        + order.getOrderId()
                        + " is "
                        + order.getStatus());
    }
}
