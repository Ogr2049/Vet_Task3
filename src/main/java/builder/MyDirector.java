package builder;

public class MyDirector {
    public MyComputer myCreateGamingComputer() {
        return new MyComputer.MyComputerBuilder("Intel i9", "32GB", "1TB SSD")
                .setMyGPU("NVIDIA RTX 4080")
                .myBuild();
    }
    
    public MyComputer myCreateOfficeComputer() {
        return new MyComputer.MyComputerBuilder("Intel i5", "16GB", "512GB SSD")
                .myBuild();
    }
}