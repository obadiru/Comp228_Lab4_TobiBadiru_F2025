package com.lab3.wk5;

public class BankAccount_TB
{
    public final String accountNumber;
    public double balance;

    // constructor
    public BankAccount_TB(String accountNumber, double balance)
    {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount)
    {
        balance = balance + amount;
    }

    public void withdraw(double amount)
    {
        balance = balance - amount;
    }

    public double getBalance()
    {
        return balance;
    }
}
