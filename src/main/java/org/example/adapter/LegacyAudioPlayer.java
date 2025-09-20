package org.example.adapter;

class LegacyAudioPlayer {
    public void playMp3(String filename) {
        System.out.println("🔊 Воспроизведение MP3: " + filename);
    }

    public void stopPlayback() {
        System.out.println("⏹️ Остановка воспроизведения");
    }

    public void setVolume(int level) {
        System.out.println("🔊 Установка громкости: " + level + "%");
    }
}
