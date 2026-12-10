package org.homework.task14.task4;

/**
 * Задача 4:
 * Вывести високосный год или нет
 * int year = 2024
 */
public class Program {
    public static void main(String[] args) {

        // Инициализация переменной (год)
        int year = 2024;

        // Проверка, является ли год високосным
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " - високосный год");
        } else {
            System.out.println(year + " - не високосный год");
        }

    }
}
