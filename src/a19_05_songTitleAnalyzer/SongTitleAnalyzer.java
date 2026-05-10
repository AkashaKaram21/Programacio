package a19_05_songTitleAnalyzer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class SongTitleAnalyzer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SongTitleAnalyzer analyzer = new SongTitleAnalyzer();

        List<String> songs = new ArrayList<>(Arrays.asList(
                "Midnight Signals", "Echoes of You", "Fire in My Veins", "Dancing Through Silence",
                "Broken Neon Lights", "Forever Starts Tonight", "Whispers in the Dark", "Golden Hour Dreams",
                "Runaway Hearts", "Last Summer Again", "Shadows on Repeat", "Neon Skies Forever",
                "Heartbeat in Stereo", "Falling Without Gravity", "After the Last Goodbye", "City Lights on Fire",
                "Lost Between the Lines", "Dreaming in Slow Motion", "When the Night Breaks", "Echoes of a New Day"
        ));

        int option;
        do {
            System.out.println("1. Show title lengths");
            System.out.println("2. Find positions containing text");
            System.out.println("3. Filter titles containing text");
            System.out.println("4. Show titles sorted alphabetically");
            System.out.println("0. Exit");
            System.out.println("Choose option:");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.println(analyzer.getLengths(songs));
                    break;
                case 2:
                    System.out.print("Enter text: ");
                    String textPos = scanner.nextLine();
                    System.out.println(analyzer.findPositionsContaining(songs, textPos));
                    break;
                case 3:
                    System.out.print("Enter text: ");
                    String textFilter = scanner.nextLine();
                    System.out.println(analyzer.filterContaining(songs, textFilter));
                    break;
                case 4:
                    System.out.println(analyzer.sortAlphabetically(songs));
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (option != 0);

        scanner.close();
    }

    public List<Integer> getLengths(List<String> list) {
        List<Integer> lengths = new ArrayList<>();
        for (String song : list) {
            lengths.add(song.length());
        }
        return lengths;
    }

    public List<Integer> findPositionsContaining(List<String> list, String text) {
        List<Integer> positions = new ArrayList<>();
        String search = text.toLowerCase();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).toLowerCase().contains(search)) {
                positions.add(i);
            }
        }
        return positions;
    }

    public List<String> filterContaining(List<String> list, String text) {
        List<String> filtered = new ArrayList<>();
        String search = text.toLowerCase();
        for (String song : list) {
            if (song.toLowerCase().contains(search)) {
                filtered.add(song);
            }
        }
        return filtered;
    }

    public List<String> sortAlphabetically(List<String> list) {
        List<String> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList, String.CASE_INSENSITIVE_ORDER);
        return sortedList;
    }
}