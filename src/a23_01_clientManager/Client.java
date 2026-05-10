package a23_01_clientManager;

public class Client {

    private String account;
    private String dni;
    private String name;
    private String surname;
    private String phone;
    private float balance;

    public Client(String account, String dni, String name, String surname, String phone, float balance) {
        this.account = account;
        this.dni = dni;
        this.name = name;
        this.surname = surname;
        this.phone = phone;
        this.balance = balance;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Client client = (Client) o;
        return Float.compare(balance, client.balance) == 0 && account.equals(client.account) && dni.equals(client.dni) && name.equals(client.name) && surname.equals(client.surname) && phone.equals(client.phone);
    }

    @Override
    public int hashCode() {
        int result = account.hashCode();
        result = 31 * result + dni.hashCode();
        result = 31 * result + name.hashCode();
        result = 31 * result + surname.hashCode();
        result = 31 * result + phone.hashCode();
        result = 31 * result + Float.hashCode(balance);
        return result;
    }
}
