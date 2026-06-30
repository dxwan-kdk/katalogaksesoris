package com.mp.katalogaksesoris;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rv;
    private ProductAdapter adapter;
    private ImageButton btnActionTop;
    private TextView tvRoleStatus;
    private Button btnAll, btnMouse, btnKeyboard;

    public static List<Product> dataMock = new ArrayList<>();
    public static List<Product> listKeranjang = new ArrayList<>();
    private String currentRole = "pembeli";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rv = findViewById(R.id.rvProduct);
        btnActionTop = findViewById(R.id.btnActionTop);
        tvRoleStatus = findViewById(R.id.tvRoleStatus);
        btnAll = findViewById(R.id.btnFilterAll);
        btnMouse = findViewById(R.id.btnFilterMouse);
        btnKeyboard = findViewById(R.id.btnFilterKeyboard);

        if (getIntent().getStringExtra("ROLE") != null) {
            currentRole = getIntent().getStringExtra("ROLE");
        }

        if (dataMock.isEmpty()) {
            dataMock.add(new Product("1", "Razer Mamba Wireless", "Mouse", 1500000, 8, "7G Optical Sensor, Dual Mode connectivity.", "https://via.placeholder.com/150"));
            dataMock.add(new Product("2", "Logitech G Pro X", "Keyboard", 2100000, 4, "Mechanical GX Blue Clicky Switches, Pro design.", "https://via.placeholder.com/150"));
            dataMock.add(new Product("3", "SteelSeries Rival 3", "Mouse", 650000, 12, "TrueMove Core Optical Gaming Sensor.", "https://via.placeholder.com/150"));
        }

        rv.setLayoutManager(new GridLayoutManager(this, 2));
        updateRecyclerView(dataMock);

        if (currentRole.equals("admin")) {
            tvRoleStatus.setText("Hi Admin!");
            btnActionTop.setImageResource(android.R.drawable.ic_input_add);
            btnActionTop.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AdminActivity.class)));
        } else {
            tvRoleStatus.setText("Hi Customer!");
            btnActionTop.setImageResource(android.R.drawable.ic_menu_compass);
            btnActionTop.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CartActivity.class)));
        }

        btnAll.setOnClickListener(v -> updateRecyclerView(dataMock));
        btnMouse.setOnClickListener(v -> filterData("Mouse"));
        btnKeyboard.setOnClickListener(v -> filterData("Keyboard"));
    }

    private void filterData(String cat) {
        List<Product> filtered = dataMock.stream().filter(p -> p.getKategori().equalsIgnoreCase(cat)).collect(Collectors.toList());
        updateRecyclerView(filtered);
    }

    private void updateRecyclerView(List<Product> currentList) {
        adapter = new ProductAdapter(this, currentList, currentRole);
        rv.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) adapter.notifyDataSetChanged();
    }
}