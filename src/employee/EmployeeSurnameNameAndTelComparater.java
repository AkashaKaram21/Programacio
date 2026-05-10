package employee;

import java.util.Comparator;

public class EmployeeSurnameNameAndTelComparater implements Comparator<Employee> {
    @Override
    public int compare(Employee o1, Employee o2) {
        int nameCompare = o1.getName().compareToIgnoreCase(o2.getName());
        int surnameCompare = o1.getSurname().compareToIgnoreCase(o2.getSurname());
        int telCompare = Integer.compare(o1.getTel(),o2.getTel());
        return surnameCompare != 0 ?
                surnameCompare :
                nameCompare != 0?
                        nameCompare : telCompare;
    }
}
