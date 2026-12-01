package org.example;

import java.util.concurrent.Phaser;

public class GroupProject {
    public static void main(String[] args) {
        Phaser phaser= new Phaser(3);

        for(int i=1; i<=3; i++){
            int employeeId=i;
            Thread employee= new Thread(()->{
                System.out.println(Thread.currentThread().getName()+ " Started working on the Task");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+ " Completed working on the Task");
                phaser.arriveAndDeregister();
            },"Employee "+ employeeId);
            employee.start();
        }
        Thread manager= new Thread(()->{
            phaser.awaitAdvance(0);// manager thread waits until phase 0 is completed
            System.out.println("Manager Approved the Project");
        },"Manager");
        manager.start();
    }
}
