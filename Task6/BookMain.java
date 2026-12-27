/*
 * Task 6 - main class.
 * It creates objects of Book in both ways: with the non-parameterized
 * constructor (then filling the values with accept()) and with the
 * parameterized constructor (values given directly).
 */
public class BookMain {

    public static void main(String[] args) {

        // ---- Object 1: non-parameterized constructor + accept() ----
        Book book1 = new Book(); // default values are set inside Book()
        System.out.println("Book 1: created with the non-parameterized constructor");
        book1.accept();          // user types the properties
        System.out.println();
        System.out.println("Book 1 details:");
        book1.show();

        // ---- Object 2: parameterized constructor ----
        Book book2 = new Book("Let Us Java", "Yashavant Kanetkar", 425.00);
        System.out.println();
        System.out.println("Book 2: created with the parameterized constructor");
        System.out.println("Book 2 details:");
        book2.show();

        // ---- Encapsulation: change one property through a setter ----
        book2.setPrice(399.00);
        System.out.println();
        System.out.println("Book 2 after setPrice(399.00):");
        book2.show();

        // A getter reads one property without touching the others.
        System.out.println();
        System.out.println("Reading one property with a getter: author = " + book2.getAuthor());
    }
}
