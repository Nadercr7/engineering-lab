package com.atefmousa.store_app_2;

import java.text.NumberFormat;
import java.util.Locale;

final class Product {
    private final String name;
    private final int priceUsd;
    private final String description;
    private final int imageId;

    Product(String name, int priceUsd, String description, int imageId) {
        if (priceUsd < 0 || name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("A product needs a name and a nonnegative price");
        }
        this.name = name;
        this.priceUsd = priceUsd;
        this.description = description;
        this.imageId = imageId;
    }

    String getName() { return name; }
    String formattedPrice() { return NumberFormat.getCurrencyInstance(Locale.US).format(priceUsd); }
    String getDescription() { return description; }
    int getImageId() { return imageId; }
}
