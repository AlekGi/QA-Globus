package org.homework.task18.task1;

public class Calculator {

    public int summ(int a, int b) {
        return a + b;
    }

    public int summ(int a, int b, int c) {
        return a + b + c;
    }

    public int summ(int a, int b,  int c, int d) {
        return a + b +  c + d;
    }

    public void print(int a, int b) {
        System.out.println("a + b = " + summ(a, b));
    }
    public void print(int a, int b, int c) {
        System.out.println("a + b + c = " + summ(a, b, c));
    }
    public void print(int a, int b, int c, int d) {
        System.out.println("a + b + c + d = " + summ(a, b, c, d));
    }
}
