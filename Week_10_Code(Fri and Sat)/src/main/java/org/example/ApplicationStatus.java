package org.example;

import java.util.concurrent.atomic.AtomicReference;

public class ApplicationStatus {
    public static void main(String[] args) throws InterruptedException {
        AtomicReference<String> status= new AtomicReference<>("OFFLINE");

        Thread t1= new Thread(()->{
            if(status.compareAndSet("OFFLINE", "ONLINE")) {
                System.out.println("Thread 1: Changed Status to ONLINE");
            }else{
                System.out.println("Thread 1:= Current Status: "+ status.get());
            }
        });

        Thread t2= new Thread(()->{
            if(status.compareAndSet("ONLINE", "BUSY")) {
                System.out.println("Thread 2: Changed Status to BUSY");
            }else{
                System.out.println("Thread 2:= Current Status: "+ status.get());
            }
        });

        Thread t3= new Thread(()->{
            if(status.compareAndSet("BUSY", "OFFLINE")) {
                System.out.println("Thread 3: Changed Status to OFFLINE");
            }else{
                System.out.println("Thread 3:= Current Status: "+ status.get());
            }
        });
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final Status: "+ status.get());

    }
}
