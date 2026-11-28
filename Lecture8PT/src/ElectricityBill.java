import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ElectricityBill {
    public static void main(String[] args) {
        Electricity[] electricities= new Electricity[10];
        for(int i=0; i<electricities.length;i++){
            electricities[i]= new Electricity(i, i*25, i*1000);
        }
        List<Future<Double>> futureList= new ArrayList<>();
        ExecutorService executorService= Executors.newFixedThreadPool(2);
        for(Electricity electricity: electricities){
           futureList.add(executorService.submit(new BillCalculation(electricity)));
        }

        for (int i=0; i<futureList.size(); i++){
            Future<Double> future= futureList.get(i);
            try {
                System.out.println("House ID: " + i + " | Total Bill: " + future.get());
            }catch (InterruptedException e){
                throw new RuntimeException(e);
            }catch (ExecutionException e){
                throw new RuntimeException(e);
            }
        }
        executorService.shutdown();
    }
}
