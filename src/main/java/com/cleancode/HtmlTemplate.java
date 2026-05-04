package com.cleancode;

public class HtmlTemplate {
    public static String renderHeader(String title) {
        return "<html><head><title>" + title + "</title></head><body><h1>" + title + "</h1>";
    }

    public static String renderUserLi(User u) {
        return "<li>" + u.getDetails() + " - Discount: " + u.calculateDiscount() + "</li>";
    }
}
