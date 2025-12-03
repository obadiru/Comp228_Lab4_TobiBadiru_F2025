package com.lab3.wk5;

public class SavingsAccount_TB extends BankAccount_TB
{
    // constructor calls parent using super
    public SavingsAccount_TB(String accountNumber, double balance)
    {
        super(accountNumber, balance);
    }

    // override withdraw to prevent balance going below $50
    public void withdraw(double amount)
    {
        // only allow withdrawal if at least $50 will remain
        if (balance - amount >= 50)
        {
            balance = balance - amount;
        }
        // do nothing (withdrawal not allowed)
    }
}
