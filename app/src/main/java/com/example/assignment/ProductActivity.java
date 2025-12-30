package com.example.assignment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ProductActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnGoPayment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.products);

        repository.init();

        recyclerView = findViewById(R.id.recyclerProducts);
        btnGoPayment = findViewById(R.id.btnGoPayment);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(
                new ProductAdapter(this, repository.productList)
        );

        // 👉 MOVE TO PAYMENT WITH MULTIPLE PRODUCTS
        btnGoPayment.setOnClickListener(v -> {

            if (certrepository.cartList.isEmpty()) {
                Toast.makeText(this,
                        "Please select at least one product",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            startActivity(new Intent(this, payment.class));
        });
    }
}
