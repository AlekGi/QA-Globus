package org.homework.task23;

import java.util.InputMismatchException;
import java.util.Scanner;

public class View {

    Calculator calculator = new Calculator();
    Scanner sc = new Scanner(System.in);
    int result;

    public void input() throws IllegalArgumentException, ArithmeticException {
        while (true) {
            try {
                print("Введите первую цифру: ");
                int a = sc.nextInt();

                print("Введите вторую цифру: ");
                int b = sc.nextInt();

                sc.nextLine();

                print("Выберите операцию:\n" +
                        "1 - Сложение\n" +
                        "2 - Вычитание\n" +
                        "3 - Умножение\n" +
                        "4 - Деление\n" +
                        "0 - Выход из программы");

                String choice = sc.nextLine();

                switch (choice) {
                    case "1" -> {
                        result = calculator.addition(a, b);
                        System.out.println("Сумма: " + a + " + " + b + " = " + result);
                    }
                    case "2" -> {
                        result = calculator.subtraction(a, b);
                        System.out.println("Разность: " + a + " - " + b + " = " + result);
                    }
                    case "3" -> {
                        result = calculator.multiplication(a, b);
                        System.out.println("Умножение: " + a + " * " + b + " = " + result);
                    }
                    case "4" -> {
                        result = calculator.division(a, b);
                        System.out.println("Деление: " + a + " / " + b + " = " + result);
                    }
                    case "0" -> {
                        sc.close();
                        return;
                    }
                    default -> print("Некорректный выбор операции, попробуйте снова.");
                }
            } catch (InputMismatchException e) {
                print("Неверный ввод! Введите целое число.");
                sc.nextLine();
            }
        }
    }

    public void print(String msg) {
        System.out.println(msg);
    }
}
