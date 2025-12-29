package proxy;

public class MyProxyImage implements MyImage {
    private MyRealImage myRealImage;
    private String myFileName;
    
    public MyProxyImage(String myFileName) {
        this.myFileName = myFileName;
    }
    
    @Override
    public void myDisplay() {
        if (myRealImage == null) {
            System.out.println("Создание прокси для " + myFileName);
            myRealImage = new MyRealImage(myFileName);
        }
        myRealImage.myDisplay();
    }
    
    @Override
    public String myGetFileName() {
        return myFileName;
    }
}