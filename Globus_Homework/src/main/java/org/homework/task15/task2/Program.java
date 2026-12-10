package org.homework.task15.task2;

/**
 * Задание 2.
 * Создай константу для числа π и посчитай площадь круга
 */
public class Program {
    public static void main(String[] args) {

        // Константа для числа π
        final double PI = 3.14; // Вписали обычное значение, но можно и 10+ знаков

        // радиус круга
        double radius = 10.0;

        // Считаем площадь круга
        double area = PI * radius * radius;

        // Вывод результата
        System.out.println("Радиус: " + radius);
        System.out.println("Площадь круга: " + area);
    }
}
