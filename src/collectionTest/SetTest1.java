package collectionTest;

import java.util.*;

public class SetTest1 {
    public static void main (String[] args) {

        Set<String> names = new HashSet<>();
        HashSet<String> names2 = new HashSet<>();

        //.add retorna boolean
        // Set no se puede tener elementos duplicados y no esta ordenado
        //Si intentas poner un duplicado te pone false
        //Encambio en el Array list si accedes a un posición que no existe te peta

        //En Set y Array diferencia entre majúcula y minúscula
        names.add("Hulk");
        names.add("Superman");
        names.add("Batman");

        // No sirve utilizar un for normal porque no se sabe la posicion de cada elemento

        for (String str : names ) {
            System.out.println(str);
        }

        //Streams -- tuberia via.. flujo
        names.stream().forEach(System.out::println);

        System.out.println(names.remove("Hulk"));//true
        System.out.println(names.remove("Hulk"));//false

        //Función holanda
        System.out.println(names.removeIf(n -> n.equals("Hulk"))); //false

        //Peta prq la collection se a modificado el collection y hay menos elemntos por eso

//        for(String str: names){
//            if(str.startsWith("S")|| str.startsWith("s")){
//                names.remove(str);
//            }
//        }

        for(String str: names){
            if(str.startsWith("S")|| str.startsWith("s")){
                names.remove(str);
                break;
            }
        }

        System.out.println(names.contains("Spiderman"));


        Set<String> cities = new HashSet<>();
        cities.add("Barcelona");
        cities.add("Madrid");

        for(String str : cities){
            if(cities.contains("Madrid")){
               cities.remove(str);
               break;
            }
        }

        cities.add("Girona");

        Set<String> c = new LinkedHashSet<>();
        c.add("UK");
        c.add("USA");
        c.add("ES");
        c.add("IT");

        Set<String> c2 = new LinkedHashSet<>(c);
        System.out.println(c2);

        //TreeSet
        //String.CASE_INSENSITIVE_ORDER per ordenar sense importa si es maj o min
        //Collections.reverseOrder()
        //Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER)
        Set<String> c3 = new TreeSet<>();
        c3.add("UK");
        c3.add("USA");
        c3.add("ES");
        c3.add("IT");
        c3.add("in");

        System.out.println(c3);


    }

    public boolean removeName(Set<String> names, String name) {
        for (String str : names) {
            if (str.startsWith("S") || str.startsWith("s")) {
                return names.remove(str);
            }
        }
        return false;
    }
}