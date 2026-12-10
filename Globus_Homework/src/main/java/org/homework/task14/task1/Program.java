package org.homework.task14.task1;

/**
 * Задача 1:
 * Проверить, является ли число чётным
 * int number = 7
 */
public class Program {
    public static void main(String[] args) {

        // Инициализация переменной
        int number = 7;

        // Проверка числа на чётное или нечётное
        if (number % 2 == 0) {
            System.out.println("Число " + number + " чётное");
        } else {
            System.out.println("Число " + number + " нечётное");
        }

    }
}
