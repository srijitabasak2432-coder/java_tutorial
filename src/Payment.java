enum PaymentType {
    NetBanking,
    Wallet,
    CreditCard,
    DebitCard,
    UPI,
    Cash
}

class Payment {
    int id;
    double amount;
    PaymentType type;
    Order orderDetails;

    public Payment(double amount, Order orderDetails, PaymentType type) {
        this.amount = amount;
        this.orderDetails = orderDetails;
        this.type = type;
    }

    public void print() {
        System.out.println("\n--- Payment Details ---");
        System.out.println("Payment ID: " + id);
        System.out.println("Payment Method: " + type);
        System.out.println("Amount Paid: " + amount);
        System.out.println("Payment Successful ✅");
    }
}