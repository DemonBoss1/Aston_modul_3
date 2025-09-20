package org.example.adapter;

// Демонстрация работы паттерна Адаптер
public class AdapterPatternDemo {
    public static void main(String[] args) {
        System.out.println("=== ПАТТЕРН АДАПТЕР (ADAPTER) ===\n");

        System.out.println("1. Адаптер для принтера:");
        LegacyPrinter oldPrinter = new LegacyPrinter();
        ModernPrinter modernPrinter = new PrinterAdapter(oldPrinter);

        modernPrinter.print("Важный документ");
        modernPrinter.scan();
        modernPrinter.copy(3);
        System.out.println("Статус: " + modernPrinter.getStatus());

        System.out.println("\n2. Адаптер для аудиоплеера:");
        LegacyAudioPlayer oldPlayer = new LegacyAudioPlayer();
        ModernAudioPlayer modernPlayer = new AudioPlayerAdapter(oldPlayer);

        modernPlayer.play("song.mp3");
        modernPlayer.play("track.wav"); // Будет сконвертирован в MP3
        modernPlayer.setVolume(80);
        modernPlayer.pause();
        modernPlayer.stop();
        System.out.println("Поддерживаемые форматы: " + modernPlayer.getSupportedFormats());
    }
}
