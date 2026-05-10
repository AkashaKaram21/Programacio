package employee;

public class Employee implements Comparable<Employee> {
    private String name;
    private String surname;
    private int tel;
    private byte age;

    public Employee (String name, String surname, int tel, byte age) {
        this.name = name;
        this.surname = surname;
        this.tel = tel;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", tel=" + tel +
                ", age=" + age +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTel() {
        return tel;
    }

    public void setTel(int tel) {
        this.tel = tel;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public byte getAge() {
        return age;
    }

    public void setAge(byte age) {
        this.age = age;
    }

    //El comparable només ordena una vegada
    @Override
    public int compareTo(Employee o) {
        int namesCompare = this.name.compareToIgnoreCase(o.name);
        int surnameCompare = this.surname.compareToIgnoreCase(o.surname);
        return namesCompare != 0 ? namesCompare : surnameCompare;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;//recomanació
       // if(o instanceof Employee employee) return true; és el mateix que el d'amunt
        if (o == null || getClass() != o.getClass()) return false;

        Employee employee = (Employee) o;
        return name.equalsIgnoreCase(employee.name) && surname.equalsIgnoreCase(employee.surname);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + surname.hashCode();
        return result;
    }
}
