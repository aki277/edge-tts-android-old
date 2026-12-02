package top.initsnow.edge_tts_android;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public final class VoiceRepositoryTest {
    private static List<VoiceInfo> voices() {
        List<VoiceInfo> voices = new ArrayList<>();
        voices.add(new VoiceInfo("n", "zh-CN-XiaoyiNeural", "zh-CN", "Female", "Xiaoyi"));
        voices.add(new VoiceInfo("n", "en-US-AvaNeural", "en-US", "Female", "Ava"));
        voices.add(new VoiceInfo("n", "en-US-GuyNeural", "en-US", "Male", "Guy"));
        voices.add(new VoiceInfo("n", "hi-IN-MadhurNeural", "hi-IN", "Male", "Madhur"));
        return voices;
    }

    @Test
    public void savedDefaultVoiceDoesNotOverrideRequestedLanguage() {
        VoiceInfo selected = VoiceRepository.selectVoiceForLanguage(
                voices(),
                "zh-CN-XiaoyiNeural",
                "eng",
                "USA"
        );

        assertEquals("en-US-AvaNeural", selected.getShortName());
    }

    @Test
    public void savedDefaultVoiceWinsWithinItsOwnLanguage() {
        VoiceInfo selected = VoiceRepository.selectVoiceForLanguage(
                voices(),
                "en-US-GuyNeural",
                "eng",
                "USA"
        );

        assertEquals("en-US-GuyNeural", selected.getShortName());
    }

    @Test
    public void fallsBackToLanguageWhenCountryHasNoVoice() {
        VoiceInfo selected = VoiceRepository.selectVoiceForLanguage(
                voices(),
                null,
                "eng",
                "GBR"
        );

        assertEquals("en-US-AvaNeural", selected.getShortName());
    }

    @Test
    public void unknownLanguageReturnsNull() {
        assertNull(VoiceRepository.selectVoiceForLanguage(voices(), "en-US-GuyNeural", "fra", "FRA"));
    }

    @Test
    public void missingLanguageReturnsNull() {
        assertNull(VoiceRepository.selectVoiceForLanguage(voices(), "en-US-GuyNeural", "", ""));
    }
}
