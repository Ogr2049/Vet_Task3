package decorator;

public class MySimpleCoffee implements MyCoffee {
    @Override
    public double myGetCost() {
        return 100.0;
    }
    
    @Override
    public String myGetDescription() {
        return "Простой кофе";
    }
}