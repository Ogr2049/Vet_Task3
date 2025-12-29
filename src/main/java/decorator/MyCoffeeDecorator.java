package decorator;

public abstract class MyCoffeeDecorator implements MyCoffee {
    protected MyCoffee myDecoratedCoffee;
    
    public MyCoffeeDecorator(MyCoffee myCoffee) {
        this.myDecoratedCoffee = myCoffee;
    }
    
    @Override
    public double myGetCost() {
        return myDecoratedCoffee.myGetCost();
    }
    
    @Override
    public String myGetDescription() {
        return myDecoratedCoffee.myGetDescription();
    }
}