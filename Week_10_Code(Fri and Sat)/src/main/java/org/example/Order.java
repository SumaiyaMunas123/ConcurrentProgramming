package org.example;

public class Order {
    private int orderId;
    private String orderName;
    private String location;
    private  double price;

    public Order(int orderId, String orderName, String location, double price) {
        this.orderId = orderId;
        this.orderName = orderName;
        this.location = location;
        this.price = price;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getOrderName() {
        return orderName;
    }

    public String getLocation() {
        return location;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", orderName='" + orderName + '\'' +
                ", location='" + location + '\'' +
                ", price=" + price +
                '}';
    }
}
