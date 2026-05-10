package a21_03_shopSort;

import java.util.Comparator;

public class ProductNameAndPriceComparator implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        int nameComp = p1.getName().compareToIgnoreCase(p2.getName());
        if (nameComp != 0) {
            return nameComp;
        }
        return Float.compare(p1.getPrice(), p2.getPrice());
    }
}