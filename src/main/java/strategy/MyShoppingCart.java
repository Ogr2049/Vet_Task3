package strategy;

public class MyShoppingCart {
    private MyPaymentStrategy myPaymentStrategy;
    
    public void setMyPaymentStrategy(MyPaymentStrategy myPaymentStrategy) {
        this.myPaymentStrategy = myPaymentStrategy;
    }
    
    public void myCheckout(double myAmount) {
        if (myPaymentStrategy == null) {
            System.out.println("Не выбран способ оплаты!");
            return;
        }
        myPaymentStrategy.myPay(myAmount);
    }
}