package Model;


public class Employee {
    private int empNumber;
    private String name;
    private int salary;
    private int deptNumber;
    public Employee(int empNumber, String name,
                    int salary, int deptNumber) {
        this.empNumber = empNumber;
        this.name = name;
        this.salary = salary;
        this.deptNumber = deptNumber;
    }
    public int getEmpNumber() { return empNumber; }
    public String getName() { return name; }
    public int getSalary() { return salary; }
    public int getDeptNumber() { return deptNumber; }
    @Override
    public String toString() {
        return "{" + empNumber + ", " + name + ", "
                + salary + ", " + deptNumber + "}";
    }
}

