package com.example.assignment;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.content.Intent;

import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class admin extends AppCompatActivity {

    EditText edtName, edtPrice;
    Spinner spinnerImage;
    Button btnAdd;

    // 🔹 Image names & resources
    String[] imageNames = {"Organic Matcha", "Premium Matcha"};
    int[] imageResIds = {
            R.drawable.matcha1,
            R.drawable.matcha2,

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin);

        repository.init();

        edtName = findViewById(R.id.edtName);
        edtPrice = findViewById(R.id.edtPrice);
        spinnerImage = findViewById(R.id.spinnerImage);
        btnAdd = findViewById(R.id.btnAddProduct);

        Button btnGoProducts = findViewById(R.id.btnGoProducts);

        btnGoProducts.setOnClickListener(v -> {
            Intent intent = new Intent(admin.this, ProductActivity.class);
            startActivity(intent);
        });


        // Spinner adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                imageNames
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerImage.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {

            String name = edtName.getText().toString();
            String price = edtPrice.getText().toString();

            if (name.isEmpty() || price.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedIndex = spinnerImage.getSelectedItemPosition();
            int selectedImage = imageResIds[selectedIndex];

            repository.productList.add(
                    new Product(name, price + " OMR", selectedImage)
            );

            Toast.makeText(this, "Product Added ✔", Toast.LENGTH_SHORT).show();

            edtName.setText("");
            edtPrice.setText("");
        });
    }
}
