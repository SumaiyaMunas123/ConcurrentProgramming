package org.example;

public class VolatileVariable {
    private static volatile boolean running=true;
    public static void main(String[] args) {
        Thread thread1= new Thread(()->{
            while (running){
                System.out.println("Running");
            }
        });
        thread1.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        running=false;
        System.out.println("Running Stopped");

    }
}
