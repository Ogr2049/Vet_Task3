package adapter;

public class MyVlcPlayer implements MyAdvancedMediaPlayer {
    @Override
    public void myPlayVlc(String myFileName) {
        System.out.println("Воспроизведение VLC файла: " + myFileName);
        System.out.println("Декодирование VLC формата...");
        System.out.println("Воспроизведение аудиодорожки...");
        System.out.println("Воспроизведение видеодорожки...");
        System.out.println("VLC файл успешно воспроизведен!");
    }
    
    @Override
    public void myPlayMp4(String myFileName) {
        System.out.println("VLC плеер пытается воспроизвести MP4 файл: " + myFileName);
        System.out.println("Конвертация MP4 в VLC формат...");
        System.out.println("Воспроизведение конвертированного файла...");
        System.out.println("MP4 файл воспроизведен через VLC плеер!");
    }