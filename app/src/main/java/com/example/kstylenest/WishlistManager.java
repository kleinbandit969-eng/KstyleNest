package com.example.kstylenest;

import java.util.ArrayList;
import java.util.List;

public class WishlistManager {
    private static WishlistManager instance;
    private final List<Product> wishlistItems;

    private WishlistManager() {
        wishlistItems = new ArrayList<>();
    }

    public static synchronized WishlistManager getInstance() {
        if (instance == null) {
            instance = new WishlistManager();
        }
        return instance;
    }

    public void toggleWishlist(Product product) {
        if (isInWishlist(product)) {
            removeFromWishlist(product);
        } else {
            addToWishlist(product);
        }
    }

    private void addToWishlist(Product product) {
        if (!isInWishlist(product)) {
            wishlistItems.add(product);
        }
    }

    private void removeFromWishlist(Product product) {
        wishlistItems.removeIf(p -> p.getId().equals(product.getId()));
    }

    public boolean isInWishlist(Product product) {
        for (Product p : wishlistItems) {
            if (p.getId().equals(product.getId())) {
                return true;
            }
        }
        return false;
    }

    public List<Product> getWishlistItems() {
        return new ArrayList<>(wishlistItems);
    }
}
