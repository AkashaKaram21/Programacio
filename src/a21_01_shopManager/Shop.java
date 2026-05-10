package a21_01_shopManager;

import java.util.ArrayList;
import java.util.List;

public class Shop {
    private String name;
    private List<Product> products;

    public Shop(String name) {
        this.name = name;
        this.products = new ArrayList<>();
    }

    public void listProducts() {
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public int numProducts() {
        return products.size();
    }

    public boolean addProduct(Product product) {
        return products.add(product);
    }

    public boolean updateProduct(int id, Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                Product existingProduct = products.get(i);
                existingProduct.setName(product.getName());
                existingProduct.setSize(product.getSize());
                existingProduct.setPrice(product.getPrice());
                existingProduct.setActive(product.isActive());
                return true;
            }
        }
        return false;
    }

    public boolean removeProductById(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}