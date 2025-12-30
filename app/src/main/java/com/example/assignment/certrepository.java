package com.example.assignment;

import java.util.ArrayList;

public class certrepository {

    public static ArrayList<Product> cartList = new ArrayList<>();

    public static void toggle(Product product) {
        if (cartList.contains(product)) {
            cartList.remove(product);
        } else {
            cartList.add(product);
        }
    }

    public static boolean contains(Product product) {
        return cartList.contains(product);
    }

    public static void clear() {
        cartList.clear();
    }
}
