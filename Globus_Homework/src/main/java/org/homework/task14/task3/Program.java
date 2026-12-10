package org.homework.task14.task3;

/**
 * Задача 3:
 * Определить знак числа
 * int number = -5
 */
public class Program {
    public static void main(String[] args) {

        // Инициализация переменной number
        int number = -5;

        // Проверка, какой знак у числа
        if (number >= 0) {
            System.out.println(number + " - у числа положительный знак");
        } else {
            System.out.println(number + " - у числа отрицательный знак");
        }

    }
}
