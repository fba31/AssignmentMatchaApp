package com.example.assignment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class payment extends AppCompatActivity {

    TextView txtSummary;
    Button btnPay, btnBackProducts, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.payment);

        txtSummary = findViewById(R.id.txtSummary);
        btnPay = findViewById(R.id.btnPay);
        btnBackProducts = findViewById(R.id.btnBackProducts);
        btnLogout = findViewById(R.id.btnLogout);

        showCartSummary();

        // ✅ PAY
        btnPay.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Payment Successful ✔",
                    Toast.LENGTH_LONG).show();

            certrepository.clear();

            // Go back to products after payment
            Intent intent = new Intent(payment.this, ProductActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        // 🔙 BACK TO PRODUCTS
        btnBackProducts.setOnClickListener(v -> {
            finish(); // just go back
        });

        // 🚪 LOG OUT
        btnLogout.setOnClickListener(v -> {
            certrepository.clear();

            Intent intent = new Intent(payment.this, login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    private void showCartSummary() {
        StringBuilder summary = new StringBuilder();
        double total = 0;

        for (Product p : certrepository.cartList) {
            summary.append(p.getName())
                    .append(" - ")
                    .append(p.getPrice())
                    .append("\n");

            total += Double.parseDouble(
                    p.getPrice().replace(" OMR", "")
            );
        }

        summary.append("\nTotal: ").append(total).append(" OMR");
        txtSummary.setText(summary.toString());
    }
}
