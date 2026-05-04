package com.cleancode;

public class NormalUser extends User {
    public NormalUser(String name) {
        super(name);
    }

    @Override
    public double calculateDiscount() {
        return 0.1;
    }

    @Override
    public String getRoleName() {
        return "User";
    }
}
