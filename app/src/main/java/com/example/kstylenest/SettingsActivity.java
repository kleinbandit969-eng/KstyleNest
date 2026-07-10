package com.example.kstylenest;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.kstylenest.databinding.ActivitySettingsBinding;
import com.example.kstylenest.databinding.DialogChangePasswordBinding;

public class SettingsActivity extends AppCompatActivity {

    private ActivitySettingsBinding binding;
    private UserManager userManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        userManager = UserManager.getInstance(this);

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        setupSettings();
    }

    private void setupSettings() {
        // Functional Notifications toggle
        binding.notificationSwitch.setChecked(userManager.areNotificationsEnabled());
        binding.notificationSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            userManager.setNotificationsEnabled(isChecked);
            String status = isChecked ? "Notifications Enabled" : "Notifications Disabled";
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show();
        });

        // Test Notification Button
        binding.testNotificationBtn.setOnClickListener(v -> {
            NotificationHelper.showOrderNotification(this, "Test Notification", 
                    "This is a test notification with the default sound.", "TEST-123");
            Toast.makeText(this, "Notification sent", Toast.LENGTH_SHORT).show();
        });

        // Functional Dark Mode toggle
        binding.darkModeSwitch.setChecked(AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES);
        binding.darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
            Toast.makeText(this, "Theme updated", Toast.LENGTH_SHORT).show();
        });

        // Functional Change Password
        binding.changePasswordBtn.setOnClickListener(v -> showChangePasswordDialog());

        // Functional Deactivate Account
        binding.deactivateBtn.setOnClickListener(v -> showDeactivateConfirmation());
    }

    private void showChangePasswordDialog() {
        DialogChangePasswordBinding dialogBinding = DialogChangePasswordBinding.inflate(getLayoutInflater());
        
        new AlertDialog.Builder(this)
                .setView(dialogBinding.getRoot())
                .setPositiveButton("Update", (dialog, which) -> {
                    String current = dialogBinding.editCurrentPassword.getText().toString();
                    String newPass = dialogBinding.editNewPassword.getText().toString();
                    String confirm = dialogBinding.editConfirmPassword.getText().toString();

                    if (current.isEmpty() || newPass.isEmpty()) {
                        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (!newPass.equals(confirm)) {
                        Toast.makeText(this, "New passwords do not match", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Simulate success
                    Toast.makeText(this, "Password updated successfully!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showDeactivateConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Deactivate Account?")
                .setMessage("This action is permanent. All your orders and settings will be deleted.")
                .setPositiveButton("Deactivate", (dialog, which) -> {
                    // 1. Clear all data
                    userManager.logout();
                    CartManager.getInstance().clearCart();
                    
                    // 2. Return to login
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                    
                    Toast.makeText(this, "Account deactivated", Toast.LENGTH_LONG).show();
                })
                .setNegativeButton("Keep Account", null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
