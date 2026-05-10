package a23_01_clientManager;

import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ClientManager manager = new ClientManager();

        manager.addClient(new Client("0000001", "11111111A", "Bugs", "Bunny", "1111111", 0));
        manager.addClient(new Client("0000002", "22222222B", "Marilyn", "Monroe", "2222222", 200.00f));
        manager.addClient(new Client("0000003", "33333333C", "Peter", "Pan", "3333333", 120.50f));
        manager.addClient(new Client("0000004", "44444444D", "Bart", "Simpson", "4444444", -150.25f));
        manager.addClient(new Client("0000005", "55555555E", "Mafalda", "Srta.", "5555555", 550.25f));
        manager.addClient(new Client("0000006", "66666666F", "Lisa", "Simpson", "6666666", 57.75f));
        manager.addClient(new Client("0000007", "77777777G", "Charlie", "Brown", "7777777", 0));
        manager.addClient(new Client("0000008", "88888888H", "SpongeBob", "SquarePants", "8888888", 125.50f));
        manager.addClient(new Client("0000009", "99999999I", "Patrick", "Star", "9999999", 0));
        manager.addClient(new Client("0000010", "10101010J", "Homer", "Simpson", "1212121", -1250.50f));
        manager.addClient(new Client("0000010", "11111111K", "Maggie", "Simpson", "1212121", 350.25f));
        manager.addClient(new Client("0000006", "66666666F", "Lisa", "Simpson", "6666666", 57.75f));
        manager.addClient(new Client("0000007", "77777777G", "Charlie", "Brown", "7777777", 0));

        int option;
        do {
            System.out.println("MENU");
            System.out.println("1. LIST CLIENTS");
            System.out.println("2. GET CLIENT BY ACCOUNT AND DNI");
            System.out.println("3. ADD NEW CLIENT");
            System.out.println("4. UPDATE CLIENT BY ACCOUNT AND DNI");
            System.out.println("5. REMOVE CLIENT BY ACCOUNT AND DNI");
            System.out.println("0. EXIT");
            System.out.print("OPTION? ");
            option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    for (Client client : manager.getClients()) {
                        System.out.println(client);
                    }
                    break;
                case 2:
                    System.out.print("Enter account:\n");
                    String account = scanner.nextLine();
                    System.out.print("Enter dni:\n");
                    String dni = scanner.nextLine();
                    System.out.println(manager.getClientByAccountAndDni(account, dni));
                    break;
                case 3:
                    System.out.print("Enter account:\n");
                    String acc = scanner.nextLine();
                    System.out.print("Enter dni:\n");
                    String d = scanner.nextLine();
                    System.out.print("Enter name:\n");
                    String name = scanner.nextLine();
                    System.out.print("Enter surname:\n");
                    String surname = scanner.nextLine();
                    System.out.print("Enter phone:\n");
                    String phone = scanner.nextLine();
                    System.out.print("Enter balance:\n");
                    float balance = Float.parseFloat(scanner.nextLine());
                    System.out.println(manager.addClient(new Client(acc, d, name, surname, phone, balance)));
                    break;
                case 4:
                    System.out.print("Enter account:\n");
                    String acc2 = scanner.nextLine();
                    System.out.print("Enter dni:\n");
                    String d2 = scanner.nextLine();
                    System.out.print("Enter name:\n");
                    String name2 = scanner.nextLine();
                    System.out.print("Enter surname:\n");
                    String surname2 = scanner.nextLine();
                    System.out.print("Enter phone:\n");
                    String phone2 = scanner.nextLine();
                    System.out.print("Enter balance:\n");
                    float balance2 = Float.parseFloat(scanner.nextLine());
                    System.out.println(manager.updateClient(acc2, d2, new Client(acc2, d2, name2, surname2, phone2, balance2)));
                    break;
                case 5:
                    System.out.print("Enter account:\n");
                    String acc3 = scanner.nextLine();
                    System.out.print("Enter dni:\n");
                    String d3 = scanner.nextLine();
                    System.out.println(manager.removeClient(acc3, d3));
                    break;
                case 0:
                    break;
            }
        } while (option != 0);
    }
}