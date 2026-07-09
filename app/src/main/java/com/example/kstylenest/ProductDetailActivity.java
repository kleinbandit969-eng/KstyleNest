package com.example.kstylenest;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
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

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // No top padding for the root to allow image to go behind status bar
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }

        // Using IntentCompat to safely retrieve Serializable data across different API levels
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
                // Open CartActivity for immediate checkout
                startActivity(new Intent(this, CartActivity.class));
            }
        });
    }

    private void displayProductDetails() {
        if (product == null) return;

        binding.detailProductName.setText(product.getName());
        binding.detailProductPrice.setText(String.format(Locale.getDefault(), "$%.2f", product.getPrice()));
        binding.detailProductDescription.setText(product.getDescription());
        binding.detailProductCategory.setText(product.getCategory());

        Glide.with(this)
                .load(product.getImageUrl())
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
