public class Clothing extends Product{
    int size;
    String color;

    public Clothing(int productID, String name, double price, int size, String color) {
        super(productID, name, price);
        this.size = size;
        this.color = color;
    }

    void checkSizeAvailability(int size) {
        if (this.size == size) {
            System.out.println("Size is available");
        }
        else System.out.println("Size is not available");
    }
}
