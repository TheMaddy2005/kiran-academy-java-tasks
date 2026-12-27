package task8;

import java.util.Scanner;

public class Account {

    private String accountNumber;
    private double balance;

    public Account() {
        accountNumber = "Not given";
        balance = 0.0;
    }

    public Account(String accountNumber, double balance) {
        this.accountNumber = "Not given";
        this.balance = 0.0;
        setAccountNumber(accountNumber);
        setBalance(balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            System.out.println("Account number cannot be null or empty.");
        } else {
            this.accountNumber = accountNumber;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
        } else {
            this.balance = balance;
        }
    }

    public void accept(Scanner sc) {
        System.out.print("Enter account number: ");
        setAccountNumber(sc.nextLine());
        System.out.print("Enter balance: ");
        setBalance(sc.nextDouble());
        System.out.println();
    }

    public void showHeading(String heading) {
        System.out.println(heading);
    }

    public void show() {
        System.out.println("Account number : " + accountNumber);
        System.out.println("Balance        : " + balance);
        System.out.println();
    }

    public void showBalance(String heading) {
        System.out.println(heading + "balance = " + balance);
    }
}
