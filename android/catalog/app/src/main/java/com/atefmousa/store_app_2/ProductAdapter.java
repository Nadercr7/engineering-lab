package com.atefmousa.store_app_2;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private final int rowLayout;

    private final Product[] products;

    public ProductAdapter(Product[] products, int rowLayout) {
        this.rowLayout = rowLayout;
        this.products = products;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(rowLayout, parent, false);

        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        holder.bind(products[position]);
        final Product product = products[position];
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());
                builder.setTitle(product.getName());
                builder.setMessage(product.getDescription());
                builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
                builder.show();


            }
        });

    }

    @Override
    public int getItemCount() {
        return products.length;
    }


    static class ProductViewHolder extends RecyclerView.ViewHolder {

        ImageView image ;
        TextView name ;
        TextView price ;



        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.tvImage);
            name = itemView.findViewById(R.id.tvName);
            price = itemView.findViewById(R.id.tvPrice);
        }

        public void bind(Product product){
            image.setImageResource(product.getImageId());
            name.setText(product.getName());
            price.setText(product.formattedPrice());

        }
    }

}
