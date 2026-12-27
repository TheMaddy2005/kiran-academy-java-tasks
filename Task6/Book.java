import java.util.Scanner;

public class Book {

    private String title;
    private String author;
    private double price;

    public Book() {
        title = "Not given";
        author = "Not given";
        price = 0.0;
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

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

    public void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter book title: ");
        title = sc.nextLine();

        System.out.print("Enter book author: ");
        author = sc.nextLine();

        System.out.print("Enter book price: ");
        price = sc.nextDouble();
    }

    public void show() {
        System.out.println("Book title  : " + title);
        System.out.println("Book author : " + author);
        System.out.println("Book price  : " + price);
    }
}
