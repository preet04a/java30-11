public class Book {

    String title;
    String author;

    public Book(String t, String a) {
        title = t;
        author = a;
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    public static void main(String[] args) {
        Book b1 = new Book("Tom Sawyer", "Mark Twain");
        Book b2 = new Book("Bible", "Jesus");

        b1.displayInfo();
        b2.displayInfo();


    }
}
