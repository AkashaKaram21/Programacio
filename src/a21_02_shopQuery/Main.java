package a21_02_shopQuery;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Shop shop = new Shop("Tienda");

        // Carga de datos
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
            System.out.println("1. LIST PRODUCTS BY NAME AND SIZE");
            System.out.println("2. GET TOTAL OF ACTIVE PRODUCTS");
            System.out.println("3. GET TOTAL BY SIZE");
            System.out.println("4. GET AVERAGE OF ACTIVE PRODUCTS");
            System.out.println("0. EXIT");
            System.out.println("OPTION?");

            option = Integer.parseInt(scanner.nextLine());

            if (option == 1) {
                System.out.println("Enter name:");
                String name = scanner.nextLine();
                System.out.println("Enter size (1.XXS, 2.XS, 3.S 4.M, 5.L, 6.XL, 7.XXL):");
                int sizeIdx = Integer.parseInt(scanner.nextLine());

                List<Product> list = shop.listProductsNameAndSize(name, Size.values()[sizeIdx - 1]);
                for (Product p : list) {
                    System.out.println(p);
                }

            } else if (option == 2) {
                System.out.println(shop.totalActive());

            } else if (option == 3) {
                System.out.println("Enter size (1.XXS, 2.XS, 3.S 4.M, 5.L, 6.XL, 7.XXL):");
                int sizeIdx = Integer.parseInt(scanner.nextLine());
                System.out.println(shop.totalBySize(Size.values()[sizeIdx - 1]));

            } else if (option == 4) {
                // Usamos printf para mostrar solo 2 decimales como en el ejemplo (29.93)
                System.out.printf("%.2f\n", shop.averageActive());
            }

        } while (option != 0);
    }
}