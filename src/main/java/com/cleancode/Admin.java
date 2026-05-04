package com.cleancode;

public class Admin extends User {
    public Admin(String name) {
        super(name);
    }

    @Override
    public double calculateDiscount() {
        return 0.5;
    }

    @Override
    public String getRoleName() {
        return "Admin";
    }
}
