package chain;

public class MyConsoleLogger extends MyLogger {
    public MyConsoleLogger(int myLevel) {
        this.myLevel = myLevel;
    }
    
    @Override
    protected void myWrite(String myMessage) {
        System.out.println("Консольный лог: " + myMessage);
    }
}