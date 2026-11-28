public class SingleSlotReentrantMain {
    public static void main(String[] args) {
        SingleSlotReentrant singleSlotReentrant = new SingleSlotReentrant();

        Thread producer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                singleSlotReentrant.placeOrder("Food " + i);
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                singleSlotReentrant.takeOrder();
            }
        }, "Consumer");
        producer.start();
        consumer.start();
    }
}
