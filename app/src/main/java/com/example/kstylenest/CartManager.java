package com.example.kstylenest;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private final List<CartItem> cartItems;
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
        for (CartItem item : cartItems) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.incrementQuantity();
                notifyListener();
                return;
            }
        }
        cartItems.add(new CartItem(product, 1));
        notifyListener();
    }

    public void removeProduct(Product product) {
        cartItems.removeIf(item -> item.getProduct().getId().equals(product.getId()));
        notifyListener();
    }

    public void decrementProduct(Product product) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.decrementQuantity();
                if (item.getQuantity() == 0) {
                    cartItems.remove(item);
                }
                notifyListener();
                return;
            }
        }
    }

    public void removeProductAt(int position) {
        if (position >= 0 && position < cartItems.size()) {
            cartItems.remove(position);
            notifyListener();
        }
    }

    private void notifyListener() {
        if (listener != null) {
            listener.onCartChanged(getCartCount());
        }
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public int getCartCount() {
        int count = 0;
        for (CartItem item : cartItems) {
            count += item.getQuantity();
        }
        return count;
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void clearCart() {
        cartItems.clear();
        notifyListener();
    }
}
