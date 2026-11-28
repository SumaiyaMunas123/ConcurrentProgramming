package org.example;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class Race {
    public static void main(String[] args) {
        CyclicBarrier barrier= new CyclicBarrier(3, ()->{
            System.out.println("All the racers are ready to start the race");
            // this action is performed when all threads reaches the common barrier
        });
        // 3 racers

        for(int i=1; i<=3; i++){
            int racerId=i;
            Thread racer= new Thread(()->{
                System.out.println(Thread.currentThread().getName()+ " getting ready");
                try {
                    Thread.sleep(1000);
                    System.out.println(Thread.currentThread().getName()+
                            " is ready to start the race");
                    barrier.await();// make the thread to wait until other thread reaches common point
                    System.out.println(Thread.currentThread().getName()+
                            " have started the race");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }
            }, "Racer "+ racerId);
            racer.start();
        }
    }
}
