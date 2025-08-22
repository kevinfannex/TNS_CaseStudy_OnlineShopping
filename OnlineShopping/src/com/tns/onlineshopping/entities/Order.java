package com.tns.onlineshopping.entities;

import java.util.*;

public class Order {
    private final int orderId;
    private final Customer customer;
    private final List<ProductQuantityPair> products = new ArrayList<>();
    private String status; 	

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.status = "Pending";
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<ProductQuantityPair> getProducts() { return products; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public void addProduct(Product product, int qty) {
        products.add(new ProductQuantityPair(product, qty));
    }
}