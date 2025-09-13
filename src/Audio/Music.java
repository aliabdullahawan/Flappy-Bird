package Audio;

import javax.sound.sampled.*;
import javax.sound.sampled.LineEvent.Type;

import java.net.URL;

public class Music {
    Clip musicClip;
    URL url[] = new URL[15];

    public Music() {
        url[0] = getClass().getResource("/Music/BackGround_Music_1.wav");
        url[1] = getClass().getResource("/Music/BackGround_Music_2.wav");
        url[2] = getClass().getResource("/Music/GameOver_1.wav");
        url[3] = getClass().getResource("/Music/Count_Down.wav");
        url[4] = getClass().getResource("/Music/Start_Beep.wav");
        url[5] = getClass().getResource("/Music/Flappy_Whoosh.wav");
        url[6] = getClass().getResource("/Music/GameOver_2.wav");
        url[7] = getClass().getResource("/Music/Score_1.wav");
        url[8] = getClass().getResource("/Music/Score_2.wav");
        url[9] = getClass().getResource("/Music/Score_3.wav");
        url[10] = getClass().getResource("/Music/Score_4.wav");
        url[11] = getClass().getResource("/Music/ThemeSong.wav");
    }

    public void playAudio(int i, boolean music) {
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(url[i]);
            Clip clip = AudioSystem.getClip();
            if (music) {
                musicClip = clip;
            }
            clip.open(ais);
            clip.addLineListener(event -> {
                if (event.getType() == Type.STOP) {
                    if (i != 7 && i != 8 && i != 9 && i != 10) {
                        clip.close();
                    }
                }
            });
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void musicLoop(){
        musicClip.loop(Clip.LOOP_CONTINUOUSLY );
    }

    public void MusicStop() {
        if (musicClip != null && musicClip.isRunning()) {
            musicClip.stop();
        }
        if (musicClip != null) {
            musicClip.close();
            musicClip = null;
        }
    }
}
