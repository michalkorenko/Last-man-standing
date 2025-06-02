package org.example.lastmanstadning;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class AudioManager {
    private MediaPlayer menuMusicPlayer;
    private MediaPlayer gameMusicPlayer;
    private static AudioManager instance;
    private boolean isMuted = false;

    public static AudioManager getInstance() {
        if (instance == null) {
            instance = new AudioManager();
        }
        return instance;
    }

    private AudioManager() {
        try {
            URL menuMusicUrl = getClass().getResource("/menu_music.mp3.mp3");
            URL gameMusicUrl = getClass().getResource("/game_music2.mp3");

            if (menuMusicUrl != null) {
                Media menuMusic = new Media(menuMusicUrl.toString());
                menuMusicPlayer = new MediaPlayer(menuMusic);
                menuMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                menuMusicPlayer.setVolume(0.5);
            }

            if (gameMusicUrl != null) {
                Media gameMusic = new Media(gameMusicUrl.toString());
                gameMusicPlayer = new MediaPlayer(gameMusic);
                gameMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                gameMusicPlayer.setVolume(0.4);
            }
        } catch (Exception e) {
            System.err.println("Error loading audio: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void playMenuMusic() {
        stopAllMusic();
        if (menuMusicPlayer != null && !isMuted) {
            menuMusicPlayer.play();
        }
    }

    public void playGameMusic() {
        stopAllMusic();
        if (gameMusicPlayer != null && !isMuted) {
            gameMusicPlayer.play();
        }
    }

    public void stopAllMusic() {
        if (menuMusicPlayer != null) {
            menuMusicPlayer.stop();
        }
        if (gameMusicPlayer != null) {
            gameMusicPlayer.stop();
        }
    }
}