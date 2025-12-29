package adapter;

public class MyMp4Player implements MyAdvancedMediaPlayer {
    @Override
    public void myPlayVlc(String myFileName) {
        System.out.println("MP4 плеер пытается воспроизвести VLC файл: " + myFileName);
        System.out.println("Загрузка VLC кодеков...");
        System.out.println("Декодирование VLC формата...");
        System.out.println("Воспроизведение VLC файла через MP4 плеер!");
    }
    
    @Override
    public void myPlayMp4(String myFileName) {
        System.out.println("Воспроизведение MP4 файла: " + myFileName);
        System.out.println("Загрузка H.264 кодеков...");
        System.out.println("Декодирование видео MPEG-4...");
        System.out.println("Декодирование аудио AAC...");
        System.out.println("Синхронизация аудио и видео...");
        System.out.println("MP4 файл успешно воспроизведен!");
    }
}