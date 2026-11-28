public class BookingaTicket implements Runnable{
    private int customerID;
    public BookingaTicket(int customerID){
        this.customerID=customerID;
    }
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+
                "- Customer ID: "+customerID+ " Started booking Ticket");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(Thread.currentThread().getName()+
                "- Customer ID: "+customerID+ " Finished booking Ticket");
    }
}
