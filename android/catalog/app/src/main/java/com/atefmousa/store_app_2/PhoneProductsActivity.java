package com.atefmousa.store_app_2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class PhoneProductsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_phone_products);

        Product[] phones = {
                new Product("Pocket", 280, "Compact handset with 128 GB of storage.", android.R.drawable.ic_menu_call),
                new Product("Field", 410, "Larger battery with 256 GB of storage.", android.R.drawable.ic_menu_call),
                new Product("Lens", 620, "Telephoto camera with 512 GB of storage.", android.R.drawable.ic_menu_call)
        };
        RecyclerView list = findViewById(R.id.phone_list);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(new ProductAdapter(phones, R.layout.single_phone_design));
    }
}
