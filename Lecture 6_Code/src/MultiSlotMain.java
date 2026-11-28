public class MultiSlotMain {
    public static void main(String[] args) {
        MultiSlotSharedBuffer multiSlotSharedBuffer = new MultiSlotSharedBuffer();

        Thread producer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                multiSlotSharedBuffer.addItem("Item " + i);

            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                multiSlotSharedBuffer.removeItem();

            }
        }, "Consumer");
        producer.start();
        consumer.start();
    }
}
