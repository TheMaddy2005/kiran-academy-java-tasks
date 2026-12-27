public class BookMain {

    public static void main(String[] args) {

        Book book1 = new Book();
        System.out.println("Book 1: created with the non-parameterized constructor");
        book1.accept();
        System.out.println();
        System.out.println("Book 1 details:");
        book1.show();

        Book book2 = new Book("Let Us Java", "Yashavant Kanetkar", 425.00);
        System.out.println();
        System.out.println("Book 2: created with the parameterized constructor");
        System.out.println("Book 2 details:");
        book2.show();

        book2.setPrice(399.00);
        System.out.println();
        System.out.println("Book 2 after setPrice(399.00):");
        book2.show();

        System.out.println();
        System.out.println("Reading one property with a getter: author = " + book2.getAuthor());
    }
}
