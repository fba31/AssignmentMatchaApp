package com.example.assignment;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        DBHelper db = new DBHelper(this);

        if (db.getProducts().isEmpty()) {
            db.addProduct("Organic Matcha", "7 OMR", R.drawable.matcha1);
            db.addProduct("Premium Matcha", "8.5 OMR", R.drawable.matcha2);

        }



    }
}