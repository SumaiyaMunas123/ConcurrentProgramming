import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FixedThreadPool {
    public static void main(String[] args) {

//        Executor executor= Executors.newFixedThreadPool(3);
//        for(int i=0; i<3; i++){
//            executor.execute(new WorkerThread());
//        }
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        ExecutorService executor= Executors.newFixedThreadPool(3);// one thread pool with 3 threada
        for(int i=0; i< 100; i++){
            executor.submit(new WorkerThread());

        }

        executor.shutdown(); // will terminate the threadpool and process
    }
}