package com.tns.onlineshopping.entities;

import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCart {
	private final Map<Product, Integer> items = new LinkedHashMap<>();

	public Map<Product, Integer> getItems() {
		return items;
	}

	public void addItem(Product product, int qty) {
		items.merge(product, qty, Integer::sum);
	}

	public void clear() {
		items.clear();
	}
}