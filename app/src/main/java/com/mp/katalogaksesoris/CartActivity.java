package com.mp.katalogaksesoris;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class CartActivity extends AppCompatActivity {

    private RecyclerView rvCart;
    private CartAdapter adapter;
    private TextView tvTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        rvCart = findViewById(R.id.rvCart);
        tvTotal = findViewById(R.id.tvTotalHarga);
        Button btnCheck = findViewById(R.id.btnCheckout);
        ImageButton btnBack = findViewById(R.id.btnBackCart);

        btnBack.setOnClickListener(v -> finish());

        rvCart.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(this, MainActivity.listKeranjang, this::recalcTotal);
        rvCart.setAdapter(adapter);

        recalcTotal();

        btnCheck.setOnClickListener(v -> {
            if (MainActivity.listKeranjang.isEmpty()) {
                Toast.makeText(this, "Keranjang Anda masih kosong!", Toast.LENGTH_SHORT).show();
            } else {
                int totalPay = MainActivity.listKeranjang.stream().mapToInt(p -> p.getHarga() * p.getQuantity()).sum();
                Intent intent = new Intent(CartActivity.this, PaymentActivity.class);
                intent.putExtra("TOTAL_BAYAR", totalPay);
                startActivity(intent);
            }
        });
    }

    private void recalcTotal() {
        int total = MainActivity.listKeranjang.stream().mapToInt(p -> p.getHarga() * p.getQuantity()).sum();
        tvTotal.setText("Rp " + String.format("%,d", total));
    }
}