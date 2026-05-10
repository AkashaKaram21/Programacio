package employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Employee emp1 = new Employee("Anna", "Sort", 93456567, (byte) 25);
        Employee emp2 = new Employee("Lidia", "Llach", 93456598, (byte) 20);
        Employee emp3 = new Employee("Lluis", "Puig", 97777567, (byte) 21);
        Employee emp4 = new Employee("Marta", "LLuna", 93456567, (byte) 25);
        Employee emp5 = new Employee("Pere", "Comas", 93456567, (byte) 25);


        List<Employee> list = new ArrayList<>();
        // Permet elementos duplicats

        System.out.println(list.add(emp1));
        System.out.println(list.add(emp2));
        System.out.println(list.add(emp3));
        System.out.println(list.add(emp4));
        System.out.println(list.add(emp5));


        //Instancia anònima
        //System.out.println(list.add(new Employee("Anna", "Sort", 93456567, (byte) 25);));


        //list.add(3, emp1);
        // añadir en la posicion 3 el emp1
        System.out.println(list);

        // Aqui tengo la posició 3 del ArrayList .get()
        Employee e = list.get(2);
        System.out.println(e);


        // Itirerar for
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        for (Employee empleado : list) {
            System.out.println(empleado);
        }

        System.out.println();
        list.stream().forEach(System.out::println);

        //Itereu
        //Creca la gent que te 25 anys
        //Imprimir-la
        List<Employee> newList = new ArrayList<>();

        for(Employee em : list){
            if(em.getAge() == 25){
                newList.add(em);
            }
        }

        list.stream().filter( p -> p.getAge() == 25).forEach(System.out::println);

        //Es parecido al contains pero buscar la posicio del String y retorna on es troba
        //Employee emp1 = new Employee("Anna","Sort",40128021,(byte)34);

        //Eliminar empleat
        //list.remove(list);

        //En un bucle no es pot eliminar i seguir sense un break

        System.out.println("------------------------------------");
        list.forEach(System.out::println);
        System.out.println();

        //Las clases no és poden ordenar
        //Collections.sort(list);
        list.sort(null);

        list.sort(new EmployeeNameAndAgeComparator());
        list.forEach(System.out::println);

        System.out.println();
        Collections.sort(list, new EmployeeSurnameNameAndTelComparater());

        //Posar en esta clase implements Comperator<Employee>

//        list.sort(
//                @Override
//        );

        //Equals busca on es troba l'objecte en la memoria
        //No importa que sigui diferent objecte en la memoria
        Employee emp6 = new Employee("Anna", "Sort", 93456567, (byte) 25);
        Employee emp7 = new Employee("Lidia","Llach",0,(byte)0);

        System.out.println(emp1.equals(emp6));
        System.out.println(list.add(emp6));

        //
        int index = list.indexOf(emp2);

        if(index != -1){
            list.remove(index);
        }

        System.out.println("7 2" + emp7.equals(emp2));

        Company company = new Company();

        System.out.println(company.addEmployee(emp1));
        System.out.println(company.addEmployee(emp6));
    }
}