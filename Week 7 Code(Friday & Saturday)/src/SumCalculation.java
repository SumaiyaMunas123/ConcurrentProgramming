import java.util.concurrent.Callable;

public class SumCalculation implements Callable<Double> {
    @Override
    public Double call() throws Exception {
        // Callable used to get return values
        // call() similar to run() but call() has return type
        double sum=0;
        for(int i=0; i<10; i++){
            sum+=i;
        }
        return sum;
    }
}
