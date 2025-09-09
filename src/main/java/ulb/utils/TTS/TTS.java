package ulb.utils.TTS;

import com.sun.speech.freetts.Voice;
import com.sun.speech.freetts.VoiceManager;

public class TTS {
    private static final VoiceManager voiceManager = VoiceManager.getInstance();
    private Voice voice;

    public TTS() {
        System.setProperty("freetts.voices",
                           "com.sun.speech.freetts.en.us.cmu_us_kal.KevinVoiceDirectory");
    }

    public void stopSpeaking() {
        if (this.voice != null)
            this.voice.deallocate();
    }

    public void speak(String text) {
        this.voice = TTS.voiceManager.getVoice("kevin16");
        this.voice.allocate();
        this.voice.speak(text);
        this.voice.deallocate();
    }
}
