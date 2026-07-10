package com.example.kstylenest;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.kstylenest.databinding.ItemCartBinding;
import java.util.List;
import java.util.Locale;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private final List<CartItem> cartItems;
    private final OnCartChangedListener listener;

    public interface OnCartChangedListener {
        void onCartChanged();
    }

    public CartAdapter(List<CartItem> cartItems, OnCartChangedListener listener) {
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCartBinding binding = ItemCartBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new CartViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem cartItem = cartItems.get(position);
        Product product = cartItem.getProduct();
        
        holder.binding.cartProductName.setText(product.getName());
        holder.binding.cartProductCategory.setText(product.getCategory());
        holder.binding.cartProductPrice.setText(String.format(Locale.getDefault(), "Ksh. %,.0f", product.getPrice()));
        holder.binding.quantityText.setText(String.valueOf(cartItem.getQuantity()));

        // Check if imageUrl is a resource ID or a URL
        Object imageSource = product.getImageUrl();
        try {
            imageSource = Integer.parseInt(product.getImageUrl());
        } catch (NumberFormatException ignored) {
            // It's a URL string
        }

        Glide.with(holder.itemView.getContext())
                .load(imageSource)
                .placeholder(R.color.jungle_green_dark)
                .into(holder.binding.cartProductImage);

        holder.binding.removeButton.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                CartManager.getInstance().removeProductAt(currentPosition);
                notifyItemRemoved(currentPosition);
                notifyItemRangeChanged(currentPosition, cartItems.size());
                if (listener != null) {
                    listener.onCartChanged();
                }
            }
        });

        holder.binding.plusButton.setOnClickListener(v -> {
            CartManager.getInstance().addProduct(product);
            notifyItemChanged(holder.getAdapterPosition());
            if (listener != null) listener.onCartChanged();
        });

        holder.binding.minusButton.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                CartManager.getInstance().decrementProduct(product);
                // Check if the item was removed or just decremented
                if (currentPosition < cartItems.size() && cartItems.get(currentPosition).getProduct().getId().equals(product.getId())) {
                    notifyItemChanged(currentPosition);
                } else {
                    notifyItemRemoved(currentPosition);
                    notifyItemRangeChanged(currentPosition, cartItems.size());
                }
                if (listener != null) listener.onCartChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        ItemCartBinding binding;

        public CartViewHolder(ItemCartBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
