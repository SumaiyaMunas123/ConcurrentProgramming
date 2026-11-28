import java.util.concurrent.Callable;

public class SalaryCalculation implements Callable<Double> {
    private Employee employee;

    public SalaryCalculation(Employee employee){
        this.employee=employee;
    }
    @Override
    public Double call() throws Exception {
        double totalSalary= totalSalaryCal();
        return totalSalary;
    }

    public double totalSalaryCal(){
        double totalSalary= employee.getWorkingDays()* employee.getBaseSalary();
        return totalSalary;
    }
}
