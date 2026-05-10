package employee;

import java.util.Comparator;

public class EmployeeNameAndAgeComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee o1, Employee o2) {
        int nameCompare = o1.getName().compareToIgnoreCase(o2.getName());
        int ageCompare = Byte.compare(o1.getAge(),o2.getAge());
        return nameCompare != 0 ? nameCompare : ageCompare;
    }
}
