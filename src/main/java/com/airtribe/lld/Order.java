package main.java.com.airtribe.lld;

import main.java.com.airtribe.lld.enums.OrderStatus;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final int orderId;
    private final Beverage beverage;
    private OrderStatus status;
    private final List<Observer> observers;

    public Order(int orderId, Beverage beverage) {
        this.orderId = orderId;
        this.beverage = beverage;
        this.status = OrderStatus.PLACED;
        this.observers = new ArrayList<>();
    }

    public int getOrderId(){
        return this.orderId;
    }

    public Beverage getBeverage(){
        return this.beverage;
    }

    public OrderStatus getStatus(){
        return status;
    }

    public void addObserver(Observer observer){
        observers.add(observer);
    }

    public void removeObserver(Observer observer){
        observers.remove(observer);
    }

    public void updateStatus(OrderStatus status){
        this.status=status;
        notifyObservers();
    }

    private void notifyObservers(){
        for (Observer observer : observers) {
            observer.notify(this);
        }
    }

}
