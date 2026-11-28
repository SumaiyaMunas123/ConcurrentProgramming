package org.example;

public class Order {
    private String order;
    private boolean orderAvailable=false;

    public synchronized void placeOrder(String food){
        while (orderAvailable){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        this.order=food;// producer place order
        orderAvailable=true;
        System.out.println(Thread.currentThread().getName() +"- placed the order "+ food);
        notifyAll();
    }

    public synchronized void takeOrder(){
        while (!orderAvailable){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName()+ "- Consumed the order- "+order);
            orderAvailable=false;
            notifyAll();
        }
    }

}
