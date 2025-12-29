package adapter;

public class MyMediaAdapter implements MyMediaPlayer {
    private MyAdvancedMediaPlayer myAdvancedMediaPlayer;
    
    public MyMediaAdapter(String myAudioType) {
        if (myAudioType.equalsIgnoreCase("vlc")) {
            myAdvancedMediaPlayer = new MyVlcPlayer();
        } else if (myAudioType.equalsIgnoreCase("mp4")) {
            myAdvancedMediaPlayer = new MyMp4Player();
        }
    }
    
    @Override
    public void myPlay(String myAudioType, String myFileName) {
        if (myAudioType.equalsIgnoreCase("vlc")) {
            myAdvancedMediaPlayer.myPlayVlc(myFileName);
        } else if (myAudioType.equalsIgnoreCase("mp4")) {
            myAdvancedMediaPlayer.myPlayMp4(myFileName);
        }
    }
}