package org.homework.task17.task2;

import java.util.Arrays;
import java.util.Random;

/**
 * Задание 2.
 * Напиши программу, которая:
 * Заполняет массив из 10 случайных чисел от 1 до 100.
 * Выводит массив.
 * Находит сумму, среднее, максимум, минимум.
 * Считает количество чётных и нечётных.
 * Разворачивает массив и выводит его.
 * Сортирует и выводит отсортированный массив.
 */
public class Program {
    public static void main(String[] args) {

        Random random = new Random();
        int[] array = new int[10];

        // Заполняет массив из 10 случайных чисел от 1 до 100.
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100);
        }

        // Вывод массива
        System.out.println("Массив: " + Arrays.toString(array));

        // 2. Считаем сумму, максимум, минимум
        int sum = 0;
        int max = array[0];
        int min = array[0];

        for (int i = 0; i < array.length; i++) {
            sum += array[i];

            if (array[i] > max) {
                max = array[i];
            }
            if (array[i] < min) {
                min = array[i];
            }
        }

        System.out.println("Сумма:   " + sum);
        System.out.println("Максимум: " + max);
        System.out.println("Минимум:  " + min);

        // Считаем количество чётных и нечётных
        int even = 0;
        int odd = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                even += 1;
            } else  {
                odd += 1;
            }
        }

        System.out.println("Количество чётных цифр:   " + even);
        System.out.println("Количество нечётных цифр: " + odd);

        // Разворачивание массива и вывод его
        int[] reversed = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            reversed[i] = array[array.length - i - 1];
        }

        System.out.println("Развёрнутый массив:     " + Arrays.toString(reversed));

        // Сортируем и выводим отсортированный массив
        for (int i = 0; i < reversed.length; i++) {
            for (int j = 0; j < reversed.length - 1; j++) {
                if (reversed[j] > reversed[j + 1]) {
                    int temp = reversed[j];
                    reversed[j] = reversed[j + 1];
                    reversed[j + 1] = temp;
                }
            }
        }

        System.out.println("Отсортированный массив: " +  Arrays.toString(reversed));

    }
}
