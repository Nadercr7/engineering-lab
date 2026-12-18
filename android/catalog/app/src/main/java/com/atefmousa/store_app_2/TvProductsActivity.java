package com.atefmousa.store_app_2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class TvProductsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tv_products);

        Product[] tv_products = {
                new Product("Studio 43", 800, "43-inch display for smaller rooms.", R.drawable.tv1),
                new Product("Lounge 55", 900, "55-inch display with a wide viewing angle.", R.drawable.tv2),
                new Product("Cinema 65", 1000, "65-inch display for home cinema.", R.drawable.tv3)
        };

        RecyclerView recyclerView = findViewById(R.id.recylcerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ProductAdapter(tv_products, R.layout.single_tv_design));


    }
}
