public class SingleSlotBQMain {
    public static void main(String[] args) {
        SingleSlotBlockingQueue singleSlotBlockingQueue = new SingleSlotBlockingQueue();


        Thread producer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                singleSlotBlockingQueue.placeOrder("Food "+ i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                singleSlotBlockingQueue.takeOrder();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }, "Consumer");
        producer.start();
        consumer.start();
    }
}
