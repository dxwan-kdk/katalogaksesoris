package com.mp.katalogaksesoris;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private Context context;
    private List<Product> list;
    private String role;

    public ProductAdapter(Context context, List<Product> list, String role) {
        this.context = context;
        this.list = list;
        this.role = role;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product p = list.get(position);
        holder.name.setText(p.getNama());
        holder.cat.setText(p.getKategori().toUpperCase());
        holder.price.setText("Rp " + String.format("%,d", p.getHarga()));

        Glide.with(context)
                .load(p.getImageUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.img);

        holder.itemView.setOnClickListener(v -> {
            if (role.equals("admin")) {
                Intent intent = new Intent(context, AdminActivity.class);
                intent.putExtra("EDIT_DATA", p);
                context.startActivity(intent);
            } else {
                Intent intent = new Intent(context, DetailActivity.class);
                intent.putExtra("PRODUCT_DATA", p);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView name, cat, price;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgProductItem);
            name = itemView.findViewById(R.id.tvNameItem);
            cat = itemView.findViewById(R.id.tvCategory);
            price = itemView.findViewById(R.id.tvPriceItem);
        }
    }
}