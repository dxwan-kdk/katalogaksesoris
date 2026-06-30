package com.mp.katalogaksesoris;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    private Product editTarget = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        TextView tvTitle = findViewById(R.id.tvAdminTitle);
        EditText etName = findViewById(R.id.etAdminName);
        EditText etCat = findViewById(R.id.etAdminCategory);
        EditText etPrice = findViewById(R.id.etAdminPrice);
        EditText etStock = findViewById(R.id.etAdminStock);
        EditText etUrl = findViewById(R.id.etAdminImageUrl);
        EditText etDesc = findViewById(R.id.etAdminDesc);
        Button btnSave = findViewById(R.id.btnAdminSave);
        Button btnDel = findViewById(R.id.btnAdminDelete);

        if (getIntent().hasExtra("EDIT_DATA")) {
            editTarget = (Product) getIntent().getSerializableExtra("EDIT_DATA");
            tvTitle.setText("Edit Produk Aksesoris");
            etName.setText(editTarget.getNama());
            etCat.setText(editTarget.getKategori());
            etPrice.setText(String.valueOf(editTarget.getHarga()));
            etStock.setText(String.valueOf(editTarget.getStok()));
            etUrl.setText(editTarget.getImageUrl());
            etDesc.setText(editTarget.getDeskripsi());
            btnDel.setVisibility(View.VISIBLE);
        } else {
            btnDel.setVisibility(View.GONE);
        }

        btnSave.setOnClickListener(v -> {
            try {
                String n = etName.getText().toString().trim();
                String c = etCat.getText().toString().trim();
                int p = Integer.parseInt(etPrice.getText().toString().trim());
                int s = Integer.parseInt(etStock.getText().toString().trim());
                String u = etUrl.getText().toString().trim();
                String d = etDesc.getText().toString().trim();

                if (editTarget == null) {
                    MainActivity.dataMock.add(new Product(String.valueOf(System.currentTimeMillis()), n, c, p, s, d, u));
                } else {
                    editTarget.setNama(n);
                    editTarget.setKategori(c);
                    editTarget.setHarga(p);
                    editTarget.setStok(s);
                    editTarget.setImageUrl(u);
                    editTarget.setDeskripsi(d);
                }
                finish();
            } catch (Exception e) {
                Toast.makeText(this, "Data input salah atau belum lengkap!", Toast.LENGTH_SHORT).show();
            }
        });

        btnDel.setOnClickListener(v -> {
            if (editTarget != null) {
                MainActivity.dataMock.removeIf(p -> p.getId().equals(editTarget.getId()));
                finish();
            }
        });
    }
}