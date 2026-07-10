package com.example.kstylenest;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    private static OrderRepository instance;
    private final List<Order> orders;

    private OrderRepository() {
        orders = new ArrayList<>();
    }

    public static synchronized OrderRepository getInstance() {
        if (instance == null) {
            instance = new OrderRepository();
        }
        return instance;
    }

    public void addOrder(Order order) {
        orders.add(0, order); // Add new orders to the top
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }
}
