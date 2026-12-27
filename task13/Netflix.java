package task13;

import java.util.Scanner;

public class Netflix {

    private static Netflix[] customers = new Netflix[10];
    private static int customerCount = 0;

    private String customerName;
    private String plan;
    private double subscription;

    public Netflix() {
        customerName = "Not given";
        plan = "Not given";
        subscription = 0.0;
        addToStore(this);
    }

    public Netflix(String customerName, String plan, double subscription) {
        this.customerName = customerName;
        this.plan = plan;
        this.subscription = subscription;
        addToStore(this);
    }

    public static int getCustomerCount() {
        return customerCount;
    }

    public static int getStoreSize() {
        return customers.length;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public double getSubscription() {
        return subscription;
    }

    public void setSubscription(double subscription) {
        this.subscription = subscription;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter customer name: ");
        setCustomerName(sc.nextLine());
        System.out.print("Enter plan: ");
        setPlan(sc.nextLine());
        System.out.print("Enter subscription: ");
        setSubscription(sc.nextDouble());
        sc.nextLine();
        System.out.println();
    }

    public void show() {
        System.out.println("Customer name : " + customerName);
        System.out.println("Plan          : " + plan);
        System.out.println("Subscription  : " + subscription);
        System.out.println();
    }

    private static void addToStore(Netflix customer) {
        if (customerCount < customers.length) {
            customers[customerCount] = customer;
            customerCount++;
        } else {
            System.out.println("Store is full, cannot add more than " + customers.length + " customers.");
        }
    }

    public static Netflix findByCustomerName(String customerName) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerName().equalsIgnoreCase(customerName)) {
                return customers[i];
            }
        }
        return null;
    }

    public static boolean deleteCustomer(String customerName) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerName().equalsIgnoreCase(customerName)) {
                for (int j = i; j < customerCount - 1; j++) {
                    customers[j] = customers[j + 1];
                }
                customers[customerCount - 1] = null;
                customerCount--;
                return true;
            }
        }
        return false;
    }

    public static void sortBySubscriptionHighToLow() {
        for (int i = 0; i < customerCount - 1; i++) {
            for (int j = 0; j < customerCount - 1 - i; j++) {
                if (customers[j].getSubscription() < customers[j + 1].getSubscription()) {
                    Netflix temporary = customers[j];
                    customers[j] = customers[j + 1];
                    customers[j + 1] = temporary;
                }
            }
        }
    }

    public static void showAll() {
        if (customerCount == 0) {
            System.out.println("No customers yet.");
            System.out.println();
            return;
        }
        for (int i = 0; i < customerCount; i++) {
            System.out.println("Customer " + (i + 1) + ":");
            customers[i].show();
        }
    }
}
