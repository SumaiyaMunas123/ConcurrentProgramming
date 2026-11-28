package org.example;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class LapRacer {
    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3);

        for (int i = 1; i <= 3; i++) {
            int racerId = i;
            int finalI = i;
            int finalI1 = i;
            Thread racer = new Thread(() -> {
                try {
                    System.out.println(Thread.currentThread().getName() + " getting ready");

                    Thread.sleep(finalI * 200);// time to get ready
                    System.out.println(Thread.currentThread().getName() +
                            " ready to start");
                    barrier.await();// waits for all racers to reach start point

                    System.out.println(Thread.currentThread().getName() + " started race");

                    for (int lap = 1; lap <= 3; lap++) {
                        System.out.println(Thread.currentThread().getName() + " started the lap " + lap);
                        Thread.sleep(finalI1 * 500);// time taken in each lap
                        System.out.println(Thread.currentThread().getName() + " completed the lap " + lap);
                        barrier.await();// waits until all threads reaches the lap
                        System.out.println(Thread.currentThread().getName() + " moved to the next lap");

                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }
            }, "Racer " + racerId);
            racer.start();
        }
    }
}
