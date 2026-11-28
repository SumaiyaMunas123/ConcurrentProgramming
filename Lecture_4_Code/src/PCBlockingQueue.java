import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class PCBlockingQueue {
    private BlockingQueue<String> orders;

    private int capacity;


    public PCBlockingQueue(int capacity) {
        this.capacity = capacity;
        orders = new ArrayBlockingQueue<>(capacity);
    }

    public void placeOrder(String food) {
        try {
            System.out.println(Thread.currentThread().getName() + " Placed Order " + food);
            orders.put(food);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void takeOrder() {
        try {
           String order= orders.take();
            System.out.println(Thread.currentThread().getName() + " Took the order  " + order);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
