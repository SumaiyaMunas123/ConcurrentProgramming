public class VirtualThread2 {
    public static void main(String[] args) {
        Thread thread = Thread.startVirtualThread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName()+ " - "+i);
            }
        });
        thread.setName("Virtual Thread 2");
        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
