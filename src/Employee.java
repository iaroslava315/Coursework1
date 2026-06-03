import java.util.Objects;

public class Employee {
    private String firstName;
    private String secondName;
    private String lastName;
    private int department;
    private int salary;
    private int idEmployee;


    private static int id = 0;

    public Employee(String firstName, String secondName, String lastName, int department, int salary) {
        this.firstName = firstName;
        this.secondName = secondName;
        this.lastName = lastName;
        this.department = department;
        this.salary = salary;
        this.idEmployee = ++id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public int getIdEmployee() {
        return idEmployee;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary && Objects.equals(firstName, employee.firstName)
                && Objects.equals(secondName, employee.secondName)
                && Objects.equals(lastName, employee.lastName);
    }

    @Override
    public String toString() {
        return "ID сотрудника: " + this.idEmployee + ", Ф.И.О сотрудника: " + this.firstName + " "
                + this.secondName + " " + this.lastName + ", отдел работы: " + this.department +
                ", зарплата сотрудника: " + this.salary;
    }

    public void printShortInfo() {
        System.out.println("Ф.И.О сотрудника: " + this.firstName + " "
                + this.secondName + " " + this.lastName
                + ", зарплата сотрудника: " + this.salary);
    }
}
