package com.example.kstylenest;

import java.io.Serializable;
import java.util.List;

public class Order implements Serializable {
    private final String orderId;
    private final List<CartItem> items;
    private final double totalAmount;
    private final String date;
    private final String status;

    public Order(String orderId, List<CartItem> items, double totalAmount, String date, String status) {
        this.orderId = orderId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.date = date;
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public List<CartItem> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
    public String getDate() { return date; }
    public String getStatus() { return status; }
}
