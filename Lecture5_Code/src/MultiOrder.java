import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class MultiOrder {
    private final Semaphore emptySlots= new Semaphore(5);
    private final Semaphore occupiedSlots= new Semaphore(0);
    private final Semaphore mutex= new Semaphore(1);
    private List<String> orders= new ArrayList<>();

    public void placeOrder(String food){
        try{
            emptySlots.acquire();// producer acquires lock based on permit
            mutex.acquire();// ensure only one thread access the shared resource at a time

            orders.add(food);// producer produces order
            System.out.println(Thread.currentThread().getName()+ "- Placed order "+food);
            Thread.sleep(500);

        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            mutex.release();
            occupiedSlots.release();
        }
    }


    public void takeOrder(){
        try{
            occupiedSlots.acquire();
            mutex.acquire();

            String food= orders.remove(0);
            System.out.println(Thread.currentThread().getName()+ "- Took the order "+food);
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            mutex.release();
            emptySlots.release();
        }
    }
}
