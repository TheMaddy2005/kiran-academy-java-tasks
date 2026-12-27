package task13;

import java.util.Scanner;

public class NetflixManager {

    private Scanner sc;

    public NetflixManager(Scanner sc) {
        this.sc = sc;
    }

    public void run() {
        showMenu();
        while (true) {
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                addCustomer();
            } else if (choice == 2) {
                searchCustomer();
            } else if (choice == 3) {
                updateCustomer();
            } else if (choice == 4) {
                deleteCustomer();
            } else if (choice == 5) {
                showAllCustomers();
            } else if (choice == 6) {
                System.out.println("Bye.");
                break;
            } else {
                System.out.println("Invalid choice, enter 1 to 6.");
                System.out.println();
            }
        }
    }

    private void showMenu() {
        System.out.println("1. Add Customer");
        System.out.println("2. Search Customer");
        System.out.println("3. Update Customer");
        System.out.println("4. Delete Customer");
        System.out.println("5. Show All Customer");
        System.out.println("6. Exit");
        System.out.println();
    }

    private void addCustomer() {
        if (Netflix.getCustomerCount() >= Netflix.getStoreSize()) {
            System.out.println("Store is full, cannot add more than " + Netflix.getStoreSize() + " customers.");
            System.out.println();
            return;
        }
        Netflix customer = new Netflix();
        customer.accept(sc);
        System.out.println("Customer added:");
        customer.show();
    }

    private void searchCustomer() {
        System.out.print("Enter customer name to search: ");
        String customerName = sc.nextLine();
        Netflix customer = Netflix.findByCustomerName(customerName);
        if (customer == null) {
            System.out.println("Customer not found: " + customerName);
            System.out.println();
        } else {
            System.out.println("Customer found:");
            customer.show();
        }
    }

    private void updateCustomer() {
        System.out.print("Enter customer name to update: ");
        String customerName = sc.nextLine();
        Netflix customer = Netflix.findByCustomerName(customerName);
        if (customer == null) {
            System.out.println("Customer not found: " + customerName);
            System.out.println();
        } else {
            System.out.println("Current details:");
            customer.show();
            customer.accept(sc);
            System.out.println("Customer updated:");
            customer.show();
        }
    }

    private void deleteCustomer() {
        System.out.print("Enter customer name to delete: ");
        String customerName = sc.nextLine();
        if (Netflix.deleteCustomer(customerName)) {
            System.out.println("Customer deleted: " + customerName);
            System.out.println();
        } else {
            System.out.println("Customer not found: " + customerName);
            System.out.println();
        }
    }

    private void showAllCustomers() {
        Netflix.sortBySubscriptionHighToLow();
        System.out.println("All customers, sorted by subscription high to low:");
        System.out.println();
        Netflix.showAll();
    }
}
