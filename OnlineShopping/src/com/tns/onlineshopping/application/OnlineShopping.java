package com.tns.onlineshopping.application;

import com.tns.onlineshopping.entities.*;
import com.tns.onlineshopping.service.*;


import java.util.*;

public class OnlineShopping {
    private final Scanner sc = new Scanner(System.in);
    private final ProductService productService = new ProductService();
    private final CustomerService customerService = new CustomerService();
    private final AdminService adminService = new AdminService();
    private final OrderService orderService = new OrderService();

    public static void main(String[] args) {
        new OnlineShopping().run();
    }

    private void run() {
        boolean exit = false;
        while (!exit) {
            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int ch = readInt();
            switch (ch) {
                case 1 : adminMenu();break;
                case 2 : customerMenu();break;
                case 3 : { System.out.println("Exiting..."); exit = true; }
                default : System.out.println("Invalid option. Try again.");
            }
        }
    }

    // ===== Admin Menu =====
    private void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Products");
            System.out.println("4. Create Admin");
            System.out.println("5. View Admins");
            System.out.println("6. Update Order Status");
            System.out.println("7. View Orders");
            System.out.println("8. Return");
            System.out.print("Choose an option: ");
            int ch = readInt();
            switch (ch) {
                case 1 : addProductFlow();
                case 2 : removeProductFlow();
                case 3 : viewProducts();
                case 4 :createAdminFlow();
                case 5 : viewAdmins();
                case 6 : updateOrderStatusFlow();
                case 7 : viewAllOrders();
                case 8 : { System.out.println("Exiting Admin..."); back = true; }
                default : System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void addProductFlow() {
        System.out.print("Enter Product ID: ");
        int id = readInt();
        System.out.print("Enter Product Name: ");
        String name = readLine();
        System.out.print("Enter Product Price: ");
        double price = readDouble();
        System.out.print("Enter Stock Quantity: ");
        int qty = readInt();
        productService.addProduct(new Product(id, name, price, qty));
        System.out.println("Product added successfully!");
    }

    private void removeProductFlow() {
        System.out.print("Enter Product ID to remove: ");
        int id = readInt();
        if (productService.removeProduct(id)) System.out.println("Product removed successfully!");
        else System.out.println("Product not found!");
    }

    private void viewProducts() {
        List<Product> products = productService.getAllProducts();
        System.out.println("Products:");
        if (products.isEmpty()) System.out.println("(none)");
        for (Product p : products) System.out.println(p);
    }

    private void createAdminFlow() {
        System.out.print("Enter User ID: ");
        int id = readInt();
        System.out.print("Enter Username: ");
        String username = readLine();
        System.out.print("Enter Email: ");
        String email = readLine();
        adminService.createAdmin(new Admin(id, username, email));
        System.out.println("Admin created successfully!");
    }

    private void viewAdmins() {
        List<Admin> admins = adminService.getAllAdmins();
        if (admins.isEmpty()) {
            System.out.println("No admins found.");
            return;
        }
        for (Admin a : admins) System.out.println(a);
    }

    private void updateOrderStatusFlow() {
        System.out.print("Enter Order ID: ");
        int orderId = readInt();
        System.out.print("Enter new status (Completed/Delivered/Cancelled): ");
        String status = readLine();
        boolean ok = orderService.updateOrderStatus(orderId, status);
        if (!ok) System.out.println("Order not found!");
    }

    private void viewAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        System.out.println("Orders:");
        for (Order o : orders) {
            System.out.println("Order ID: " + o.getOrderId() + ", Customer: " + o.getCustomer().getUsername() + ", Status: " + o.getStatus());
            for (ProductQuantityPair p : o.getProducts()) {
                System.out.println("  Product: " + p.getProduct().getName() + ", Quantity: " + p.getQuantity());
            }
        }
    }

    // ===== Customer Menu =====
    private void customerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nCustomer Menu:");
            System.out.println("1. Create Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. View Products");
            System.out.println("6. Return");
            System.out.print("Choose an option: ");
            int ch = readInt();
            switch (ch) {
                case 1 : createCustomerFlow();
                case 2 : viewCustomers();
                case 3 : placeOrderFlow();
                case 4 : viewCustomerOrdersFlow();
                case 5 : viewProducts();
                case 6: { System.out.println("Exiting Customer Menu..."); back = true; }
                default : System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void createCustomerFlow() {
        System.out.print("Enter User ID: ");
        int id = readInt();
        System.out.print("Enter Username: ");
        String username = readLine();
        System.out.print("Enter Email: ");
        String email = readLine();
        System.out.print("Enter Address: ");
        String address = readLine();
        customerService.createCustomer(new Customer(id, username, email, address));
        System.out.println("Customer created successfully!");
    }

    private void viewCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        System.out.println("Customers:");
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    private void placeOrderFlow() {
        try {
            System.out.print("Enter Customer ID: ");
            int cid = readInt();
            Map<Integer, Integer> map = new LinkedHashMap<>();
            while (true) {
                System.out.print("Enter Product ID to add to order (or -1 to complete): ");
                int pid = readInt();
                if (pid == -1) break;
                System.out.print("Enter quantity: ");
                int qty = readInt();
                map.merge(pid, qty, Integer::sum);
            }
            if (map.isEmpty()) { System.out.println("No items added."); return; }
            orderService.placeOrder(cid, map);
            System.out.println("Order placed successfully!");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void viewCustomerOrdersFlow() {
        System.out.print("Enter Customer ID: ");
        int cid = readInt();
        List<Order> orders = orderService.getOrdersByCustomer(cid);
        if (orders.isEmpty()) { System.out.println("No orders found."); return; }
        System.out.println("Orders:");
        for (Order o : orders) {
            System.out.println("Order ID: " + o.getOrderId() + ", Status: " + o.getStatus());
            for (ProductQuantityPair p : o.getProducts()) {
                System.out.println("  Product: " + p.getProduct().getName() + ", Quantity: " + p.getQuantity());
            }
        }
    }

    // ===== Helpers =====
    private int readInt() {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private double readDouble() {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Double.parseDouble(s);
            } catch (Exception e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private String readLine() {
        String s = sc.nextLine();
        return s != null ? s.trim() : "";
    }
}
