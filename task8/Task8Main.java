package task8;

import java.util.Scanner;

public class Task8Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account firstAccount = new Account();
        firstAccount.showHeading("Account 1: created with the non-parameterized constructor");
        firstAccount.accept(sc);
        firstAccount.showHeading("Account 1 details:");
        firstAccount.show();

        Account secondAccount = new Account("SBIN0001234", 25000.00);
        secondAccount.showHeading("Account 2: created with the parameterized constructor");
        secondAccount.showHeading("Account 2 details:");
        secondAccount.show();

        secondAccount.setBalance(27500.00);
        secondAccount.showHeading("Account 2 after setBalance(27500.00):");
        secondAccount.show();

        secondAccount.showBalance("Reading one property with a getter: ");

        Account thirdAccount = new Account("", 1000.00);
        thirdAccount.showHeading("Account 3: created with a blank account number");
        thirdAccount.show();

        Account fourthAccount = new Account(null, -500.00);
        fourthAccount.showHeading("Account 4: created with a null account number and a negative balance");
        fourthAccount.show();

        sc.close();
    }
}
