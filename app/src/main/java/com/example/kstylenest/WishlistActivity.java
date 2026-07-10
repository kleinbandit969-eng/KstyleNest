package com.example.kstylenest;

import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.kstylenest.databinding.ActivityWishlistBinding;
import java.util.List;

public class WishlistActivity extends AppCompatActivity {

    private ActivityWishlistBinding binding;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityWishlistBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.wishlistRecyclerView.getParent() instanceof View ? (View) binding.wishlistRecyclerView.getParent() : binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        setupRecyclerView();
    }

    private void setupRecyclerView() {
        List<Product> wishlistItems = WishlistManager.getInstance().getWishlistItems();
        if (wishlistItems.isEmpty()) {
            binding.emptyWishlistView.setVisibility(View.VISIBLE);
            binding.wishlistRecyclerView.setVisibility(View.GONE);
        } else {
            binding.emptyWishlistView.setVisibility(View.GONE);
            binding.wishlistRecyclerView.setVisibility(View.VISIBLE);
            adapter = new ProductAdapter(wishlistItems);
            binding.wishlistRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            binding.wishlistRecyclerView.setAdapter(adapter);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
