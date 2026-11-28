import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class EmployeeMain {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Employee employee1= new Employee(1, "Subhaka", 60, 56333);
        Employee employee2= new Employee(2, "Jananie", 20, 35646);
        Employee employee3= new Employee(3, "Methma", 40, 77466);
        Employee employee4= new Employee(4, "Harini", 41, 35364);
        Employee employee5= new Employee(5, "Salitha", 20, 75853);
        Employee employee6= new Employee(6, "Savin", 12, 23466);
        Employee employee7= new Employee(7, "Rajeiha", 18, 53562);
        Employee employee8= new Employee(8, "Niyomal", 35, 84342);
        Employee employee9= new Employee(9, "Thushini", 50, 63424);
        Employee employee10= new Employee(10, "Gigara", 60, 34324);
        List<Employee> employeeList= new ArrayList<>(List.of(
                employee1, employee2, employee3, employee4,employee5,
                employee6, employee7, employee8, employee9,employee10));

        List<Future<Double>> futureList= new ArrayList<>();

        ExecutorService executorService= Executors.newFixedThreadPool(3);
        for(Employee employee: employeeList){
            futureList.add(executorService.submit(new SalaryCalculation(employee)));
        }

        for(int i=0; i< futureList.size(); i++){
            Employee employee= employeeList.get(i);
            Future future= futureList.get(i);

            System.out.println("Employee Name "+ employee.getName() + "| Salary= "+ future.get());
        }
    }
}
