import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPool {
    public static void main(String[] args) {
        ScheduledExecutorService scheduledExecutorService= Executors.newScheduledThreadPool(3);
        for(int i=0; i <100; i++){
            scheduledExecutorService.schedule(new WorkerThread(), 5, TimeUnit.SECONDS);
        }

        scheduledExecutorService.shutdown();
    }
}
