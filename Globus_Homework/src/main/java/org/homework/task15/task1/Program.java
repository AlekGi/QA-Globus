package org.homework.task15.task1;

/**
 * Задание 1.
 * Объяви переменные всех 8 примитивных типов и выведи их значения
 */
public class Program {
    public static void main(String[] args) {

        // Объявление 8-ми примитивных типов
        byte b = 100;
        short s = 1000;
        int i = 12;
        long l = 123456789L;
        float f = 3.14f;
        double d = 2.12345;
        char c = 'Ы';
        boolean flag = true;

        // Вывод значения 8-ми переменных
        System.out.println("byte:    " + b);
        System.out.println("short:   " + s);
        System.out.println("int:     " + i);
        System.out.println("long:    " + l);
        System.out.println("float:   " + f);
        System.out.println("double:  " + d);
        System.out.println("char:    " + c);
        System.out.println("boolean: " + flag);
    }
}
