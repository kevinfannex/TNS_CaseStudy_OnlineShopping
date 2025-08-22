package com.tns.onlineshopping.entities;

import java.util.*;

public class Customer extends User {
    private String address;
    private ShoppingCart shoppingCart;
    private final List<Order> orders = new ArrayList<>();

    public Customer(int userId, String username, String email, String address) {
        super(userId, username, email);
        this.address = address;
        this.shoppingCart = new ShoppingCart();
    }

    public String getAddress() { return address; }
    public ShoppingCart getShoppingCart() { return shoppingCart; }
    public List<Order> getOrders() { return orders; }

    @Override
    public String toString() {
        return super.toString() + ", Customer Address : " + address;
    }
}