package org.homework.task17.task1;

/**
 * Задание 1.
 * Найти первое число от 10, которое делится на 7, пропуская чётные.
 */
public class Program {
    public static void main(String[] args) {

        int start = 10;

        for (int i = start; ; i++) {
            // Пропускаем чётные
            if (i % 2 == 0) {
                continue;
            }

            // Проверяем делимость на 7
            if (i % 7 == 0) {
                System.out.println("Первое подходящее число: " + i);
                break;
            }
        }
    }
}
