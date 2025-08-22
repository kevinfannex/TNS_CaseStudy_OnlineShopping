package com.tns.onlineshopping.service;

import com.tns.onlineshopping.entities.Product;
import com.tns.onlineshopping.datastore.DataStore;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    public void addProduct(Product product) {
        DataStore.PRODUCTS.put(product.getProductId(), product);
    }

    public boolean removeProduct(int productId) {
        return DataStore.PRODUCTS.remove(productId) != null;
    }

    public Product getProduct(int productId) {
        return DataStore.PRODUCTS.get(productId);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(DataStore.PRODUCTS.values());
    }
}
