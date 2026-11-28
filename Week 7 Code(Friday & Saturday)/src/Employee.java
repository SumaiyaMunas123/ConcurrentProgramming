public class Employee {
    private int id;
    private String name;
    private int workingDays;
    private double baseSalary;

    public Employee(int id, String name, int workingDays, double baseSalary) {
        this.id = id;
        this.name = name;
        this.workingDays = workingDays;
        this.baseSalary = baseSalary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getWorkingDays() {
        return workingDays;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}
