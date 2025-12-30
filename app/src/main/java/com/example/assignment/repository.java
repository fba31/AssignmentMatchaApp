package com.example.assignment;

import java.util.ArrayList;

public class repository {

    // Shared product list (TEMP – SQLite later)
    public static ArrayList<Product> productList = new ArrayList<>();

    public static void init() {
        if (productList.isEmpty()) {
            productList.add(new Product("Organic Matcha", "7 OMR", R.drawable.matcha1));
            productList.add(new Product("Premium Matcha", "8.5 OMR", R.drawable.matcha2));

        }
    }
}
