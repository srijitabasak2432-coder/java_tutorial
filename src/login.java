public class login {
    private int id;
    private String userName;
    private String password;
    private String rePassword;

    public login(int id, String userName, String userPassword, String rePassword) {
        this.id = id;
        this.userName = userName;
        this.password = userPassword;
        this.rePassword = rePassword;
    }

    public void print() {
        System.out.println("Id : " + id);
        System.out.println("Username : " + userName);
        System.out.println("Password : " + password);
        System.out.println("Re-Password : " + rePassword);
        System.out.println("Login Successfully Done........✅");
    }
}