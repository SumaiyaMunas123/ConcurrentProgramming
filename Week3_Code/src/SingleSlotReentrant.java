import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SingleSlotReentrant {
    private boolean orderAvaiable=false;
   private ReentrantLock lock = new ReentrantLock();
    // used to define on which condition thread is put to wait
    Condition condition= lock.newCondition();

    private String order;

    public void placeOrder(String food){
        lock.lock(); // acquire  lock
        try{
            while (orderAvaiable){
                System.out.println(Thread.currentThread().getName()+ " Waiting...");
                condition.await();// puts the thread to wait
            }

            //order is not available
            this.order=food;// placing the order
            orderAvaiable=true;
            System.out.println(Thread.currentThread().getName()+ " Placed order "+ food);
            condition.signalAll();// notifies all thread in waiting state
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }
    }
    public void takeOrder() {
        lock.lock();// acquire lock
        try{
            while (!orderAvaiable){
                System.out.println(Thread.currentThread().getName()+" Waiting... ");
                condition.await();
            }
            // order is available
            String currentOrder=order;// consumes order
            orderAvaiable=false;
            System.out.println(Thread.currentThread().getName()+ " Took the order " +currentOrder );
            condition.signalAll();// notifies the waiting threads

        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }
    }

}
