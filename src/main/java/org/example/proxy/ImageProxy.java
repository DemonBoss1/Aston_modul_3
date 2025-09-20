package org.example.proxy;

import java.util.HashMap;
import java.util.Map;

// 3. Proxy - заместитель
class ImageProxy implements Image {
    private RealImage realImage;
    private String filename;
    private long accessCount = 0;
    private static Map<String, Image> cache = new HashMap<>();

    public ImageProxy(String filename) {
        this.filename = filename;
        System.out.println("Создан Proxy для: " + filename);
    }

    // Метод для получения экземпляра (с кэшированием)
    public static Image getImage(String filename) {
        if (!cache.containsKey(filename)) {
            cache.put(filename, new ImageProxy(filename));
        }
        return cache.get(filename);
    }

    private void ensureRealImageExists() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
    }

    @Override
    public void load() {
        ensureRealImageExists();
        realImage.load();
    }

    @Override
    public void display() {
        accessCount++;
        System.out.println("👆 Запрос на отображение #" + accessCount + " для: " + filename);

        ensureRealImageExists();
        realImage.display();
    }

    @Override
    public String getFilename() {
        return filename;
    }

    @Override
    public long getSize() {
        ensureRealImageExists();
        return realImage.getSize();
    }

    public long getAccessCount() {
        return accessCount;
    }

    public boolean isRealImageCreated() {
        return realImage != null;
    }

    // Статические методы для управления кэшем
    public static void clearCache() {
        cache.clear();
        System.out.println("🗑️ Кэш прокси очищен");
    }

    public static int getCacheSize() {
        return cache.size();
    }
}
