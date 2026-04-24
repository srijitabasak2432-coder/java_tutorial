import java.util.ArrayList;

class Jwellery {
    String name;
    double price;
    String material;
    int quantity;

    Jwellery(String name, double price, String material, int quantity) {
        this.name = name;
        this.price = price;
        this.material = material;
        this.quantity = quantity;
    }
}

public class Order {
    int id;
    String orderDate;
    ArrayList<Jwellery> jwelleryList;
    double totalAmount;

    public Order() {
        id = 1;
        orderDate = java.time.LocalDateTime.now().toString();
        jwelleryList = new ArrayList<>();
        totalAmount = 0;
    }

    public void addJwelleryItems(Jwellery j) {
        jwelleryList.add(j);
        totalAmount = totalAmount + j.price;
    }

    public void print() {
        System.out.println("🛒==============================");
        System.out.println("Order id : " + id);
        System.out.println("Order date : " + orderDate);

        for (int i = 0; i < jwelleryList.size(); i++) {
            Jwellery item = jwelleryList.get(i);
            System.out.println("Item : " + item.name);
            System.out.println("Price : " + item.price);
            System.out.println("Material : " + item.material);
            System.out.println("Quantity : " + item.quantity);
        }

        System.out.println("Total order value : " + totalAmount + " INR");
        System.out.println("==============================");
    }
}