package com.cleancode;

public class AppLogger {
    private static final String LOG_PREFIX = "[APP-LOG] ";

    public static void log(String message) {
        System.out.println(LOG_PREFIX + message);
    }
}
