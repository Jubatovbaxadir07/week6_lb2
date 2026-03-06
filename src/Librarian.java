import java.util.ArrayList;

public class Librarian extends Person{
    ArrayList<String> catalog;

    public Librarian(String name, long id, int age, ArrayList<String> catalog) {
        super(name, id, age);
        this.catalog = catalog;
    }
    public void addBook(String title) {
        catalog.add(title);
    }
    public void removeBook(String title){
        for (int i=0; i<catalog.size(); i++) {
            if (catalog.get(i).equals(title)) {
                catalog.remove(i);
                break;
            }
        }
    }
    public void issueBook(Member member, String title) {
        member.borrowBook(title);
        System.out.println("Librarian issued " + title + " to " + member.name);
        for (int i=0; i<catalog.size(); i++) {
            if (catalog.get(i).equals(title)) {
                catalog.remove(i);
                break;
            }
        }
    }


}
