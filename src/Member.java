import java.util.ArrayList;

public class Member extends Person{
    ArrayList<String> borrowedBooks = new ArrayList<>();
    public Member(String name, long id, int age){
        super(name, id, age);
    }

    public void borrowBook(String title) {
        borrowedBooks.add(title);
    }
    public void returnBook(String title) {
        for (int i=0; i<borrowedBooks.size(); i++) {
            if (borrowedBooks.get(i).equals(title)) {
                borrowedBooks.remove(i);
                break;
            }
        }
    }

    public void viewBorrowedBooks() {
        System.out.println("Borrowed books: ");
        for (int i = 0; i<borrowedBooks.size(); i++){
            System.out.println(borrowedBooks.get(i));
        }
    }
}
