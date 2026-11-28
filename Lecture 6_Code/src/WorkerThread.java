import java.util.concurrent.Executor;

public class WorkerThread implements Runnable{
    @Override
    public void run() {
        for(int i=0; i<10; i++) {
            System.out.println(Thread.currentThread().getName() + " Executing ..."+i);
        }

    }
}
