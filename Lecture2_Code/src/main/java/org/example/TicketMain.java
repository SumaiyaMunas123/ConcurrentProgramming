package org.example;

public class TicketMain {
    public static void main(String[] args) {
        TicketCounter ticketCounter= new TicketCounter();
        Thread thread1= new Thread(()->{
            for(int i=0; i<5; i++){
                ticketCounter.purchaseTicket();
            }
        }, "Thread 1");

        Thread thread2= new Thread(()->{
            for(int i=0; i<5; i++){
                ticketCounter.returnTicket();
            }
        }, "Thread 2");

        thread1.start();
        thread2.start();
    }
}
