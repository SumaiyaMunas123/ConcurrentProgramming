public class BlockingQueueMain {
    public static void main(String[] args) {
        PCBlockingQueue pcBlockingQueue = new PCBlockingQueue(5);
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                pcBlockingQueue.placeOrder("Food " + i);
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                pcBlockingQueue.takeOrder();
            }
        }, "Consumer");
        producer.start();
        consumer.start();
    }
}
