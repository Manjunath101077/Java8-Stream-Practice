package Model;

public class Department {
    private int deptNumber;
    private String name;
    public Department(int deptNumber,
                      String name) {
        this.deptNumber = deptNumber;
        this.name = name;
    }
    public int getDeptNumber() {
        return deptNumber;
    }
    public String getName() {
        return name;
    }
}
