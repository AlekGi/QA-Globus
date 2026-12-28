package org.homework.task18.task1;

public class Program {
    public static void main(String[] args) {

        int a = 1;
        int b = 2;
        int c = 3;
        int d = 4;

        Calculator calculator = new Calculator();

        calculator.summ(a, b);           // Вызов метода калькулятора (сложение) 2х чисел
        calculator.print(a, b);          // Результат выводим на экран
        calculator.summ(a, b, c);        // Вызов метода калькулятора (сложение) 3х чисел
        calculator.print(a, b, c);       // Результат выводим на экран
        calculator.summ(a, b, c, d);     // Вызов метода калькулятора (сложение) 4х чисел
        calculator.print(a, b, c, d);    // Результат выводим на экран

    }
}
