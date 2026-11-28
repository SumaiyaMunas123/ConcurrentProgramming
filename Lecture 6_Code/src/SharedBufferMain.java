public class SharedBufferMain {
    public static void main(String[] args) {
        SharedBuffer sharedBuffer= new SharedBuffer();

        Thread producer = new Thread(()->{
            for(int i=0; i<5; i++){
                sharedBuffer.addItem("Item "+i);
            }

        },"Producer");

        Thread consumer = new Thread(()->{
            for(int i=0; i<5; i++){
                sharedBuffer.removeItem();
            }

        },"Consumer");
        producer.start();
        consumer.start();
    }
}
