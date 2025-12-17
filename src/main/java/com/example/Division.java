package com.example;

import java.util.Objects;

/**
 * Класс, описывающий подразделение.
 */
public class Division {
    private static long idCounter = 0; // Статический счетчик для генерации ID

    private Long id;
    private String name;

    public Division(String name) {
        this.id = ++idCounter; // Генерируем уникальный ID
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Division{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}