package a21_03_shopSort;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Shop shop = new Shop("Sort Shop");

        shop.addProduct(new Product("TSHIRT", Size.XXS, 30.25f, true));
        shop.addProduct(new Product("CAP", Size.XS, 25.75f, true));
        shop.addProduct(new Product("TROUSERS", Size.S, 30.25f, true));
        shop.addProduct(new Product("SKIRT", Size.M, 28.25f, true));
        shop.addProduct(new Product("GLOVES", Size.L, 32.35f, true));
        shop.addProduct(new Product("TSHIRT", Size.XL, 23.79f, true));
        shop.addProduct(new Product("TSHIRT", Size.XXL, 35.25f, true));
        shop.addProduct(new Product("JACKET", Size.XL, 59.97f, true));
        shop.addProduct(new Product("TSHIRT", Size.XS, 29.95f, true));
        shop.addProduct(new Product("LONG-SHIRT", Size.XS, 20.56f, true));
        shop.addProduct(new Product("TANK-TSHIRT", Size.XL, 16.55f, true));
        shop.addProduct(new Product("TSHIRT", Size.M, 29.15f, true));
        shop.addProduct(new Product("TANK-TSHIRT", Size.XXL, 24.45f, true));
        shop.addProduct(new Product("TSHIRT", Size.XS, 32.50f, true));
        shop.addProduct(new Product("LONG-SHIRT", Size.XS, 32.70f, false));
        shop.addProduct(new Product("SHIRT", Size.XS, 34.50f, false));
        shop.addProduct(new Product("TSHIRT", Size.XS, 33.25f, false));
        shop.addProduct(new Product("SLEEVELESS-SHIRT", Size.XS, 32.50f, false));
        shop.addProduct(new Product("TSHIRT", Size.XS, 28.50f, false));
        shop.addProduct(new Product("TSHIRT", Size.S, 29.50f, false));

        int option;

        do {
            System.out.println("MENU");
            System.out.println("1. LIST ALL PRODUCTS");
            System.out.println("2. SORT BY NAME AND SIZE");
            System.out.println("3. SORT BY PRICE");
            System.out.println("4. SORT BY NAME AND PRICE");
            System.out.println("0. EXIT");
            System.out.println("OPTION?");
            
            option = Integer.parseInt(scanner.nextLine());

            if (option == 1) {
                shop.listProducts();
            } else if (option == 2) {
                List<Product> sorted = shop.sortByNameAndSize();
                for (Product p : sorted) System.out.println(p);
            } else if (option == 3) {
                List<Product> sorted = shop.sortByPrice();
                for (Product p : sorted) System.out.println(p);
            } else if (option == 4) {
                List<Product> sorted = shop.sortByNameAndPrice();
                for (Product p : sorted) System.out.println(p);
            }

        } while (option != 0);
    }
}