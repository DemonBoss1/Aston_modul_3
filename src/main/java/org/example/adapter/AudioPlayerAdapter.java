package org.example.adapter;

import java.util.Arrays;
import java.util.List;

class AudioPlayerAdapter implements ModernAudioPlayer {
    private LegacyAudioPlayer legacyAudioPlayer;

    public AudioPlayerAdapter(LegacyAudioPlayer legacyAudioPlayer) {
        this.legacyAudioPlayer = legacyAudioPlayer;
    }

    @Override
    public void play(String filename) {
        // Определяем формат и адаптируем вызов
        if (filename.toLowerCase().endsWith(".mp3")) {
            legacyAudioPlayer.playMp3(filename);
        } else {
            System.out.println("🎵 Конвертация " + filename + " в MP3...");
            legacyAudioPlayer.playMp3(filename.replaceAll("\\..+$", ".mp3"));
        }
    }

    @Override
    public void stop() {
        legacyAudioPlayer.stopPlayback();
    }

    @Override
    public void pause() {
        System.out.println("⏸️ Пауза не поддерживается старым плеером");
    }

    @Override
    public void setVolume(int level) {
        legacyAudioPlayer.setVolume(level);
    }

    @Override
    public List<String> getSupportedFormats() {
        return Arrays.asList("mp3"); // Старый плеер поддерживает только MP3
    }
}
