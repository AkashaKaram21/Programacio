package scanner;

import java.util.Scanner;

public class ScannerTest2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter num");
        byte num = scanner.nextByte();

        System.out.println("num" + num);

        System.out.println("Enter a text:");
        scanner.nextLine(); //consum nextLine
        String text = scanner.nextLine();
        System.out.println("text " + text);

        scanner.close();
    }
}
