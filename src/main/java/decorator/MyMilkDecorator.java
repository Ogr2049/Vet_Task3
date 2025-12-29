package decorator;

public class MyMilkDecorator extends MyCoffeeDecorator {
    public MyMilkDecorator(MyCoffee myCoffee) {
        super(myCoffee);
    }
    
    @Override
    public double myGetCost() {
        return super.myGetCost() + 25.0;
    }
    
    @Override
    public String myGetDescription() {
        return super.myGetDescription() + ", с молоком";
    }
}