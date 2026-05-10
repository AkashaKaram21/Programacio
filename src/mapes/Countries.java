package mapes;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Countries {
    public static void main(String[] args) {
        List<String> countries = Arrays.asList(
                "Spain", "France", "Italy", "Spain", "Portugal", "Spain", "France", "UK");
        //Instanciar mapa
        Map<String, Integer> nCounter = new HashMap<>();

        for (String country : countries) {
            //comprovar si el mapa conté la clau country
            //si la conté
            if (nCounter.containsKey(country)) {
                nCounter.put(country, nCounter.get(country) + 1);
            } else {
                nCounter.put(country, 1);
            }
        }
       // nCounter,pu

    }
}