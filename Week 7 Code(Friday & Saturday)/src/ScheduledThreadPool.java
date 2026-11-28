import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPool {
    public static void main(String[] args) {
        Order[] orders= new Order[15];
        for(int i=0; i<orders.length; i++) {
            orders[i] = new Order(i, "Order " + i);
        }

        ScheduledExecutorService executorService= Executors.newScheduledThreadPool(2);
        for(Order order: orders){
           // executorService.schedule(new OrderProcess(order),5, TimeUnit.SECONDS);
            // executes the task after 5 seconds of running
            //executorService.scheduleWithFixedDelay(new OrderProcess(order),2,8,TimeUnit.SECONDS);
            // repeats the task with a delay after each task
            // task - seconds waits for 8 seconds - repeats the task - again waits 8 seconds

            executorService.scheduleAtFixedRate(new OrderProcess(order), 2, 8, TimeUnit.SECONDS);
            //  Task 4 seconds - waits 4 seconds- repeats -task 7 seconds- wait for 1 second
        }

    }
}
