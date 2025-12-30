package com.example.assignment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class matcha extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matcha);

        // Splash delay then go to Login
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(matcha.this, login.class);
            startActivity(intent);
            finish(); // prevent going back to splash
        }, 2000); // 2 seconds
    }
}