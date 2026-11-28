package org.example;

public class TicketCounter {
    private int ticketCount=10;

// 1. Synchronyzed Instance Method
//    public synchronized void purchaseTicket(){
//        if(ticketCount>0){
//            ticketCount--;
//            System.out.println(Thread.currentThread().getName() + " Purchased");
//        }else{
//            System.out.println("Tickets are sold out");
//        }
//        System.out.println("Available tickets = "+ ticketCount);
//    }

    //2. Synchronyzed Instance Block

    public void purchaseTicket(){

        System.out.println("Before Synchronyzation");

        synchronized (this) {
            if (ticketCount > 0) {
                ticketCount--;
                System.out.println(Thread.currentThread().getName() + " Purchased");
            } else {
                System.out.println("Tickets are sold out");
            }
            System.out.println("Available tickets = " + ticketCount);
        }

        System.out.println("After Synchronyzation");
    }
// 1. Synchronyzed Instance Method
//    public synchronized void returnTicket(){
//        if(ticketCount<=9){
//            ticketCount++;
//            System.out.println(Thread.currentThread().getName() +" Returned Ticket");
//        }else{
//            System.out.println("All tickets are available");
//        }
//
//        System.out.println("Available ticket count "+ ticketCount);
//    }

    // 2. Synchronyzed Instance Block

    public  void returnTicket(){

        System.out.println("Before Synchronyzation");
        synchronized (this) {
            if (ticketCount <= 9) {
                ticketCount++;
                System.out.println(Thread.currentThread().getName() + " Returned Ticket");
            } else {
                System.out.println("All tickets are available");
            }

            System.out.println("Available ticket count " + ticketCount);

            System.out.println("After Synchronyzation");
        }
    }
}
