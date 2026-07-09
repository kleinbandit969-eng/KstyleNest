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
        // Men's Category
        products.add(new Product("1", "Men's Classic White Tee", "Minimalist 100% organic cotton tee for men.", 25.00, "https://images.unsplash.com/photo-1521572267360-ee0c2909d518?w=800", "Men"));
        products.add(new Product("2", "Men's Urban Denim Jacket", "Distressed denim for a rugged look.", 85.00, "https://images.unsplash.com/photo-1523205771623-e0faa4d2813d?w=800", "Men"));
        
        // Women's Category
        products.add(new Product("3", "Women's Floral Breeze Dress", "Perfect for sunny afternoons.", 45.00, "https://images.unsplash.com/photo-1572804013309-59a88b7e92f1?w=800", "Women"));
        products.add(new Product("4", "Women's Midnight Slim Jeans", "Premium stretch denim in deep indigo.", 65.00, "https://images.unsplash.com/photo-1542272604-787c3835535d?w=800", "Women"));
        
        // Kids' Category
        products.add(new Product("5", "Kids' Cloud Grey Hoodie", "Ultra-soft fleece for maximum comfort.", 35.00, "https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=800", "Kids"));
        products.add(new Product("6", "Kids' Playful Trousers", "Durable and flexible for active kids.", 30.00, "https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?w=800", "Kids"));
        
        // Shoes Category
        products.add(new Product("7", "Men's Sport Sneakers", "High-performance sneakers for everyday use.", 90.00, "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800", "Shoes"));
        products.add(new Product("8", "Women's Leather Boots", "Elegant and sturdy leather boots.", 120.00, "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?w=800", "Shoes"));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public List<Product> getProductsByCategory(String category) {
        if (category.equalsIgnoreCase("All")) return getAllProducts();
        List<Product> filtered = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                filtered.add(p);
            }
        }
        return filtered;
    }
}
