package com.cleancode;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;

public class AddHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange t) throws IOException {
        AppLogger.log("Adding user");
        
        String query = t.getRequestURI().getQuery();
        if (query != null && query.contains("name=") && query.contains("type=")) {
            String name = query.split("&")[0].split("=")[1];
            int type = Integer.parseInt(query.split("&")[1].split("=")[1]);
            
            User newUser = UserFactory.createUser(name, type);
            UserRepository.addUser(newUser);
        }

        String response = HtmlTemplate.renderHeader("User Added") +
                          "<a href='/' id='back'>Go Back</a>" +
                          "</body></html>";

        t.sendResponseHeaders(200, response.length());
        OutputStream os = t.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
