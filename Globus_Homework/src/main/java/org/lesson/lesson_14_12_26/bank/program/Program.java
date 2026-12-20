package org.lesson.lesson_14_12_26.bank.program;

import org.lesson.lesson_14_12_26.bank.bankAcc.BankAccount;

public class Program {
    public static void main(String[] args) {

        BankAccount bankAccount = new BankAccount("Олег", 0); // Первый аккаунт

        bankAccount.deposit(500); // Положили деньги
        bankAccount.withdraw(300); // Сняли деньги
        System.out.println(bankAccount.getOwner()); // Получили значение о держателе аккаунта, вывели на экран
        System.out.println(bankAccount.getBalance()); // Получили значение о текущем состоянии баланса, вывели на экран

        BankAccount bankAccount2 = new BankAccount(0); // Второй аккаунт без имени держателя
        bankAccount2.deposit(1000); // Положили деньги
        bankAccount2.withdraw(500); // Сняли деньги
        System.out.println(bankAccount2.getBalance()); // Получили значение о текущем состоянии баланса, вывели на экран
    }
}
