package com.tns.onlineshopping.service;

import com.tns.onlineshopping.entities.Customer;
import com.tns.onlineshopping.datastore.DataStore;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    public void createCustomer(Customer customer) {
        DataStore.CUSTOMERS.put(customer.getUserId(), customer);
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(DataStore.CUSTOMERS.values());
    }
}