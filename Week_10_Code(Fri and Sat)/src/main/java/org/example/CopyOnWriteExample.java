package org.example;

import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteExample {
    public static void main(String[] args) {
        CopyOnWriteArrayList<Integer> values= new CopyOnWriteArrayList<>();
        values.add(10);
        values.add(20);
        values.add(30);

        Thread thread1= new Thread(()->{
            values.add(40);
            System.out.println("Thread 1: Added 40");
        });

        Thread thread2= new Thread(()->{
            values.remove(0);
            System.out.println("Thread 2: Removed 10");
        });

        Thread thread3= new Thread(()->{
            for(int num: values){
                System.out.println("Num: "+num);
            }
        });
        thread1.start();
        thread2.start();
        thread3.start();
    }
}
