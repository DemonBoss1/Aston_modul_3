package org.example.adapter;

import java.util.List;

interface ModernAudioPlayer {
    void play(String filename);

    void stop();

    void pause();

    void setVolume(int level);

    List<String> getSupportedFormats();
}
