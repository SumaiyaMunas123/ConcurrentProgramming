public class VirtualThread4 {
    public static void main(String[] args) {
        Thread.Builder builder= Thread.ofVirtual().name("Virtual Thread 4");
        Thread virtualThread=builder.start(()->{
            for(int i=0; i< 5; i++){
                System.out.println(Thread.currentThread().getName()+"- "+i);
            }
        });
        try {
            virtualThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
