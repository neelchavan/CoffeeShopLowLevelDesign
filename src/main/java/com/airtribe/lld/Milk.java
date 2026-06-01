package main.java.com.airtribe.lld;

public class Milk extends BeverageDecorator{
    public Milk (Beverage beverage){
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 1.0;
    }
}
