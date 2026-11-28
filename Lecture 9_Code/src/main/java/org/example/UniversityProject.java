package org.example;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class UniversityProject {
    public static void main(String[] args) {
        CyclicBarrier barrier= new CyclicBarrier(3);

        Thread student1= new Thread(()->{
            System.out.println(Thread.currentThread().getName()+
                    " started collecting data");
            try {
                Thread.sleep(1000);// time taken to collect data

            System.out.println(Thread.currentThread().getName()+
                    " finished collecting data");
            barrier.await();
            // executed once all the threads reaches the barrier
                System.out.println(Thread.currentThread().getName()+
                        " started preparing for presentation");

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }catch (BrokenBarrierException e){
                throw new RuntimeException(e);
            }
        }, "Student 1");

        Thread student2= new Thread(()->{
            System.out.println(Thread.currentThread().getName()+
                    " started refining the content");
            try {
                Thread.sleep(500);// time taken to collect data

                System.out.println(Thread.currentThread().getName()+
                        " finished refining the content");
                barrier.await();
                // executed once all the threads reaches the barrier
                System.out.println(Thread.currentThread().getName()+
                        " started preparing for presentation");

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }catch (BrokenBarrierException e){
                throw new RuntimeException(e);
            }
        }, "Student 2");

        Thread student3= new Thread(()->{
            System.out.println(Thread.currentThread().getName()+
                    " started preparing the slides");
            try {
                Thread.sleep(1000);// time taken to collect data

                System.out.println(Thread.currentThread().getName()+
                        " finished preparing slides");
                barrier.await();
                // executed once all the threads reaches the barrier
                System.out.println(Thread.currentThread().getName()+
                        " started preparing for presentation");

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }catch (BrokenBarrierException e){
                throw new RuntimeException(e);
            }
        }, "Student 3");
        student1.start();
        student2.start();
        student3.start();
    }
}
