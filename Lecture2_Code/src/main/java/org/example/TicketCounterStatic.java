package org.example;

public class TicketCounterStatic {
    private static int ticketCount=10;
        //1. Static Synchronyzed Method
//    public static synchronized void purchaseTicket(){
//        if(ticketCount>0){
//            ticketCount--;
//            System.out.println(Thread.currentThread().getName() + " Purchased");
//        }else{
//            System.out.println("Tickets are sold out");
//        }
//        System.out.println("Available tickets = "+ ticketCount);
//    }

    //2. Static Synchronyzed Block
    public static void purchaseTicket(){
        System.out.println("Before Synchronyzation");
        synchronized (TicketCounterStatic.class) {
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

    // 1. Synchronyzed Static Method
//    public static synchronized void returnTicket(){
//        if(ticketCount<=9){
//            ticketCount++;
//            System.out.println(Thread.currentThread().getName() +" Returned Ticket");
//        }else{
//            System.out.println("All tickets are available");
//        }
//
//        System.out.println("Available ticket count "+ ticketCount);
//    }

    // 2. Synchronyzed Static Block

    public static void returnTicket(){
        System.out.println("Before Synchronyzation");
        synchronized (TicketCounterStatic.class) {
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
