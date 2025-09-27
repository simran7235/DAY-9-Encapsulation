interface Department {
    void assignDepartment(String deptName);

    String getDepartmentDetails();
}

abstract class Employee implements Department {
    private int employeeId;
    private String name;
    private double baseSalary;
    private String department;

    public Employee(int id, String name, double salary) {
        this.employeeId = id;
        this.name = name;
        this.baseSalary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void assignDepartment(String deptName) {
        department = deptName;
    }

    public String getDepartmentDetails() {
        return department;
    }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Department: " + department);
        System.out.println("Final Salary: " + calculateSalary());
        System.out.println("----------------------");
    }
}

class FullTimeEmployee extends Employee {
    private double bonus;

    public FullTimeEmployee(int id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

class PartTimeEmployee extends Employee {
    private int hours;
    private double rate;

    public PartTimeEmployee(int id, String name, double salary, int hours, double rate) {
        super(id, name, salary);
        this.hours = hours;
        this.rate = rate;
    }

    public double calculateSalary() {
        return getBaseSalary() + (hours * rate);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee(1, "Raghav", 30000, 5000);
        Employee e2 = new PartTimeEmployee(2, "Simran", 10000, 20, 500);

        e1.assignDepartment("IT");
        e2.assignDepartment("HR");
        Employee[] employees = { e1, e2 };

        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }
}
