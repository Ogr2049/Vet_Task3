package decorator;

public class MySugarDecorator extends MyCoffeeDecorator {
    private int mySugarSpoons;
    
    public MySugarDecorator(MyCoffee myCoffee, int mySugarSpoons) {
        super(myCoffee);
        this.mySugarSpoons = mySugarSpoons;
    }
    
    @Override
    public double myGetCost() {
        return super.myGetCost() + (mySugarSpoons * 5.0);
    }
    
    @Override
    public String myGetDescription() {
        return super.myGetDescription() + ", с " + mySugarSpoons + " ложками сахара";
    }
}