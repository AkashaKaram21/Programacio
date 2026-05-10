package mapes;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Mapes {

    public static void main(String[] args) {

        //TreeMap te permite ordenar segun lo que hay dentro
        //El Hash del Map te guarda en orden de inserció
        Map<String,Integer> map1 = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        //Només tenim put no existes el add
        System.out.println(map1.put("Java",10));
        System.out.println(map1.put("Python",5));
        System.out.println(map1.put("Java",100));
        System.out.println(map1.put("C++",7));

        System.out.println(map1);

        System.out.println();
        System.out.println(map1.putIfAbsent("Java",1000));
        System.out.println(map1);

        //get
        System.out.println("Get Java " + map1.get("Java"));
        System.out.println("Get Prolan" + map1.get("Prolan"));

        System.out.println();


        //containsKey
        //la clau no pot ser duplicada es un set -> Hash Set
        System.out.println("Key Java?" + map1.containsKey("Java"));
        System.out.println("Key Prolan?" + map1.containsKey("Prolan"));

        System.out.println();


        //containValue
        System.out.println("Value 100?" + map1.containsValue(100));
        System.out.println("Value 1000?" + map1.containsValue(1000));

        System.out.println();

        //iterar
        for (String key : map1.keySet()){
            System.out.println(key + "->" + map1.get(key));
        }

        System.out.println();

        map1.forEach((key,value) -> System.out.println(key + "->" + value));


        Map<String,String> map2 = new HashMap<>();
        Map<Integer,Integer> map3 = new HashMap<>();
        Map<Integer,Integer> map4 = new HashMap<>();
        Map<Integer,Integer> map5 = new HashMap<>();

        //o(1) => Triga el mateix sense importa quants hi ha dins
        //o(n) => Triga molt prq tens que recorre tot fins trobar el que buscas ej. si ha 1 triga 1 i si ha 10 triga 10

    }
}
