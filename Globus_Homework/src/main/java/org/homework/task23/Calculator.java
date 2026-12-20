package org.homework.task23;

public class Calculator {

    private int a;
    private int b;
    private int result;

    public int addition(int a, int b) throws IllegalArgumentException {
        try {
            result = a + b;
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный ввод, введите цифры! ");
        }
        return result;
    }

    public int subtraction(int a, int b) throws IllegalArgumentException {
        try {
            result = a - b;
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный ввод, введите цифры! ");
        }
        return result;
    }

    public int multiplication(int a, int b) throws IllegalArgumentException {
        try {
            if (a == 0 || b == 0) {
                throw new IllegalArgumentException("Умножать на 0 нельзя!");
            }
            result = a * b;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return result;
    }

    public int division(int a, int b) throws IllegalArgumentException {
        try {
            result = a / b;
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный ввод, введите цифры! " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Делить на 0 нельзя! " + e.getMessage());
        }
        return result;
    }
}
