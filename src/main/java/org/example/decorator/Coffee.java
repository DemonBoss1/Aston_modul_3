package org.example.decorator;

// 1. Базовый интерфейс компонента
interface Coffee {
    double getCost();

    String getDescription();

    String getSize();

    void setSize(String size);
}
