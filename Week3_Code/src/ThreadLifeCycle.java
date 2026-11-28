public class ThreadLifeCycle {
    private static Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread t1= new Thread(()->{
            System.out.println(Thread.currentThread().getName()+" STATE: "+Thread.currentThread().getState());

            synchronized (lock){
                // T1 to wait for  seconds
                try {
                    Thread.sleep(2000);

                    lock.wait();// T1 will put into wait state and releases the lock
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "T1");

        Thread t2 = new Thread(()->{
            System.out.println("T2 trying to acquire the lock");
            synchronized (lock){
                lock.notifyAll();
                System.out.println("T2 sending notification");
            }

        }, "T2");

        // NEW
        System.out.println("T1 STATE: "+t1.getState());
        t1.start();
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("T1 STATE: " +t1.getState());

        t2.start();

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("T2 STATE: " +t2.getState());
        Thread.sleep(2100);

        System.out.println("T1 STATE: "+ t1.getState());
        System.out.println("T2 STATE: "+ t2.getState());

    }
}
