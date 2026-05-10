package a21_01_shopManager;

import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Shop shop = new Shop("Fashion Shop");

        // Agregar 20 productos iniciales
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

        int option = -1;

        while (option != 0) {
            printMenu();
            System.out.print("OPTION? ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    shop.listProducts();
                    break;

                case 2:
                    System.out.println(shop.numProducts());
                    break;

                case 3:
                    System.out.print("Enter name:\n");
                    scanner.nextLine();
                    String name = scanner.nextLine();

                    System.out.print("Enter size (1.XXS, 2.XS, 3.S, 4.M, 5.L, 6.XL, 7.XXL):\n");
                    int sizeOption = scanner.nextInt();
                    Size size = getSizeFromOption(sizeOption);

                    System.out.print("Enter price:\n");
                    String priceStr = scanner.nextLine();
                    priceStr = scanner.nextLine();
                    float price = Float.parseFloat(priceStr);

                    System.out.print("Enter active (1.true, 2.false):\n");
                    int activeOption = scanner.nextInt();
                    boolean active = (activeOption == 1);

                    Product newProduct = new Product(name, size, price, active);
                    boolean added = shop.addProduct(newProduct);
                    System.out.println(added);
                    break;

                case 4:
                    System.out.print("Enter ID:\n");
                    int id = scanner.nextInt();

                    System.out.print("Enter name:\n");
                    scanner.nextLine();
                    String updatedName = scanner.nextLine();

                    System.out.print("Enter size (1.XXS, 2.XS, 3.S, 4.M, 5.L, 6.XL, 7.XXL):\n");
                    int updatedSizeOption = scanner.nextInt();
                    Size updatedSize = getSizeFromOption(updatedSizeOption);

                    System.out.print("Enter price:\n");
                    String updatedPriceStr = scanner.nextLine();
                    updatedPriceStr = scanner.nextLine();
                    float updatedPrice = Float.parseFloat(updatedPriceStr);

                    System.out.print("Enter active (1.true, 2.false):\n");
                    int updatedActiveOption = scanner.nextInt();
                    boolean updatedActive = (updatedActiveOption == 1);

                    Product updatedProduct = new Product(updatedName, updatedSize, updatedPrice, updatedActive);
                    boolean updated = shop.updateProduct(id, updatedProduct);
                    System.out.println(updated);
                    break;

                case 5:
                    System.out.print("Enter ID:\n");
                    int removeId = scanner.nextInt();
                    boolean removed = shop.removeProductById(removeId);
                    System.out.println(removed);
                    break;

                case 0:
                    System.out.println("EXIT");
                    break;

                default:
                    System.out.println("Invalid option");
            }
            System.out.println();
        }

        scanner.close();
    }

    public static void printMenu() {
        System.out.println("\nMENU");
        System.out.println("1. LIST PRODUCTS");
        System.out.println("2. NUMBER OF PRODUCTS");
        System.out.println("3. ADD PRODUCT");
        System.out.println("4. UPDATE PRODUCT BY ID");
        System.out.println("5. REMOVE PRODUCT BY ID");
        System.out.println("0. EXIT");
    }

    public static Size getSizeFromOption(int option) {
        switch (option) {
            case 1:
                return Size.XXS;
            case 2:
                return Size.XS;
            case 3:
                return Size.S;
            case 4:
                return Size.M;
            case 5:
                return Size.L;
            case 6:
                return Size.XL;
            case 7:
                return Size.XXL;
            default:
                return Size.M;
        }
    }
}