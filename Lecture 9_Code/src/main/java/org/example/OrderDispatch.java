package org.example;

import java.util.concurrent.CountDownLatch;

public class OrderDispatch {
    public static void main(String[] args) {
        CountDownLatch latch= new CountDownLatch(3);

        Thread thread1= new Thread(()->{
            System.out.println(Thread.currentThread().getName()+
                    "started checking for availability");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName()+
                    " product is available");
            latch.countDown();
        },"Thread 1");

        Thread thread2= new Thread(()->{
            System.out.println(Thread.currentThread().getName()+
                    "started verifying the payment");
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName()+
                    " verified payment");
            latch.countDown();
        },"Thread 2");

        Thread thread3= new Thread(()->{
            System.out.println(Thread.currentThread().getName()+
                    " started verifying the location");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName()+
                    " verified location");
            latch.countDown();
        },"Thread 3");
        thread1.start();
        thread2.start();
        thread3.start();

        try {
            latch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(" Order can be dispatched");
    }
}
