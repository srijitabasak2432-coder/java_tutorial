public class Userdetails {
    private int id;
    private String userName;
    private String password;
    private String email;
    private PaymentType paymentPreference;

    public Userdetails (
            int id,
             String userName,
             String password,
             String email,
             PaymentType preference
    )
    {
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.paymentPreference = preference;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public PaymentType getPaymentPreference() {
        return paymentPreference;
    }

    // Print method
    public void print() {
        System.out.println("---------------👤------------------");
        System.out.println("Id : " + id);
        System.out.println("Username : " + userName);
        System.out.println("Password : " + password);
        System.out.println("Email : " + email);
        System.out.println("Payment Preference : " + paymentPreference);
    }
}
}
