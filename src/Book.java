public class Book extends Product{
    String author;
    String ISBN;

    public Book(int productID, String name, double price, String author, String ISBN) {
        super(productID, name, price);
        this.author = author;
        this.ISBN = ISBN;
    }

    void getAuthorInfo() {
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
    }
}
