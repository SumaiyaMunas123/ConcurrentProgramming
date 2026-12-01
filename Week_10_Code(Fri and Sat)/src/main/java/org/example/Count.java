package org.example;

import java.util.concurrent.atomic.AtomicInteger;

public class Count {

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger count= new AtomicInteger();


        Thread t1= new Thread(()->{
            // count- count++;
            for(int i=0;i<10; i++){
                count.incrementAndGet();
               // count.addAndGet(5);
                //if the current value is 5, i need to update the count to 10
                //count.compareAndSet(5,10);
                count.set(10);

                System.out.println(Thread.currentThread().getName()+" : "+ count.get());
            }
        },"Thread 1");

        Thread t2= new Thread(()->{
            // count- count++;
            for(int i=0;i<10; i++){
                count.incrementAndGet();
                System.out.println(Thread.currentThread().getName()+" : "+ count.get());
            }
        },"Thread 2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("Final Count: "+ count.get());
    }
}
