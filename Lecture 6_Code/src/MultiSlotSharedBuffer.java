import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class MultiSlotSharedBuffer {
    private final Semaphore emptySlots= new Semaphore(5,true );
    private final Semaphore occupiedSlots= new Semaphore(0, true);
    private final Semaphore mutex = new Semaphore(1,true);
    private List<String> items= new ArrayList<>();

    public void addItem(String item){
        try{
            emptySlots.acquire();// producer acquires when empty slots are available
            mutex.acquire();
            items.add(item);
            System.out.println(Thread.currentThread().getName()+ " Added "+ item + " to Buffer");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            mutex.release();
            occupiedSlots.release();
        }
    }

    public void removeItem(){
        try{
            occupiedSlots.tryAcquire(2, TimeUnit.MILLISECONDS);
            mutex.acquire();

            String item= items.remove(0);
            System.out.println(Thread.currentThread().getName()+ " Removed item "+ item + " from Buffer");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            mutex.release();
            emptySlots.release();
        }
    }

}
