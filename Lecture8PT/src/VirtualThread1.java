public class VirtualThread1 {
    public static void main(String[] args) {
        Thread thread= Thread.ofVirtual().name("Virtual Thread").unstarted(()->{
            for(int i=0; i<10; i++){
                System.out.println(Thread.currentThread().getName()+ " - "+i);
            }
        });
        thread.start();
        try {
            thread.join();// main thread waits until virtual thread completes its execution
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
