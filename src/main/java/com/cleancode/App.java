package com.cleancode;

import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        AppServer server = new AppServer();
        server.start();
    }
}
