package com.example.kstylenest;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.kstylenest.databinding.ItemProductBinding;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private List<Product> productList;

    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemProductBinding binding = ItemProductBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ProductViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.binding.productName.setText(product.getName());
        holder.binding.productPrice.setText(String.format(Locale.getDefault(), "Ksh. %,.0f", product.getPrice()));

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
                .into(holder.binding.productImage);

        // Wishlist Toggle
        updateWishlistIcon(holder, product);
        holder.binding.wishlistButton.setOnClickListener(v -> {
            WishlistManager.getInstance().toggleWishlist(product);
            updateWishlistIcon(holder, product);
            String message = WishlistManager.getInstance().isInWishlist(product) ? "Added to wishlist" : "Removed from wishlist";
            Toast.makeText(v.getContext(), message, Toast.LENGTH_SHORT).show();
        });

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ProductDetailActivity.class);
            intent.putExtra("product", product);
            v.getContext().startActivity(intent);
        });

        holder.binding.addToCartButton.setOnClickListener(v -> {
            CartManager.getInstance().addProduct(product);
            Toast.makeText(v.getContext(), product.getName() + " added to cart!", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateWishlistIcon(ProductViewHolder holder, Product product) {
        boolean isInWishlist = WishlistManager.getInstance().isInWishlist(product);
        holder.binding.wishlistButton.setImageResource(
            isInWishlist ? android.R.drawable.btn_star_big_on : android.R.drawable.btn_star_big_off
        );
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        ItemProductBinding binding;

        public ProductViewHolder(ItemProductBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
