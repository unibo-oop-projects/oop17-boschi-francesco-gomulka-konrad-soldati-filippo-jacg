package justAnotherChessGame.util;



import java.io.File;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;


public class AudioPlayer {
    
    private static MediaPlayer player;
    
    public static void createPlayer(String nome) {
        String musicFile = "res/audio/" + nome + ".wav";     // For example 
        Media sound = new Media(new File(musicFile).toURI().toString());        
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        AudioPlayer.player = mediaPlayer;
        
    }
    
    public static void startPlayer() {
        AudioPlayer.player.play();
    }
    
    public static void closePlayer() {
        AudioPlayer.player.stop();
    }
    
    public static void setVolume(double vol1) {
        AudioPlayer.player.setVolume(vol1);
    }
}
