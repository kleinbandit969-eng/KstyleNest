package com.example.kstylenest;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static ProductRepository instance;
    private final List<Product> products;

    private ProductRepository() {
        products = new ArrayList<>();
        loadSampleData();
    }

    public static synchronized ProductRepository getInstance() {
        if (instance == null) {
            instance = new ProductRepository();
        }
        return instance;
    }

    private void loadSampleData() {
        // Men's Category - Prices updated to Ksh (under 5000)
        products.add(new Product("m1", "Men's Urban Tee", "Breathable cotton tee for everyday style.", 1500.00, String.valueOf(R.drawable.mt1), "Men"));
        products.add(new Product("m2", "Men's Graphic Tee", "Premium fabric with modern print.", 1800.00, String.valueOf(R.drawable.mt2), "Men"));
        products.add(new Product("m3", "Men's Essential Polo", "Classic fit for a smart-casual look.", 2500.00, String.valueOf(R.drawable.mt3), "Men"));
        products.add(new Product("m4", "Men's Slim Chinos", "Flexible and stylish chinos for work or play.", 3500.00, String.valueOf(R.drawable.mb1), "Men"));
        products.add(new Product("m5", "Men's Cargo Pants", "Durable design with multiple utility pockets.", 4200.00, String.valueOf(R.drawable.mb3), "Men"));

        // Women's Category - Prices updated to Ksh (under 5000)
        products.add(new Product("w1", "Women's Silk Blouse", "Elegant silk top for special occasions.", 2800.00, String.valueOf(R.drawable.lt1), "Women"));
        products.add(new Product("w2", "Women's Summer Knit", "Lightweight knit perfect for layering.", 2200.00, String.valueOf(R.drawable.lt2), "Women"));
        products.add(new Product("w3", "Women's Floral Gown", "Stunning floral pattern for a fresh look.", 4500.00, String.valueOf(R.drawable.d2), "Women"));
        products.add(new Product("w4", "Women's Cocktail Dress", "Chic and sophisticated evening wear.", 4900.00, String.valueOf(R.drawable.d3), "Women"));
        products.add(new Product("w5", "Women's Slim Fit Jeans", "Premium stretch denim in classic blue.", 3200.00, String.valueOf(R.drawable.lj1), "Women"));

        // Kids' Category - Prices updated to Ksh (under 5000)
        products.add(new Product("k1", "Kids' Comfy Hoodie", "Ultra-soft fleece to keep them warm.", 1200.00, String.valueOf(R.drawable.k1), "Kids"));
        products.add(new Product("k2", "Kids' Playful Set", "Durable cotton set for active play.", 1500.00, String.valueOf(R.drawable.k3), "Kids"));
        products.add(new Product("k3", "Kids' Denim Jacket", "Classic style for the little ones.", 2000.00, String.valueOf(R.drawable.k4), "Kids"));
        products.add(new Product("k4", "Kids' Cotton PJs", "Soft and breathable for a good night's sleep.", 850.00, String.valueOf(R.drawable.k8), "Kids"));

        // Shoes Category - Prices updated to Ksh (under 5000)
        products.add(new Product("s1", "Men's Sport Runners", "Lightweight sneakers for maximum performance.", 3800.00, String.valueOf(R.drawable.ms2), "Shoes"));
        products.add(new Product("s2", "Men's Leather Loafers", "Sophisticated leather shoes for formal events.", 4500.00, String.valueOf(R.drawable.ms3), "Shoes"));
        products.add(new Product("s3", "Women's Classic Pumps", "Timeless elegance for any outfit.", 3500.00, String.valueOf(R.drawable.ws2), "Shoes"));
        products.add(new Product("s4", "Women's Sporty Flats", "Comfortable flats for all-day walking.", 2500.00, String.valueOf(R.drawable.ws3), "Shoes"));
        products.add(new Product("s5", "Women's Ankle Boots", "Stylish leather boots with a steady heel.", 4800.00, String.valueOf(R.drawable.ws4), "Shoes"));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public List<Product> getProductsByCategory(String category) {
        if (category == null || category.equalsIgnoreCase("All")) return getAllProducts();
        List<Product> filtered = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                filtered.add(p);
            }
        }
        return filtered;
    }
}
