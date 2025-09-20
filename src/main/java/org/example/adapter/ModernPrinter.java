package org.example.adapter;

interface ModernPrinter {
    void print(String content);

    void scan();

    void copy(int copies);

    String getStatus();
}
