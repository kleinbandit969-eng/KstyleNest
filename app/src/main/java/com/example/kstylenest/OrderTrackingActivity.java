package com.example.kstylenest;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.kstylenest.databinding.ActivityOrderTrackingBinding;

public class OrderTrackingActivity extends AppCompatActivity {

    private ActivityOrderTrackingBinding binding;
    private String orderId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityOrderTrackingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        orderId = getIntent().getStringExtra("order_id");
        String date = getIntent().getStringExtra("order_date");

        if (orderId != null) {
            binding.trackOrderId.setText("Order #" + (orderId.length() > 12 ? orderId.substring(0, 12) + "..." : orderId));
            binding.trackOrderDate.setText("Placed on " + date);
        }

        // Initial Status
        updateStatusUI("Processing");

        binding.backToHomeBtn.setOnClickListener(v -> finish());
        
        // Simulate a status update for "Functional" tracking
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            updateStatusUI("Shipped");
            NotificationHelper.showOrderNotification(this, "Order Update", 
                    "Your order #" + (orderId != null ? orderId.substring(0, 8) : "...") + " has been shipped!", orderId);
        }, 5000);
    }

    private void updateStatusUI(String status) {
        int gold = ContextCompat.getColor(this, R.color.accent_gold);
        int gray = ContextCompat.getColor(this, R.color.white_alpha_30);

        // Reset all first (using indices/tags or manual reference since XML is static)
        // Step 1: Placed (Always active)
        
        // Step 2: Processing
        if (status.equals("Processing") || status.equals("Shipped") || status.equals("Delivered")) {
            setStepActive(binding.statusGroup.getChildAt(3), binding.statusGroup.getChildAt(4), gold);
        }

        // Step 3: Shipped
        if (status.equals("Shipped") || status.equals("Delivered")) {
            setStepActive(binding.statusGroup.getChildAt(6), binding.statusGroup.getChildAt(7), gold);
        }

        // Step 4: Delivered
        if (status.equals("Delivered")) {
            setStepActive(binding.statusGroup.getChildAt(9), null, gold);
        }
    }

    private void setStepActive(View iconContainer, View line, int color) {
        if (iconContainer instanceof android.widget.LinearLayout) {
            android.widget.LinearLayout layout = (android.widget.LinearLayout) iconContainer;
            ImageView icon = (ImageView) layout.getChildAt(0);
            TextView text = (TextView) layout.getChildAt(1);
            icon.setImageResource(android.R.drawable.checkbox_on_background);
            icon.setColorFilter(color);
            text.setTextColor(ContextCompat.getColor(this, R.color.white));
            text.setTypeface(null, android.graphics.Typeface.BOLD);
        }
        if (line != null) {
            line.setBackgroundColor(color);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
