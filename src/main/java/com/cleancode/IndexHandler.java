package com.cleancode;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;

public class IndexHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange t) throws IOException {
        AppLogger.log("Accessing index");
        
        StringBuilder response = new StringBuilder();
        response.append(HtmlTemplate.renderHeader("Index"));
        response.append("<form action='/add' method='GET'>")
                .append("Name: <input type='text' name='name' id='name'/><br/>")
                .append("Type (1=Admin, 2=User): <input type='text' name='type' id='type'/><br/>")
                .append("<input type='submit' id='submit' value='Add User'/>")
                .append("</form>")
                .append("<h2>Users:</h2><ul>");
                
        for (User u : UserRepository.getUsers()) {
            response.append(HtmlTemplate.renderUserLi(u));
        }
        response.append("</ul></body></html>");

        sendResponse(t, response.toString());
    }

    private void sendResponse(HttpExchange t, String response) throws IOException {
        t.sendResponseHeaders(200, response.length());
        OutputStream os = t.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
