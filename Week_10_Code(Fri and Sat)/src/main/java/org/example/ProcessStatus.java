package org.example;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class ProcessStatus {
    public static void main(String[] args) throws InterruptedException {
        AtomicBoolean running= new AtomicBoolean();

        Thread t1= new Thread(()->{
            if(running.compareAndSet(false, true)){
                System.out.println("Thread 1: Started the Process");
            }else{
                System.out.println("Thread 1: Process Already Running");
            }
        });
        Thread t2= new Thread(()->{
            if(running.compareAndSet(false, true)){
                System.out.println("Thread 2: Started the Process");
            }else{
                System.out.println("Thread 2: Process Already Running");
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();
        running.set(false);
        System.out.println("Final Status: "+ running.get());
    }
}
