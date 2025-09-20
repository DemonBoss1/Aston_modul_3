package org.example.proxy;

// 1. Интерфейс, общий для RealSubject и Proxy
interface Image {
    void display();

    String getFilename();

    long getSize();

    void load();
}
