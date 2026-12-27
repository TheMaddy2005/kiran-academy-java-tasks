import java.util.Scanner;

/*
 * Task 6 - class Book
 *
 * The task asks for:
 *  - properties of Book
 *  - a method to accept and show the properties
 *  - encapsulation
 *  - a non-parameterized constructor and a parameterized constructor
 *
 * Encapsulation means the properties are "private", so they cannot be changed
 * from outside the class directly. Other classes use the public getters,
 * setters, accept() and show() methods instead.
 */
public class Book {

    // Properties (fields) of a Book. private = data hiding.
    private String title;
    private String author;
    private double price;

    // 1) Non-parameterized (default) constructor.
    //    It runs when we write "new Book()" with no values.
    public Book() {
        title = "Not given";
        author = "Not given";
        price = 0.0;
    }

    // 2) Parameterized constructor.
    //    It runs when we write "new Book("Java Basics", "R. Sharma", 450)".
    //    "this.title" is the field, "title" is the value we received.
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // ---- Getters and setters (encapsulation) ----

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Price cannot be negative.");
        } else {
            this.price = price;
        }
    }

    // ---- Accept and show the properties ----

    // Accept: take the property values from the user (keyboard).
    public void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter book title: ");
        title = sc.nextLine();

        System.out.print("Enter book author: ");
        author = sc.nextLine();

        System.out.print("Enter book price: ");
        price = sc.nextDouble();
    }

    // Show: print the property values on the screen.
    public void show() {
        System.out.println("Book title  : " + title);
        System.out.println("Book author : " + author);
        System.out.println("Book price  : " + price);
    }
}
