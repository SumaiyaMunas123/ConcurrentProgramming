public class OrderMainSingleSlot {
    public static void main(String[] args) {
        Order order= new Order();
        Thread producer= new Thread(()-> {
            for(int i=1; i<=5; i++){
                order.placeOrder("Food "+i);
            }
        }, "Producer");

        Thread consumer= new Thread(()-> {
            for(int i=1; i<=5; i++){
                order.takeOrder();
            }
        }, "Consumer");

        producer.start();
        consumer.start();
    }
}
