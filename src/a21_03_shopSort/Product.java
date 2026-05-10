package a21_03_shopSort;

public class Product implements Comparable<Product> {
    private static int counterId = 1;
    private int id;
    private String name;
    private Size size;
    private float price;
    private boolean active;

    public Product(String name, Size size, float price, boolean active) {
        this.id = counterId++;
        this.name = name;
        this.size = size;
        this.price = price;
        this.active = active;
    }

    public String getName() { return name; }
    public Size getSize() { return size; }
    public float getPrice() { return price; }

    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", size=" + size + ", price=" + price + ", active=" + active + "]";
    }

    @Override
    public int compareTo(Product o) {
        int nameComp = this.name.compareToIgnoreCase(o.name);
        if (nameComp != 0) {
            return nameComp;
        }
        return Integer.compare(this.size.ordinal(), o.size.ordinal());
    }
}