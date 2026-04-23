package scanner;

import java.util.Scanner;

public class ScannerText {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a text:");
        String text = scanner.nextLine();

        System.out.println("Text " + text);

        System.out.println("Enter a número:");
        int number = scanner.nextInt();

        System.out.println("Enter a real number:");
        double realNumber = scanner.nextDouble();

        System.out.println("Enter name and lastname:");
        String name = scanner.next();
        String surname = scanner.next();

        System.out.println("Name" + name);
        System.out.println("Lastname" + surname);
    }
}
