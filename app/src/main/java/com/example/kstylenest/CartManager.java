package com.example.kstylenest;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private final List<Product> cartItems;
    private OnCartChangedListener listener;

    public interface OnCartChangedListener {
        void onCartChanged(int count);
    }

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void setListener(OnCartChangedListener listener) {
        this.listener = listener;
    }

    public void addProduct(Product product) {
        cartItems.add(product);
        notifyListener();
    }

    public void removeProduct(Product product) {
        cartItems.remove(product);
        notifyListener();
    }

    public void removeProductAt(int position) {
        if (position >= 0 && position < cartItems.size()) {
            cartItems.remove(position);
            notifyListener();
        }
    }

    private void notifyListener() {
        if (listener != null) {
            listener.onCartChanged(cartItems.size());
        }
    }

    public List<Product> getCartItems() {
        return cartItems;
    }

    public int getCartCount() {
        return cartItems.size();
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product item : cartItems) {
            total += item.getPrice();
        }
        return total;
    }

    public void clearCart() {
        cartItems.clear();
        notifyListener();
    }
}
