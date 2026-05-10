package employee;

import java.util.ArrayList;
import java.util.List;

public class Company {

    private List<Employee> employees;

    public Company() {
        employees = new ArrayList<>();
    }

    public boolean addEmployee(Employee employee) {
            if (!employees.contains(employee)) {
                return employees.add(employee);
            }
            return false;
    }
}
