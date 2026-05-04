package com.cleancode;

public class UserFactory {
    public static User createUser(String name, int type) {
        if (type == 1) {
            return new Admin(name);
        }
        return new NormalUser(name);
    }
}
