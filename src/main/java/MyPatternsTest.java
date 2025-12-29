import strategy.*;
import chain.*;
import builder.*;
import proxy.*;
import decorator.*;
import adapter.*;

public class MyPatternsTest {
    public static void main(String[] args) {
        System.out.println("=== Тестирование паттернов проектирования ===\n");
        
        
        System.out.println("1. Паттерн СТРАТЕГИЯ:");
        MyShoppingCart myCart = new MyShoppingCart();
        myCart.setMyPaymentStrategy(new MyCreditCardPayment("1234-5678-9012-3456"));
        myCart.myCheckout(1500.50);
        
        myCart.setMyPaymentStrategy(new MyPayPalPayment("user@example.com"));
        myCart.myCheckout(2000.75);
        System.out.println();
        
        
        System.out.println("2. Паттерн ЦЕПОЧКА ОБЯЗАННОСТЕЙ:");
        MyLogger myConsoleLogger = new MyConsoleLogger(MyLogger.MY_INFO);
        MyLogger myFileLogger = new MyFileLogger(MyLogger.MY_DEBUG);
        MyLogger myErrorLogger = new MyErrorLogger(MyLogger.MY_ERROR);
        
        myConsoleLogger.setMyNextLogger(myFileLogger);
        myFileLogger.setMyNextLogger(myErrorLogger);
        
        myConsoleLogger.myLogMessage(MyLogger.MY_INFO, "Информационное сообщение");
        myConsoleLogger.myLogMessage(MyLogger.MY_DEBUG, "Отладочное сообщение");
        myConsoleLogger.myLogMessage(MyLogger.MY_ERROR, "Сообщение об ошибке");
        System.out.println();
        
        
        System.out.println("3. Паттерн СТРОИТЕЛЬ:");
        MyComputer myComputer1 = new MyComputer.MyComputerBuilder("AMD Ryzen 7", "16GB", "512GB SSD")
                .setMyGPU("NVIDIA RTX 3060")
                .myBuild();
        System.out.println("Собранный компьютер: " + myComputer1);
        
        MyDirector myDirector = new MyDirector();
        MyComputer myGamingComputer = myDirector.myCreateGamingComputer();
        System.out.println("Игровой компьютер: " + myGamingComputer);
        
        MyComputer myOfficeComputer = myDirector.myCreateOfficeComputer();
        System.out.println("Офисный компьютер: " + myOfficeComputer);
        System.out.println();
        
        
        System.out.println("4. Паттерн ПРОКСИ:");
        MyImage myImage1 = new MyProxyImage("photo1.jpg");
        MyImage myImage2 = new MyProxyImage("photo2.jpg");
        MyImage myImage3 = new MyRealImage("photo3.jpg");
        
        System.out.println("Первое отображение (через прокси):");
        myImage1.myDisplay();
        
        System.out.println("\nВторое отображение (загружено из кэша):");
        myImage1.myDisplay();
        
        System.out.println("\nНовое изображение через прокси:");
        myImage2.myDisplay();
        
        System.out.println("\nПрямое создание реального изображения:");
        myImage3.myDisplay();
        System.out.println();
        
        
        System.out.println("5. Паттерн ДЕКОРАТОР:");
        MyCoffee mySimpleCoffee = new MySimpleCoffee();
        System.out.println("1. " + mySimpleCoffee.myGetDescription() + " стоит " + mySimpleCoffee.myGetCost() + " руб.");
        
        MyCoffee myCoffeeWithMilk = new MyMilkDecorator(new MySimpleCoffee());
        System.out.println("2. " + myCoffeeWithMilk.myGetDescription() + " стоит " + myCoffeeWithMilk.myGetCost() + " руб.");
        
        MyCoffee myCoffeeWithSugar = new MySugarDecorator(new MySimpleCoffee(), 3);
        System.out.println("3. " + myCoffeeWithSugar.myGetDescription() + " стоит " + myCoffeeWithSugar.myGetCost() + " руб.");
        
        MyCoffee myCoffeeWithMilkAndSugar = new MySugarDecorator(new MyMilkDecorator(new MySimpleCoffee()), 2);
        System.out.println("4. " + myCoffeeWithMilkAndSugar.myGetDescription() + " стоит " + myCoffeeWithMilkAndSugar.myGetCost() + " руб.");
        System.out.println();
        
        
        System.out.println("6. Паттерн АДАПТЕР:");
        MyAudioPlayer myAudioPlayer = new MyAudioPlayer();
        
        System.out.println("\nТест 1 - MP3 файл:");
        myAudioPlayer.myPlay("mp3", "my_song.mp3");
        
        System.out.println("\nТест 2 - MP4 файл через адаптер:");
        myAudioPlayer.myPlay("mp4", "my_movie.mp4");
        
        System.out.println("\nТест 3 - VLC файл через адаптер:");
        myAudioPlayer.myPlay("vlc", "my_video.vlc");
        
        System.out.println("\nТест 4 - Неподдерживаемый формат:");
        myAudioPlayer.myPlay("avi", "my_video.avi");
        
        System.out.println("\nТест 5 - Прямое использование VLC плеера:");
        MyVlcPlayer myVlcPlayer = new MyVlcPlayer();
        myVlcPlayer.myPlayVlc("direct.vlc");
        myVlcPlayer.myPlayMp4("converted.mp4");
        
        System.out.println("\nТест 6 - Прямое использование MP4 плеера:");
        MyMp4Player myMp4Player = new MyMp4Player();
        myMp4Player.myPlayMp4("direct.mp4");
        myMp4Player.myPlayVlc("converted.vlc");
        
        System.out.println("\n=== Тестирование завершено успешно! ===");
    }
}