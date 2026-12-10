package org.homework.task15.task3;

import java.util.Scanner;

/**
 * Задание 3.
 * Подсчёт "стоимости" с использованием констант
 */
public class Program {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final double PRICE_PER_KG = 250.50;     // цена за кг
        final double DISCOUNT = 0.10;           // скидка
        final int MIN_KG_FOR_DISCOUNT = 10;     // 10кг нужно для получения скидки
        double result;

        while (true) {
            System.out.println("Введите количество покупаемых килограмм (или 'exit' или 'выход' для выхода): ");
            String input = scanner.nextLine().trim();

            // Условие выхода
            if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("выход")) {
                System.out.println("Выход из программы.");
                break;
            }

            // Проверка на число
            int kg;
            try {
                kg = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число или 'exit' или 'выход'.");
                continue;
            }

            // Проверка на положительное значение
            if (kg <= 0) {
                System.out.println("Количество должно быть больше нуля.");
                continue;
            }

            // Скидка
            double discount = PRICE_PER_KG * kg * DISCOUNT;

            // Расчет скидки
            if (kg >= MIN_KG_FOR_DISCOUNT) {
                result = (PRICE_PER_KG * kg) - (discount);
                System.out.println("Стоимость с учётом скидки: " + result + "\n");
            } else {
                result =  PRICE_PER_KG * kg;
                System.out.println("Стоимость составит: " + result
                        + "\nСкидка действует, если количество килограмм больше или равно "
                        + MIN_KG_FOR_DISCOUNT + " кг." + "\n");
            }
        }
        scanner.close();
    }
}
