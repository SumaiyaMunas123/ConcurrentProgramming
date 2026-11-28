import java.util.concurrent.Semaphore;

public class Order {
    private String food;
    private final Semaphore orderAvailable = new Semaphore(0);
    private final Semaphore orderNotAvailable = new Semaphore(1);

    public void placeOrder(String food) {
        try {
            orderNotAvailable.acquire();// producer can produce when order is not available
            this.food=food;
            System.out.println(Thread.currentThread().getName() + "- Placed the order " + food);
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            orderAvailable.release();// no.of permit =1
        }
    }

    public void takeOrder(){
        try{
            orderAvailable.acquire();// Consumer acquires the permit when order is available
            System.out.println(Thread.currentThread().getName()+ "- Preparing");
            Thread.sleep(2000);// preparing food
            System.out.println(Thread.currentThread().getName()+ "- Prepared order "+ food);
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            orderNotAvailable.release();// no.of permit=1
        }
    }
}
