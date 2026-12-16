package util;

import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;

public class SoundEffectListener implements javax.sound.sampled.LineListener {

    @Override
    public void update(LineEvent event) {
        if(event.getType() == (LineEvent.Type.STOP)) {
            Object o = event.getSource();
            if(o instanceof Clip) {
                Clip clip = (Clip) o;
                //clip.setFramePosition(0);
                clip.close();
            }
        }
    }

}
