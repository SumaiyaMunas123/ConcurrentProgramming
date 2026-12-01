package org.example;

import java.util.concurrent.Exchanger;

public class OrderDelivery {
    public static void main(String[] args) {
        Exchanger<String> exchanger = new Exchanger<>();

        Thread worker1 = new Thread(() -> {
            try {
                String order1 = "Package B";
                System.out.println(Thread.currentThread().getName() +
                        " Has the Package: " + order1);

                String received = exchanger.exchange(order1);

                System.out.println(Thread.currentThread().getName() +
                        " Received: " + received);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }, "Worker 1");

        Thread worker2 = new Thread(() -> {
            try {
                String order2 = "Package A";
                System.out.println(Thread.currentThread().getName() +
                        " Has the Package: " + order2);

                String received = exchanger.exchange(order2);

                System.out.println(Thread.currentThread().getName() +
                        " Received: " + received);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }


        }, "Worker 2");
        worker1.start();
        worker2.start();
    }
}
