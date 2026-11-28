import java.util.concurrent.Semaphore;

public class SharedBuffer {
    private final Semaphore itemAvailable= new Semaphore(0);
    private final Semaphore itemNotAvailable= new Semaphore(1);
    private String item;

    public void addItem(String item){
        try {
            itemNotAvailable.acquire();// producer acquire permit when item is not available
            this.item=item;
            System.out.println(Thread.currentThread().getName()+ " Added item "+ item+ " to Buffer");
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            itemAvailable.release();// available permit=1
        }
    }

    public void removeItem(){
        try {
            itemAvailable.acquire();// Consumer consumes when item is available
            String value=item;
            item=null;
            System.out.println(Thread.currentThread().getName()+ " Removed "+ value + " from Buffer");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            itemNotAvailable.release();
        }
    }
}
