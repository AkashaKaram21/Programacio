package clientHashCodeEquals;

public class Client {
    private String name;
    private String account;
    private byte age;
    private double balance;

    public Client(String name, String account, byte age, double balance) {
        this.name = name;
        this.account = account;
        this.age = age;
        this.balance = balance;
    }
    //getters and setters

    @Override
    public String toString() {
        return  name + " " + account + " " + age + " " + balance;
    }
}
