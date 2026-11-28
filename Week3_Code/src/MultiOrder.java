import java.util.ArrayList;
import java.util.List;

public class MultiOrder {
    private List<String> orders;
    private int capacity;

    public MultiOrder(int capacity){
        this.capacity=capacity;
        orders=new ArrayList<>(capacity);
    }

    public synchronized void placeOrder(String food){
        while (orders.size()==capacity){
            try {
                System.out.println(Thread.currentThread().getName()+ " Waiting...");
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        // order can be placed
        orders.add(food);// order is placed
        System.out.println(Thread.currentThread().getName()+ " Placed order "+ food);
        notifyAll();

    }

    public synchronized void takeOrder(){
        while (orders.isEmpty()){
            try {
                System.out.println(Thread.currentThread().getName()+ " Waiting...");
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        // order is available
        String order=orders.remove(0);// consume the order
        System.out.println(Thread.currentThread().getName()+ " Took the order " +order);
        notifyAll();
    }
}
