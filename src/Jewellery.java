public class Jewellery {
    private int id;
    private String name;
    private String material;
    private double price;
    private int quantity;

    public Jewellery(int id, String name, String material, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.material = material;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMaterial() {
        return material;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {

        return quantity;
    }

    // Print method
    public void print() {
        System.out.println("Name: " + name);
        System.out.println("Material: " + material);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
}