package org.example;

import java.util.concurrent.CountDownLatch;

public class ManagerApproval {
    public static void main(String[] args) {
        CountDownLatch latch= new CountDownLatch(3);

        for(int i=1; i<=3; i++){
            int employeeid=i;
            Thread employee= new Thread(()->{
                System.out.println(Thread.currentThread().getName()+
                        " started working on Task ");
                try {
                    Thread.sleep(1000);// Working time
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+
                        " has completed the Task ");
                latch.countDown();// once task is completed countDown() method should be called

            },"Employee "+ employeeid);
            employee.start();
        }
        Thread manager= new Thread(()->{
            try {
                latch.await();// waits until count becomes 0
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName()+ " Approved the project");
        },"Manager");

        manager.start();

    }
}
