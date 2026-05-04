package com.cleancode;

public abstract class User {
    private String name;

    public User(String name) {
        this.name = name;
        AppLogger.log("User created: " + name);
    }

    public String getName() {
        return name;
    }

    public String getDetails() {
        return name + " (" + getRoleName() + ")";
    }

    public abstract double calculateDiscount();
    public abstract String getRoleName();
}
