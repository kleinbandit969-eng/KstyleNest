package com.example.kstylenest;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.kstylenest.databinding.ActivityCheckoutBinding;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {

    private ActivityCheckoutBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityCheckoutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.checkoutRoot, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        updateSummary();
        setupPaymentSelection();
        loadDefaultAddress();

        binding.placeOrderButton.setOnClickListener(v -> validateAndPlaceOrder());
    }

    private void loadDefaultAddress() {
        Address defaultAddress = AddressManager.getInstance(this).getDefaultAddress();
        if (defaultAddress != null) {
            binding.editFullName.setText(defaultAddress.getFullName());
            binding.editAddress.setText(String.format("%s, %s", defaultAddress.getStreet(), defaultAddress.getCity()));
        }
    }

    private void updateSummary() {
        double total = CartManager.getInstance().getTotalPrice();
        binding.subtotalText.setText(String.format(Locale.getDefault(), "Ksh. %,.0f", total));
        binding.totalText.setText(String.format(Locale.getDefault(), "Ksh. %,.0f", total));
    }

    private void setupPaymentSelection() {
        binding.paymentMethodGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioCard) {
                binding.cardDetailsContainer.setVisibility(View.VISIBLE);
                binding.mpesaDetailsContainer.setVisibility(View.GONE);
            } else if (checkedId == R.id.radioMpesa) {
                binding.cardDetailsContainer.setVisibility(View.GONE);
                binding.mpesaDetailsContainer.setVisibility(View.VISIBLE);
            } else {
                binding.cardDetailsContainer.setVisibility(View.GONE);
                binding.mpesaDetailsContainer.setVisibility(View.GONE);
            }
        });
    }

    private void validateAndPlaceOrder() {
        String name = binding.editFullName.getText().toString().trim();
        String address = binding.editAddress.getText().toString().trim();

        if (name.isEmpty() || address.isEmpty()) {
            Toast.makeText(this, "Please fill in shipping details", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = binding.paymentMethodGroup.getCheckedRadioButtonId();
        String method = "";

        if (selectedId == R.id.radioCard) {
            String cardNumber = binding.editCardNumber.getText().toString().trim();
            if (cardNumber.length() < 16) {
                Toast.makeText(this, "Invalid card number", Toast.LENGTH_SHORT).show();
                return;
            }
            method = "Visa/Credit Card";
        } else if (selectedId == R.id.radioMpesa) {
            String phone = binding.editMpesaPhone.getText().toString().trim();
            if (phone.length() < 10) {
                Toast.makeText(this, "Invalid M-Pesa number", Toast.LENGTH_SHORT).show();
                return;
            }
            method = "M-Pesa";
        } else if (selectedId == R.id.radioPaypal) {
            method = "PayPal";
        } else {
            Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save order to repository
        String orderId = "ORD-" + System.currentTimeMillis();
        String date = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(new Date());
        Order order = new Order(orderId, new ArrayList<>(CartManager.getInstance().getCartItems()), 
                CartManager.getInstance().getTotalPrice(), date, "Processing");
        OrderRepository.getInstance().addOrder(order);

        // Show Notification with Sound
        NotificationHelper.showOrderNotification(this, "Order Placed Successfully", 
                "Your order #" + orderId.substring(0, 8) + " is being processed.", orderId);

        Toast.makeText(this, "Order placed successfully using " + method + "!", Toast.LENGTH_LONG).show();
        CartManager.getInstance().clearCart();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
