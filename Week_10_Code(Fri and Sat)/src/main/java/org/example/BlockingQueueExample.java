package org.example;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueExample {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue= new ArrayBlockingQueue<>(3);

        Thread producer= new Thread(()->{
            for(int i=0; i<=5; i++){
                try {
                    queue.put(i);
                    System.out.println("Producer Added : "+i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumer= new Thread(()->{
            for(int i=0; i<=5; i++){
                try {
                int val= queue.take();
                    System.out.println("Consumer Removed : "+val);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        for(int i: queue){
            System.out.println(i);
        }
    }
}
