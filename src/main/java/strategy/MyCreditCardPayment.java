package strategy;

public class MyCreditCardPayment implements MyPaymentStrategy {
    private String myCardNumber;
    
    public MyCreditCardPayment(String myCardNumber) {
        this.myCardNumber = myCardNumber;
    }
    
    @Override
    public void myPay(double myAmount) {
        System.out.println("Оплачено " + myAmount + " с помощью кредитной карты " + myCardNumber);
    }
}