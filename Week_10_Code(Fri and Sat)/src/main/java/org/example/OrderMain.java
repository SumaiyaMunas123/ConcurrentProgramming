package org.example;

import java.util.concurrent.Exchanger;

public class OrderMain {
    public static void main(String[] args) {
        Exchanger<Order> exchanger= new Exchanger<>();

        Thread worker1= new Thread(()->{
            try {
                Order order2 = new Order(2, "Order 2", "Kandy", 1000);
                System.out.println(Thread.currentThread().getName() + " Has Order: " + order2);
                Order received = exchanger.exchange(order2);
                System.out.println(Thread.currentThread().getName() + " Has Received Order: " + received);

            }catch (InterruptedException e){
                throw new RuntimeException(e);
            }
        },"Worker 1");

        Thread worker2= new Thread(()->{
            try {
                Order order1 = new Order(1, "Order 1", "Colombo", 2000);
                System.out.println(Thread.currentThread().getName() + " Has Order: " + order1);
                Order received = exchanger.exchange(order1);
                System.out.println(Thread.currentThread().getName() + " Has Received Order: " + received);

            }catch (InterruptedException e){
                throw new RuntimeException(e);
            }
        },"Worker 2");

        worker1.start();
        worker2.start();
    }
}
