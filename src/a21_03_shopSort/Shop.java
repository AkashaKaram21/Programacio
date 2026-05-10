package a21_03_shopSort;

import java.util.ArrayList;
import java.util.Collections;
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

    public void listProducts() {
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public List<Product> sortByNameAndSize() {
        List<Product> sortedList = new ArrayList<>(products);
        Collections.sort(sortedList);
        return sortedList;
    }

    public List<Product> sortByPrice() {
        List<Product> sortedList = new ArrayList<>(products);
        Collections.sort(sortedList, new ProductPriceComparator());
        return sortedList;
    }

    public List<Product> sortByNameAndPrice() {
        List<Product> sortedList = new ArrayList<>(products);
        Collections.sort(sortedList, new ProductNameAndPriceComparator());
        return sortedList;
    }
}