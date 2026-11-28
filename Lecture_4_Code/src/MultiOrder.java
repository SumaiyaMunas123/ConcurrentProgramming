import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MultiOrder {
    private List<String> orders;
    private int capacity;
    private final Lock lock = new ReentrantLock(true);
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public MultiOrder(int capacity) {
        this.capacity = capacity;
        orders = new ArrayList<>(capacity);
    }

    public void placeOrder(String food) {
        lock.lock();// acquire the lock
        try {
            while (orders.size() == capacity) {
                System.out.println(Thread.currentThread().getName() + " Waiting...");
                notFull.await();// producer will wait until list is not full
            }
            // oder can be placed
            orders.add(food);// placing the order
            System.out.println(Thread.currentThread().getName() + " Placed the order " + food);
            notEmpty.signalAll(); // notifies all waiting consumer thread
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();// release the lock
        }
    }

    public void takeOrder() {
        lock.lock();// acquire the lock
        try {
            while (orders.isEmpty()){
                System.out.println(Thread.currentThread().getName()+ " Waiting... ");
                notEmpty.await();// Consumer should wait until list is not empty
            }
            // list is not empty consumer can consume
            String food= orders.remove(0);
            System.out.println(Thread.currentThread().getName()+ " Took the order "+ food );
            notFull.signalAll();// notifies all producer threads that are waiting
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            lock.unlock();// release the lock
        }
    }
}
