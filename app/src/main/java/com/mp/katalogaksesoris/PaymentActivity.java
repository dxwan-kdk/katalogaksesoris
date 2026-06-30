package com.mp.katalogaksesoris;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        TextView tvFinal = findViewById(R.id.tvFinalTotal);
        EditText etAdd = findViewById(R.id.etAddress);
        Button btnPay = findViewById(R.id.btnProsesBayar);

        int bill = getIntent().getIntExtra("TOTAL_BAYAR", 0);
        tvFinal.setText("Total Tagihan: Rp " + String.format("%,d", bill));

        btnPay.setOnClickListener(v -> {
            String address = etAdd.getText().toString().trim();
            if (address.isEmpty()) {
                Toast.makeText(this, "Alamat kirim harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Pembayaran Berhasil diproses!", Toast.LENGTH_LONG).show();
            MainActivity.listKeranjang.clear();

            Intent intent = new Intent(PaymentActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}