import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutor {
    public static void main(String[] args) {
        Order[] orders= new Order[15];
        for(int i=0; i<orders.length; i++) {
            orders[i] = new Order(i, "Order " + i);
        }

        ExecutorService executorService= Executors.newSingleThreadExecutor();
        for(Order order: orders){
            executorService.submit(new OrderProcess(order));
        }
        executorService.shutdown();
    }
}
