import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class CustomThreadPool {
    public static void main(String[] args) {
        Order[] orders= new Order[15];
        for(int i=0; i<orders.length; i++) {
            orders[i] = new Order(i, "Order " + i);
        }
        //CUSTOM THREAD POOL
        ThreadPoolExecutor threadPoolExecutor=
                new ThreadPoolExecutor(2,4,
                        6, TimeUnit.SECONDS, new ArrayBlockingQueue<>(5), new CustomThreadFactory(), new ThreadPoolExecutor.DiscardOldestPolicy());

        // Abort Policy- Throws RejectionExecutionException
        // CallerRunPolicy- Rejected Tasks will be executed by the thread that calls submit task
        // DiscardPolicy - Discards the rejected task- No error message willbe throw
        // DiscardOldPolicy- Rejects oldest task- No error message
        // Add ThreadFactory to constructor only if customizing

        for(Order order: orders){
            threadPoolExecutor.submit(new OrderProcess(order));
        }
        threadPoolExecutor.shutdown();

    }

}
