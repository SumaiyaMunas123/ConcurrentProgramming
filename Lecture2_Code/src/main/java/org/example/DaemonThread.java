package org.example;

public class DaemonThread {
    public static void main(String[] args) {
        Thread customer= new Thread(()->{
            for(int i=1; i<=5; i++){
                System.out.println(Thread.currentThread().getName() + "is ordering " + i);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Customer");

        Thread waiter= new Thread(()->{
            for(int i=1; i<=5; i++){
                System.out.println(Thread.currentThread().getName() + "is transiting order " + i);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Waiter");

        Thread chef= new Thread(()->{
            for(int i=1; i<=5; i++){
                System.out.println(Thread.currentThread().getName() + "is Preparing ordering " + i);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Chef");

        Thread cleaner= new Thread(()->{
            for(int i=1; i<=5; i++){
                System.out.println(Thread.currentThread().getName() + "is Cleaning " + i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }, "Cleaner");

        cleaner.setDaemon(true);
        customer.start();
        waiter.start();
        chef.start();
        cleaner.start();


    }
}
