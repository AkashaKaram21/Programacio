package scanner;

import employee.Employee;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Employee emp1 = new Employee("Anna",  "Sort",  93456567, (byte)25);
        Employee emp2 = new Employee("Lidia", "Llach", 93456598, (byte)20);
        Employee emp3 = new Employee("Lluis", "Puig",  97777567, (byte)21);
        Employee emp4 = new Employee("Marta", "LLuna", 93456567, (byte)25);
        Employee emp5 = new Employee("Pere",  "Comas", 93456567, (byte)25);

        List<Employee> listE = new ArrayList<>();

        System.out.println(listE.add(emp1));
        System.out.println(listE.add(emp2));
        System.out.println(listE.add(emp3));
        System.out.println(listE.add(emp3));
        System.out.println(listE.add(emp4));

        listE.add(3,emp1);
        Employee e = listE.get(2);

        System.out.println(listE);

    }
}
