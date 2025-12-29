package adapter;

public class MyAudioPlayer implements MyMediaPlayer {
    private MyMediaAdapter myMediaAdapter;
    
    @Override
    public void myPlay(String myAudioType, String myFileName) {
        if (myAudioType.equalsIgnoreCase("mp3")) {
            System.out.println("Воспроизведение MP3 файла: " + myFileName);
        } else if (myAudioType.equalsIgnoreCase("vlc") || 
                   myAudioType.equalsIgnoreCase("mp4")) {
            myMediaAdapter = new MyMediaAdapter(myAudioType);
            myMediaAdapter.myPlay(myAudioType, myFileName);
        } else {
            System.out.println("Неподдерживаемый формат: " + myAudioType);
        }
    }
}