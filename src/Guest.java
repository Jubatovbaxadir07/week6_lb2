import java.util.ArrayList;

public class Guest extends Person{
    ArrayList<String> catalog;

    public Guest(String name, long id, int age, ArrayList<String> catalog) {
        super(name, id, age);
        this.catalog = catalog;
    }
    void viewCatalog() {
        System.out.println("Library catalog:");
        for (int i = 0; i<catalog.size(); i++){
            System.out.println(catalog.get(i));
        }
    }
}
