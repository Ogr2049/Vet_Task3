package chain;

public class MyFileLogger extends MyLogger {
    public MyFileLogger(int myLevel) {
        this.myLevel = myLevel;
    }
    
    @Override
    protected void myWrite(String myMessage) {
        System.out.println("Запись в файл: " + myMessage);
    }
}