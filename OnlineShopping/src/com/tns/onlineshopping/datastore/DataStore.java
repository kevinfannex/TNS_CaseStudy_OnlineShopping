package com.tns.onlineshopping.datastore;

import com.tns.onlineshopping.entities.*;

import java.util.*;

public class DataStore {
    public static final Map<Integer, Product> PRODUCTS = new LinkedHashMap<>();
    public static final Map<Integer, Customer> CUSTOMERS = new LinkedHashMap<>();
    public static final Map<Integer, Admin> ADMINS = new LinkedHashMap<>();
    public static final Map<Integer, Order> ORDERS = new LinkedHashMap<>();

    private static int ORDER_SEQ = 0;

    public static synchronized int nextOrderId() {
        return ++ORDER_SEQ;
    }
}