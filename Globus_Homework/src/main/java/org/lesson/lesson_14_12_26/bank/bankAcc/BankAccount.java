package org.lesson.lesson_14_12_26.bank.bankAcc;

public class BankAccount {

    private String owner;
    private double balance;

    // Оригинальный конструктор
    public BankAccount(String owner, double initial) {
        this.owner = owner;
        this.balance = initial >=0 ? initial : 0;
    }

    // Конструктор без имени держателя аккаунта
    public BankAccount(double initial){
        this.balance = initial >=0 ? initial : 0;
    }

    // Метод положить на аккаунт деньги
    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
        }
    }

    // Метод снять деньги
    public boolean withdraw(double amount){
        if (amount > 0 && amount <= balance){
            balance -= amount;
            return true;
        }
        return false;
    }

    public double getBalance(){
        return balance;
    }

    public String getOwner() {
        return owner;
    }
}
