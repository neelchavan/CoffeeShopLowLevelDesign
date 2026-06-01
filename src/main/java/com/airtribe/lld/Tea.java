package main.java.com.airtribe.lld;

public class Tea extends Beverage{
    @Override
    public String getDescription() {
        return "Tea";
    }

    @Override
    public double getCost() {
        return 1.5;
    }
}
