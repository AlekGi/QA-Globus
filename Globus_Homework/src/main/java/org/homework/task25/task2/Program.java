package org.homework.task25.task2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Program {
    public static void main(String[] args) {
        List<List<String>> students = List.of(
                List.of("Михаил", "Андрей", "Олег"),
                List.of("Светлана", "Екатерина", "Наталья"),
                List.of("Михаил", "Светлана", "Андрей"));


        List<String> result = students.stream()
                .flatMap(List::stream)                          // Разворачивание списка в один поток
                .distinct()                                     // Убираем дубликаты
                .sorted(Comparator.comparing(String::length))   // Сортируем по длине
                .toList();

        System.out.println(result); // [Олег, Андрей, Михаил, Наталья, Светлана, Екатерина]
    }
}
