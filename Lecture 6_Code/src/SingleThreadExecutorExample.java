import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutorExample {
    public static void main(String[] args) {
        ExecutorService executorService= Executors.newSingleThreadExecutor();

            executorService.submit(new WorkerThread());


        executorService.shutdownNow();
    }
}
