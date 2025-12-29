package chain;

public abstract class MyLogger {
    public static int MY_INFO = 1;
    public static int MY_DEBUG = 2;
    public static int MY_ERROR = 3;
    
    protected int myLevel;
    protected MyLogger myNextLogger;
    
    public void setMyNextLogger(MyLogger myNextLogger) {
        this.myNextLogger = myNextLogger;
    }
    
    public void myLogMessage(int myLevel, String myMessage) {
        if (this.myLevel <= myLevel) {
            myWrite(myMessage);
        }
        if (myNextLogger != null) {
            myNextLogger.myLogMessage(myLevel, myMessage);
        }
    }
    
    abstract protected void myWrite(String myMessage);
}