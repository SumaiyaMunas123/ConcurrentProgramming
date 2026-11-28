package org.example;

import java.util.concurrent.Phaser;

public class GroupProject {
    public static void main(String[] args) {
        Phaser phaser= new Phaser(4);

        for(int i=1; i<=4; i++){
            int studentId=i;
            Thread student= new Thread(()->{
                // phase 1- collecting data
                try {
                System.out.println(Thread.currentThread().getName()+
                        " started collecting data");

                    Thread.sleep(500);// time to collect data
                    System.out.println(Thread.currentThread().getName()+
                            " completed collecting data");
                    phaser.arriveAndAwaitAdvance();// puts the thread to wait until other threads reaches the phase
                    // phase 2- preparing slides
                    System.out.println(Thread.currentThread().getName()+
                            " started preparing slides");

                    Thread.sleep(200);// time to collect data
                    System.out.println(Thread.currentThread().getName()+
                            " completed preparing slides");
                    phaser.arriveAndAwaitAdvance();// waits until all 4 student completes preparing slides
                    if(studentId==1){
                        phaser.arriveAndDeregister();
                        System.out.println(Thread.currentThread().getName()+ " is leaving");
                    }

                    // phase 3- preparing for the presentation
                    if(studentId!=1) {
                        System.out.println(Thread.currentThread().getName() +
                                " started preparing for presentation");
                        Thread.sleep(500);
                        System.out.println(Thread.currentThread().getName() +
                                " completed preparing for presentation");
                        phaser.arriveAndDeregister();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            },"Student "+studentId);
            student.start();
        }
    }
}
