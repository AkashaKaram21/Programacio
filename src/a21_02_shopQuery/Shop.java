package a21_02_shopQuery;

import java.util.ArrayList;
import java.util.List;

public class Shop {
    private String name;
    private List<Product> products;

    public Shop(String name) {
        this.name = name;
        this.products = new ArrayList<>();
    }

    public boolean addProduct(Product product) {
        return products.add(product);
    }

    public List<Product> listProductsNameAndSize(String text, Size size) {
        List<Product> newList = new ArrayList<>();
        for (Product p : products) {
            if (p.isActive() && p.getSize() == size && p.getName().toLowerCase().contains(text.toLowerCase())) {
                newList.add(p);
            }
        }
        return newList;
    }

    public float totalActive() {
        float total = 0;
        for (Product p : products) {
            if (p.isActive()) {
                total += p.getPrice();
            }
        }
        return total;
    }

    public float totalBySize(Size size) {
        float total = 0;
        for (Product p : products) {
            if (p.getSize() == size) {
                total += p.getPrice();
            }
        }
        return total;
    }

    public float averageActive() {
        float total = 0;
        int count = 0;
        for (Product p : products) {
            if (p.isActive()) {
                total += p.getPrice();
                count++;
            }
        }
        if (count == 0) return 0;
        return total / count;
    }
}