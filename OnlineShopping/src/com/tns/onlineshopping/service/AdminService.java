package com.tns.onlineshopping.service; 

import com.tns.onlineshopping.entities.Admin;
import com.tns.onlineshopping.datastore.DataStore;

import java.util.ArrayList;
import java.util.List;

public class AdminService {
    public void createAdmin(Admin admin) {
        DataStore.ADMINS.put(admin.getUserId(), admin);
    }

    public List<Admin> getAllAdmins() {
        return new ArrayList<>(DataStore.ADMINS.values());
    }
}