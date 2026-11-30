class Employee {

    private int employeeId;
    private String employeeName;
    private double salary;

    Employee(int id, String name, double salary) {
        this.employeeId = id;
        this.employeeName = name;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public void setEmployeeId(int id) {
        employeeId = id;
    }

    public void setEmployeeName(String name) {
        employeeName = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println(employeeId);
        System.out.println(employeeName);
        System.out.println(salary);
    }
}

public class Employe {

    public static void main(String[] args) {

        Employee e = new Employee(101, "Rahul", 40000);

        e.displayDetails();
    }
}