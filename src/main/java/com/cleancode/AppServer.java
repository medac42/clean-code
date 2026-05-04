package com.cleancode;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

public class AppServer {
    private HttpServer server;

    public void start() throws IOException {
        server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", new IndexHandler());
        server.createContext("/add", new AddHandler());
        server.setExecutor(null);
        server.start();
        AppLogger.log("Server started on port 8080");
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
        }
    }
}
