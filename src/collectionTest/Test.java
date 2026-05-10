package collectionTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Moises");
        names.add("Marina");
        names.add("Juan");
        names.add("Pere");

        //Ordenar la llista
        //Amb for each
        System.out.println();
        Collections.sort(names);
        names.forEach(System.out::println);

        System.out.println();
        //o amb el collections
        Collections.sort(names);

        List<String> copyList = new ArrayList<>(names);
        System.out.println();

        copyList.sort(Collections.reverseOrder());
        copyList.forEach(System.out::println);


    }
}
