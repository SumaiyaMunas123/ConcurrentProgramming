package org.example;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<Integer,Integer> salaries= new ConcurrentHashMap<>();

        Thread t1= new Thread(()->{
            salaries.put(101,5000);
            System.out.println("Thread 1: Added (101, 5000)");
        });
        Thread t2= new Thread(()->{
            salaries.put(102,10000);
            System.out.println("Thread 2: Added (102, 10000)");
        });
        Thread t3= new Thread(()->{
            salaries.remove(101);
            System.out.println("Thread 3: Removed (101, 5000)");
        });

        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();

        for(int i: salaries.values()){
            System.out.println("Val: "+i);
        }
    }
}
