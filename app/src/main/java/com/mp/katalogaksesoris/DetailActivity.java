package com.mp.katalogaksesoris;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    private Product selectedProduct;
    private int orderQty = 1;
    private TextView tvQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageButton btnBack = findViewById(R.id.btnBack);
        ImageView imgDetail = findViewById(R.id.imgDetail);
        TextView tvName = findViewById(R.id.tvDetailName);
        TextView tvPrice = findViewById(R.id.tvDetailPrice);
        TextView tvDesc = findViewById(R.id.tvDetailDesc);
        tvQty = findViewById(R.id.tvDetailQuantity);
        ImageButton btnIncr = findViewById(R.id.btnDetailIncrease);
        ImageButton btnDecr = findViewById(R.id.btnDetailDecrease);
        Button btnAdd = findViewById(R.id.btnAddToCart);

        btnBack.setOnClickListener(v -> finish());

        if (getIntent().hasExtra("PRODUCT_DATA")) {
            selectedProduct = (Product) getIntent().getSerializableExtra("PRODUCT_DATA");
            tvName.setText(selectedProduct.getNama());
            tvPrice.setText("Rp " + String.format("%,d", selectedProduct.getHarga()));
            tvDesc.setText(selectedProduct.getDeskripsi());
            Glide.with(this).load(selectedProduct.getImageUrl()).placeholder(android.R.drawable.ic_menu_gallery).into(imgDetail);
        }

        btnIncr.setOnClickListener(v -> {
            if (orderQty < selectedProduct.getStok()) {
                orderQty++;
                tvQty.setText(String.valueOf(orderQty));
            } else {
                Toast.makeText(this, "Stok maksimum tercapai!", Toast.LENGTH_SHORT).show();
            }
        });

        btnDecr.setOnClickListener(v -> {
            if (orderQty > 1) {
                orderQty--;
                tvQty.setText(String.valueOf(orderQty));
            }
        });

        btnAdd.setOnClickListener(v -> {
            if (selectedProduct.getStok() >= orderQty) {
                boolean exist = false;
                for (Product p : MainActivity.listKeranjang) {
                    if (p.getId().equals(selectedProduct.getId())) {
                        p.setQuantity(p.getQuantity() + orderQty);
                        exist = true;
                        break;
                    }
                }
                if (!exist) {
                    selectedProduct.setQuantity(orderQty);
                    MainActivity.listKeranjang.add(selectedProduct);
                }
                Toast.makeText(this, "Berhasil masuk keranjang!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Stok tidak mencukupi!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}