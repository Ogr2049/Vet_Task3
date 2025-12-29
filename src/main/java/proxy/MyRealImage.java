package proxy;

public class MyRealImage implements MyImage {
    private String myFileName;
    
    public MyRealImage(String myFileName) {
        this.myFileName = myFileName;
        myLoadFromDisk();
    }
    
    private void myLoadFromDisk() {
        System.out.println("Загрузка изображения " + myFileName + " с диска...");
    }
    
    @Override
    public void myDisplay() {
        System.out.println("Отображение изображения: " + myFileName);
    }
    
    @Override
    public String myGetFileName() {
        return myFileName;
    }
}