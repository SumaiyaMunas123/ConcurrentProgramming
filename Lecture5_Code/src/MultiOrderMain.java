public class MultiOrderMain {
    public static void main(String[] args) {
        MultiOrder multiOrder= new MultiOrder();

        Thread producer= new Thread(()-> {
            for(int i=1; i<=5; i++){
               multiOrder.placeOrder("Food "+i);
            }
        }, "Producer");

        Thread consumer= new Thread(()-> {
            for(int i=1; i<=5; i++){
                multiOrder.takeOrder();
            }
        }, "Consumer");
        producer.start();
        consumer.start();

    }
}
