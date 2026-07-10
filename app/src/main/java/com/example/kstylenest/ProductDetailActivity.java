package com.example.kstylenest;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.bumptech.glide.Glide;
import com.example.kstylenest.databinding.ActivityProductDetailBinding;
import java.util.Locale;

public class ProductDetailActivity extends AppCompatActivity {

    private ActivityProductDetailBinding binding;
    private Product product;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityProductDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Adjust for system bars to ensure content and buttons are visible and not obscured
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            
            ViewGroup.MarginLayoutParams lp = (ViewGroup.MarginLayoutParams) binding.toolbar.getLayoutParams();
            lp.topMargin = systemBars.top;
            binding.toolbar.setLayoutParams(lp);
            
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }

        product = IntentCompat.getSerializableExtra(getIntent(), "product", Product.class);

        if (product != null) {
            displayProductDetails();
        } else {
            Toast.makeText(this, "Product details not found", Toast.LENGTH_SHORT).show();
            finish();
        }

        setupButtons();
    }

    private void setupButtons() {
        binding.detailAddToCartButton.setOnClickListener(v -> {
            if (product != null) {
                CartManager.getInstance().addProduct(product);
                Toast.makeText(this, product.getName() + " added to cart!", Toast.LENGTH_SHORT).show();
            }
        });

        binding.detailBuyNowButton.setOnClickListener(v -> {
            if (product != null) {
                CartManager.getInstance().addProduct(product);
                startActivity(new Intent(this, CheckoutActivity.class));
            }
        });

        binding.detailWishlistButton.setOnClickListener(v -> {
            if (product != null) {
                WishlistManager.getInstance().toggleWishlist(product);
                updateWishlistIcon();
                String message = WishlistManager.getInstance().isInWishlist(product) ? "Added to wishlist" : "Removed from wishlist";
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateWishlistIcon() {
        if (product != null) {
            boolean isInWishlist = WishlistManager.getInstance().isInWishlist(product);
            binding.detailWishlistButton.setImageResource(
                isInWishlist ? android.R.drawable.btn_star_big_on : android.R.drawable.btn_star_big_off
            );
        }
    }

    private void displayProductDetails() {
        if (product == null) return;

        binding.collapsingToolbar.setTitle(product.getName());
        binding.detailProductName.setText(product.getName());
        binding.detailProductPrice.setText(String.format(Locale.getDefault(), "Ksh. %,.0f", product.getPrice()));
        binding.detailProductDescription.setText(product.getDescription());
        binding.detailProductCategory.setText(product.getCategory());
        updateWishlistIcon();

        // Robust image loading for both local resources and URLs
        Object imageSource = product.getImageUrl();
        try {
            imageSource = Integer.parseInt(product.getImageUrl());
        } catch (NumberFormatException ignored) {}

        Glide.with(this)
                .load(imageSource)
                .placeholder(R.color.jungle_green_dark)
                .centerCrop()
                .into(binding.detailProductImage);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
