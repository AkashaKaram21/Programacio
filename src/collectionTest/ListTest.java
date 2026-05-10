package collectionTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ListTest {
    public static void main(String[] args) {

        List<Integer> number = new ArrayList<>();
        //ArrayList<Integer> number2 = new ArrayList<>();

        List<String> names = new ArrayList<>();
        names.add("Joan");
        names.add("Peter");
        names.add("josetp");
        names.add("Juanjo");
        names.add("Julian");
        names.add("Joan");

        names.add(1,"Jessica");

        //Ordenar la llista
        names.sort(null);
        names.forEach(System.out::println);

        System.out.println();

        //Ordenar
        System.out.println();
        Collections.sort(number);




        System.out.println(names);
        System.out.println(names.size());
        System.out.println(names.get(1));
        System.out.println(names.get(names.size() -1));

        //For normal
        for (int i = 0; i < names.size(); i++) {
            System.out.println(i + ":" + names.get(i));
        }

        //For each
        for(String str : names){
            System.out.println(str);
        }

        //For strem
        names.stream().forEach(System.out::println);
        //passar una funció landar
        names.stream().forEach(p -> System.out.println(p));
        //Conté el Peter?
        System.out.println(names.contains("Peter"));

        //Modificar la llista
        names.set(1,"Pere");
        System.out.println(names);

        //Eliminar per posicio
        System.out.println(names.remove(0));

        //Eliminar per text
        //System.out.println(names.remove("Pere"));

        //Passar un array inmutable a mutable
        List<Integer> numbers = Arrays.asList(1, 2, 3, 8, 3, 7, 15, 22, 25, -4, 5, 12, 2, 8, 15, 0);
        List<Integer> numbers1 = new ArrayList<>();

        //List<Integer> numbers1 = new ArrayList<>(Arrays.asList(1, 2, 3, 8, 3, 7, 15, 22, 25, -4, 5, 12, 2, 8, 15, 0));

        //Ordenar la llista
        Collections.sort(names);
        System.out.println(names);

        Collections.sort(numbers1);
        System.out.println(numbers);

        //Ordre sense diferencia maj i min
        Collections.sort(names,String.CASE_INSENSITIVE_ORDER);

        //Ordenar DESC
        Collections.sort(names, Collections.reverseOrder());


    }
}
