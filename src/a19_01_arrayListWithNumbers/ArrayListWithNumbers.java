package a19_01_arrayListWithNumbers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ArrayListWithNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> number = Arrays.asList(1, 2, 3, 8, 3, 7, 15, 22, 25, -4, 5, 12, 2, 8, 15, 0);

        ArrayListWithNumbers list = new ArrayListWithNumbers();

        System.out.println("1. Total");
        System.out.println("2. Find positions");
        System.out.println("Choose option:");
        int opcio = scanner.nextInt();

        if (opcio == 1) {
            int resultado = list.total(number);
            System.out.println(resultado);
        }
        else if (opcio == 2) {
            System.out.println("Enter number to find:");
            int n = scanner.nextInt();
            List<Integer> posicions = list.findPositions(number, n);
            System.out.println(posicions);
        }
        else{
            System.out.println("Valor invàlid!");

        }
    }

    public int total(List<Integer> list) {
        int suma = 0;
        for (Integer valor : list) {
            suma += valor; 
        }
        return suma;
    }

    public List<Integer> findPositions(List<Integer> list, int number) {
        List<Integer> newList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == number) {
                newList.add(i); 
            }
        }
        return newList;
    }
}