package builder;

public class MyComputer {
    private String myCPU;
    private String myRAM;
    private String myStorage;
    private String myGPU;
    
    private MyComputer(MyComputerBuilder myBuilder) {
        this.myCPU = myBuilder.myCPU;
        this.myRAM = myBuilder.myRAM;
        this.myStorage = myBuilder.myStorage;
        this.myGPU = myBuilder.myGPU;
    }
    
    @Override
    public String toString() {
        return "Компьютер [CPU=" + myCPU + ", RAM=" + myRAM + 
               ", Storage=" + myStorage + ", GPU=" + myGPU + "]";
    }
    
    public static class MyComputerBuilder {
        private String myCPU;
        private String myRAM;
        private String myStorage;
        private String myGPU = "Встроенная"; // тут соответственно значение по умолчанию
        
        public MyComputerBuilder(String myCPU, String myRAM, String myStorage) {
            this.myCPU = myCPU;
            this.myRAM = myRAM;
            this.myStorage = myStorage;
        }
        
        public MyComputerBuilder setMyGPU(String myGPU) {
            this.myGPU = myGPU;
            return this;
        }
        
        public MyComputer myBuild() {
            return new MyComputer(this);
        }
    }
}