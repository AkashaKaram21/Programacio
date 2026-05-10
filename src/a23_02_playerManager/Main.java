package a23_02_playerManager;

import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        PlayerManager manager = new PlayerManager();

        manager.addPlayer(new Player("Kylian", "Mbappé", (byte)23, 1.78f, 80, 0));
        manager.addPlayer(new Player("Sergi", "Busquets", (byte)10, 1.89f, 85, 10));
        manager.addPlayer(new Player("Mapi", "Leon", (byte)26, 1.70f, 60, 5));
        manager.addPlayer(new Player("Leo", "Messi", (byte)34, 1.70f, 70, 16));
        manager.addPlayer(new Player("Gerard", "Pique", (byte)35, 1.94f, 84, 30));
        manager.addPlayer(new Player("Alexia", "Putellas", (byte)28, 1.65f, 58, 0));

        manager.addPlayer(new Player("Alexia", "Putellas", (byte)28, 1.65f, 60, 22));
        manager.addPlayer(new Player("Gerard", "Pique", (byte)35, 1.94f, 85, 12));

        int option;
        do {
            System.out.println("MENU");
            System.out.println("1. LIST PLAYERS");
            System.out.println("2. GET PLAYER BY NAME, SURNAME AND AGE");
            System.out.println("3. ADD NEW PLAYER");
            System.out.println("4. UPDATE PLAYER BY NAME, SURNAME AND AGE");
            System.out.println("5. REMOVE PLAYER BY NAME, SURNAME AND AGE");
            System.out.println("0. EXIT");
            System.out.print("OPTION? ");
            option = Integer.parseInt(scanner.nextLine());

            if (option == 1) {
                for (Player player : manager.getPlayers()) {
                    System.out.println(player);
                }
            }
            else if (option == 2) {
                System.out.print("Enter name:\n");
                String name = scanner.nextLine();
                System.out.print("Enter surname:\n");
                String surname = scanner.nextLine();
                System.out.print("Enter age:\n");
                byte age = Byte.parseByte(scanner.nextLine());
                System.out.println(manager.getPlayerByNameSurnameAndAge(name, surname, age));
            }
            else if (option == 3) {
                System.out.print("Enter name:\n");
                String name = scanner.nextLine();
                System.out.print("Enter surname:\n");
                String surname = scanner.nextLine();
                System.out.print("Enter age:\n");
                byte age = Byte.parseByte(scanner.nextLine());
                System.out.print("Enter height:\n");
                float height = Float.parseFloat(scanner.nextLine());
                System.out.print("Enter weight:\n");
                float weight = Float.parseFloat(scanner.nextLine());
                System.out.print("Enter points:\n");
                int points = Integer.parseInt(scanner.nextLine());
                Player newPlayer = new Player(name, surname, age, height, weight, points);
                boolean result = manager.addPlayer(newPlayer);
                System.out.println(result);
            }
            else if (option == 4) {
                System.out.print("Enter name:\n");
                String name = scanner.nextLine();
                System.out.print("Enter surname:\n");
                String surname = scanner.nextLine();
                System.out.print("Enter age:\n");
                byte age = Byte.parseByte(scanner.nextLine());
                System.out.print("Enter height:\n");
                float height = Float.parseFloat(scanner.nextLine());
                System.out.print("Enter weight:\n");
                float weight = Float.parseFloat(scanner.nextLine());
                System.out.print("Enter points:\n");
                int points = Integer.parseInt(scanner.nextLine());
                Player updatedPlayer = new Player(name, surname, age, height, weight, points);
                boolean result = manager.updatePlayer(name, surname, age, updatedPlayer);
                System.out.println(result);
            }
            else if (option == 5) {
                System.out.print("Enter name:\n");
                String name = scanner.nextLine();
                System.out.print("Enter surname:\n");
                String surname = scanner.nextLine();
                System.out.print("Enter age:\n");
                byte age = Byte.parseByte(scanner.nextLine());
                boolean result = manager.removePlayer(name, surname, age);
                System.out.println(result);
            }

        } while (option != 0);
    }
}