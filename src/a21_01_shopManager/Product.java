package a21_01_shopManager;

public class Product {
    private static int nextId = 1;
    private int id;
    private String name;
    private Size size;
    private float price;
    private boolean active;

    public Product(String name, Size size, float price, boolean active) {
        this.id = nextId++;
        this.name = name;
        this.size = size;
        this.price = price;
        this.active = active;
    }

    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", size=" + size + 
               ", price=" + price + ", active=" + active + "]";
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Size getSize() {
        return size;
    }

    public float getPrice() {
        return price;
    }

    public boolean isActive() {
        return active;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}