import java.util.ArrayList;

class AddToCart {
    int quantity = 0;
    double totalPrice = 0;
    ArrayList<Jewellery> list = new ArrayList<>();



    void print() {
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + totalPrice);
    }

    void placeOrder() {
        if (list.size() == 0) {
            System.out.println("Cart is empty!");
        } else {
            System.out.println("Order placed!");
            System.out.println("Items: " + quantity);
            System.out.println("Amount: " + totalPrice);
        }

        // reset cart
        quantity = 0;
        totalPrice = 0;
        list.clear();
    }
}