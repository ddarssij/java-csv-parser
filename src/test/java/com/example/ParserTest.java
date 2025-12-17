package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Тесты для проверки корректности создания объектов.
 */
class ParserTest {

    @Test
    void testPersonCreation() {
        // Создаем тестовые данные
        Division div = new Division("Marketing");
        LocalDate date = LocalDate.of(1990, 1, 1);
        BigDecimal salary = new BigDecimal("5000");

        Person person = new Person(100L, "TestUser", "Male", date, div, salary);

        // Проверяем, что объект не null
        Assertions.assertNotNull(person);
        // Проверяем, что метод toString содержит имя (простая проверка)
        Assertions.assertTrue(person.toString().contains("TestUser"));
        Assertions.assertTrue(person.toString().contains("Marketing"));
    }

    @Test
    void testDivisionIdGeneration() {
        // Создаем два подразделения
        Division div1 = new Division("A");
        Division div2 = new Division("B");

        // Проверяем, что ID генерируются и они разные
        Assertions.assertNotNull(div1.getId());
        Assertions.assertNotNull(div2.getId());
        Assertions.assertNotEquals(div1.getId(), div2.getId());
        
        System.out.println("Div1 ID: " + div1.getId());
        System.out.println("Div2 ID: " + div2.getId());
    }
}