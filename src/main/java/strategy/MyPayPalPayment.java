package strategy;

public class MyPayPalPayment implements MyPaymentStrategy {
    private String myEmail;
    
    public MyPayPalPayment(String myEmail) {
        this.myEmail = myEmail;
    }
    
    @Override
    public void myPay(double myAmount) {
        System.out.println("Оплачено " + myAmount + " через PayPal аккаунт " + myEmail);
    }
}