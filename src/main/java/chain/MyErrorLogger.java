package chain;

public class MyErrorLogger extends MyLogger {
    public MyErrorLogger(int myLevel) {
        this.myLevel = myLevel;
    }
    
    @Override
    protected void myWrite(String myMessage) {
        System.out.println("Лог ошибок: " + myMessage);
    }
}