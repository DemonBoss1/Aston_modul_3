package org.example.proxy;

// 2. RealSubject - реальный объект
class RealImage implements Image {
    private String filename;
    private long size;
    private boolean loaded = false;

    public RealImage(String filename) {
        this.filename = filename;
        this.size = simulateImageSize(filename);
        System.out.println("Создан RealImage для: " + filename + " (размер: " + size + " KB)");
    }

    private long simulateImageSize(String filename) {
        // Симуляция размера файла на основе имени
        return filename.length() * 100L;
    }

    @Override
    public void load() {
        if (!loaded) {
            System.out.println("🔄 Загрузка изображения из диска: " + filename);
            // Симуляция тяжелой операции загрузки
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            loaded = true;
            System.out.println("✅ Изображение загружено: " + filename);
        }
    }

    @Override
    public void display() {
        load(); // Загружаем если еще не загружено
        System.out.println("🎨 Отображение изображения: " + filename + " (" + size + " KB)");
    }

    @Override
    public String getFilename() {
        return filename;
    }

    @Override
    public long getSize() {
        return size;
    }

    public boolean isLoaded() {
        return loaded;
    }
}
