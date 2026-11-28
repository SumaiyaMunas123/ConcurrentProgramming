import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class TravelMain {
    public static void main(String[] args) {
        TravelDetails travelDetails1= new TravelDetails(1,"India",5,40500);
        TravelDetails travelDetails2= new TravelDetails(2,"China",10,20500);
        TravelDetails travelDetails3= new TravelDetails(3,"Japan",15,30500);
        TravelDetails travelDetails4= new TravelDetails(4,"Russia",25,45500);
        TravelDetails travelDetails5= new TravelDetails(5,"Australia",8,50500);
        List<Callable<Double>> tasks= new ArrayList<>();
        // invokeAll accepts list of callable tasks
        tasks.add(new TravelCost(travelDetails1));
        tasks.add(new TravelCost(travelDetails2));
        tasks.add(new TravelCost(travelDetails3));
        tasks.add(new TravelCost(travelDetails4));
        tasks.add(new TravelCost(travelDetails5));

        ExecutorService service=Executors.newFixedThreadPool(2);
        try {
            List<Future<Double>> futureList = service.invokeAll(tasks);
            // Submits all 5 tasks at once waits until all task
            // completes its execution and returns results of all tasks

            for (int i=0; i<futureList.size(); i++){
                Future future= futureList.get(i);
                System.out.println("Travel ID: "+i+ " Total Cost: "+future.get());
            }
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }catch (ExecutionException e){
            throw new RuntimeException(e);
        }
        service.shutdown();
    }
}
