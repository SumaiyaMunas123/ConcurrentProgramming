import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class SingleSlotBlockingQueue {
    private BlockingQueue<String> orders= new ArrayBlockingQueue<>(1);// single slot

    public void placeOrder(String food){
        try {
            System.out.println(Thread.currentThread().getName()+ " placed order "+food);
            orders.put(food);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void takeOrder(){
        try {
            String order= orders.take();
            System.out.println(Thread.currentThread().getName()+ " Took order "+order);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
