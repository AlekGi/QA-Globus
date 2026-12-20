package org.homework.task23;

public class Calculator {

    private int result;

    public int addition(int a, int b) {
        try {
            long temp = (long) a + (long) b;
            if (temp > Integer.MAX_VALUE || temp < Integer.MIN_VALUE) {
                throw new ArithmeticException("Переполнение при сложении");
            }
            result = (int) temp;
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный ввод, введите цифры! ");
            result = 0;
        }
        return result;
    }

    public int subtraction(int a, int b) throws IllegalArgumentException {
        try {
            long temp = (long) a - (long) b;
            if (temp > Integer.MAX_VALUE || temp < Integer.MIN_VALUE) {
                throw new ArithmeticException("Переполнение при вычитании");
            }
            result = (int) temp;
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный ввод, введите цифры! ");
            result = 0;
        }
        return result;
    }

    public int multiplication(int a, int b) throws IllegalArgumentException {
        try {
            long temp = (long) a * (long) b;
            if (temp > Integer.MAX_VALUE || temp < Integer.MIN_VALUE) {
                throw new ArithmeticException("Переполнение при умножении");
            }
            result = (int) temp;
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный ввод, введите цифры! " + e.getMessage());
        }
        return result;
    }

    public int division(int a, int b) throws IllegalArgumentException {
        try {
            if (a == 0 || b == 0) {
                throw new ArithmeticException("Делить на 0 нельзя!");
            }
            if (a == Integer.MIN_VALUE && b == -1) {
                throw new ArithmeticException("Переполнение при делении");
            }
            result = a / b;
        } catch (IllegalArgumentException e) {
            System.out.println("Неверный ввод, введите цифры! " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Делить на 0 нельзя! " + e.getMessage());
        }
        return result;
    }

    @Override
    public String toString() {
        return "Результат вычислений: " + result;
    }
}
