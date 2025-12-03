package com.lab3.wk5;

import java.util.Scanner;

public class DriverMainClass_TobiBadiru
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        // Run 1
        System.out.println("Run 1");
        System.out.print("Enter account number: ");
        String acc = input.nextLine();

        System.out.print("Enter initial balance (e.g. 1500): ");
        double bal = input.nextDouble();

        SavingsAccount_TB account = new SavingsAccount_TB(acc, bal);

        System.out.print("Enter deposit amount (e.g. 1000): ");
        double dep = input.nextDouble();
        account.deposit(dep);
        System.out.println("New balance after depositing: " + account.getBalance());

        // Run 2
        System.out.println("\nRun 2");
        System.out.print("Enter withdraw amount (e.g. 600): ");
        double w1 = input.nextDouble();
        account.withdraw(w1);
        System.out.println("New balance after withdrawing: " + account.getBalance());

        // Run 3
        System.out.println("\nRun 3");
        System.out.print("Enter withdraw amount (e.g. 2500): ");
        double w2 = input.nextDouble();
        account.withdraw(w2);
        System.out.println("New balance after withdrawing: " + account.getBalance());

        input.close();
    }
}
