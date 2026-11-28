import java.util.concurrent.*;

public class VirtualThread3 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService service= Executors.newVirtualThreadPerTaskExecutor();
        // Identify how tgo provide name for thread using thread factory
        Future future= service.submit(()->{
            for(int i=0; i<5; i++){
                System.out.println(Thread.currentThread().getName()+ "- "+i);
            }
        });
        try {
            future.get();
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        service.shutdown();
       // service.awaitTermination(5, TimeUnit.SECONDS);
    }
}
