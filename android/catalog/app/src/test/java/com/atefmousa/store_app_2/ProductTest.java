package com.atefmousa.store_app_2;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProductTest {
    @Test public void displayDetails() {
        Product p = new Product("Cinema 65", 1000, "Home cinema", 9);
        assertEquals("$1,000.00", p.formattedPrice());
        assertEquals("Cinema 65", p.getName());
        assertEquals("Home cinema", p.getDescription());
        assertEquals(9, p.getImageId());
    }

    @Test public void zeroPriceIsValid() {
        assertEquals("$0.00", new Product("Sample", 0, "", 1).formattedPrice());
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectNegativePrice() { new Product("Pocket", -1, "", 1); }

    @Test(expected = IllegalArgumentException.class)
    public void rejectBlankName() { new Product("  ", 10, "", 1); }
}
