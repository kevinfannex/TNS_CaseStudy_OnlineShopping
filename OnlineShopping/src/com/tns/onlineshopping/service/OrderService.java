package com.tns.onlineshopping.service;

import com.tns.onlineshopping.datastore.DataStore;
import com.tns.onlineshopping.entities.*;

import java.util.*;

public class OrderService {
    public Order placeOrder(int customerId, Map<Integer, Integer> productIdToQty) {
        Customer customer = DataStore.CUSTOMERS.get(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found");
        }

        // Validate stock first
        for (Map.Entry<Integer, Integer> e : productIdToQty.entrySet()) {
            Product p = DataStore.PRODUCTS.get(e.getKey());
            int qty = e.getValue();
            if (p == null) throw new IllegalArgumentException("Product ID " + e.getKey() + " not found");
            if (qty <= 0) throw new IllegalArgumentException("Quantity must be positive for product " + p.getName());
            if (p.getStockQuantity() < qty) throw new IllegalArgumentException("Insufficient stock for product " + p.getName());
        }

        int orderId = DataStore.nextOrderId();
        Order order = new Order(orderId, customer);

        // Deduct stock and build order
        for (Map.Entry<Integer, Integer> e : productIdToQty.entrySet()) {
            Product p = DataStore.PRODUCTS.get(e.getKey());
            int qty = e.getValue();
            p.decreaseStock(qty);
            order.addProduct(p, qty);
        }

        DataStore.ORDERS.put(orderId, order);
        customer.getOrders().add(order);
        customer.getShoppingCart().clear(); // simple behavior
        return order;
    }

    public boolean updateOrderStatus(int orderId, String newStatus) {
        Order order = DataStore.ORDERS.get(orderId);
        if (order == null) return false;
        String prev = order.getStatus();
        if (prev.equals("Cancelled")) { // already cancelled; no stock adjustment on re-change
            order.setStatus(newStatus);
            return true;
        }
        if ("Cancelled".equalsIgnoreCase(newStatus)) {
            // restock
            for (ProductQuantityPair pqp : order.getProducts()) {
                pqp.getProduct().increaseStock(pqp.getQuantity());
            }
        }
        order.setStatus(cap(newStatus));
        return true;
    }

    private String cap(String s) {
        if (s == null || s.trim().isEmpty()) return "Pending";
        String v = s.trim().toLowerCase();
        if (v.equals("completed")) return "Completed";
        if (v.equals("delivered")) return "Delivered";
        if (v.equals("cancelled")) return "Cancelled";
        return "Pending";
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(DataStore.ORDERS.values());
    }

    public List<Order> getOrdersByCustomer(int customerId) {
        Customer c = DataStore.CUSTOMERS.get(customerId);
        if (c == null) return List.of();
        return new ArrayList<>(c.getOrders());
    }
}