package util;

import java.io.File;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundEffectHelper {
    public static Clip getSoundeffect(String soundeffect) {
        try {
            AudioInputStream is = AudioSystem.getAudioInputStream(new File(soundeffect));
            Clip clip = AudioSystem.getClip();
            clip.open(is);
            clip.addLineListener(new SoundEffectListener());
            is.close();
            return clip;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
        
    }
}
