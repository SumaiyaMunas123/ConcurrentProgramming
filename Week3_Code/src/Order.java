public class Order {
    private boolean orderAvailable=false;
    private String order;

    public synchronized void placeOrder(String food){
        while (orderAvailable){
            try {
                System.out.println(Thread.currentThread().getName() + " Waiting....");
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        // order is not available
        this.order=food; // place the order
        orderAvailable=true;
        System.out.println(Thread.currentThread().getName()+ " placed the order "+ food);
        notifyAll();
    }

    public synchronized void takeOrder(){
        while (!orderAvailable){
            try {
                System.out.println(Thread.currentThread().getName()+ " Waiting...");
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        // order is available
        String currentOrder=order;// Consued the order
        orderAvailable=false;
        System.out.println(Thread.currentThread().getName()+ " Took the "+ currentOrder);
        notifyAll();

    }
}
