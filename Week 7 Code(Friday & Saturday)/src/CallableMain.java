import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableMain {
    public static void main(String[] args) {
        ExecutorService service= Executors.newSingleThreadExecutor();
        Future future= service.submit(new SumCalculation());
        //Future objects are used when task returns a value
        // Sum value returned by the SumCalculation is stored inside Future Object

        try {
            System.out.println("Sum "+ future.get());// get method used to get the return value
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        service.shutdown();
    }

}
