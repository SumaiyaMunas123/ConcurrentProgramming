package org.example;

public class TicketCounterStaticMain {
    public static void main(String[] args) {
        Thread thread1= new Thread(()->{
            for(int i=0; i<5; i++){
                TicketCounterStatic.purchaseTicket();

            }
        }, "Thread 1");

        Thread thread2= new Thread(()->{
            for(int i=0; i<5; i++){
                TicketCounterStatic.returnTicket();
            }
        }, "Thread 2");
        thread1.start();
        thread2.start();
    }
}
