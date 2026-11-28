package org.example;

import java.util.concurrent.Exchanger;

public class PackageDelivery {
    public static void main(String[] args) {
        Exchanger<String> exchanger= new Exchanger();


        Thread delivery1= new Thread(()->{
            try {
                String package1 = "Package B";
                System.out.println(Thread.currentThread().getName() + " has: " + package1);
                String received = exchanger.exchange(package1);
                System.out.println(Thread.currentThread().getName() + " received " + received);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }, "Worker 1");

        Thread delivery2= new Thread(()->{
            try {
                String package2 = "Package A";
                System.out.println(Thread.currentThread().getName() + " has: " + package2);
                String received = exchanger.exchange(package2);
                System.out.println(Thread.currentThread().getName() + " received " + received);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        },"Worker 2");
        delivery1.start();
        delivery2.start();
    }
}
