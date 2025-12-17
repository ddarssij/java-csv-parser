package com.example;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;

import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Главный класс приложения для чтения CSV и маппинга в объекты.
 */
public class Main {
    
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        
        // Словарь для хранения уникальных подразделений по имени.
        // Ключ - название подразделения, Значение - объект Division.
        Map<String, Division> divisionMap = new HashMap<>();

        // Форматтер для даты (15.05.1970 -> dd.MM.yyyy)
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        try (InputStream in = getFileStream();
             CSVReader reader = new CSVReaderBuilder(new InputStreamReader(in))
                     .withCSVParser(new CSVParserBuilder().withSeparator(';').build()) // Указываем разделитель ;
                     .withSkipLines(1) // Пропускаем заголовок CSV (первую строку)
                     .build()) {

            if (in == null) {
                throw new FileNotFoundException("Файл foreign_names.csv не найден в ресурсах проекта.");
            }

            String[] nextLine;
            while ((nextLine = reader.readNext()) != null) {
                // Структура строки CSV:
                // [0]-id; [1]-name; [2]-gender; [3]-BirthDate; [4]-Division; [5]-Salary

                // 1. Парсинг простых полей
                Long id = Long.parseLong(nextLine[0]);
                String name = nextLine[1];
                String gender = nextLine[2];
                
                // 2. Парсинг даты
                LocalDate birthDate = LocalDate.parse(nextLine[3], dateFormatter);
                
                // 3. Обработка подразделения (Division)
                String divisionName = nextLine[4];
                // Если такое подразделение уже есть в Map, берем его. Если нет - создаем новое.
                if (!divisionMap.containsKey(divisionName)) {
                    divisionMap.put(divisionName, new Division(divisionName));
                }
                Division division = divisionMap.get(divisionName);

                // 4. Парсинг зарплаты
                BigDecimal salary = new BigDecimal(nextLine[5]);

                // Создаем объект Person и добавляем в список
                Person person = new Person(id, name, gender, birthDate, division, salary);
                people.add(person);
            }

        } catch (IOException | CsvValidationException e) {
            e.printStackTrace();
        }

        // Вывод результатов
        System.out.println("Файл успешно считан!");
        System.out.println("Всего людей: " + people.size());
        
        System.out.println("\nПервые 5 записей:");
        for (int i = 0; i < Math.min(5, people.size()); i++) {
            System.out.println(people.get(i));
        }
    }

    /**
     * Метод пытается найти файл ресурсах (src/main/resources)
     */
    private static InputStream getFileStream() throws FileNotFoundException {
        InputStream in = Main.class.getClassLoader().getResourceAsStream("foreign_names.csv");
        
        if (in == null) {
            System.out.println("Файл найден в ресурсах проекта.");
        }
        
        return in;
    }
}