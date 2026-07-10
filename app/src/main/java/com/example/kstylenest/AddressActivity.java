package com.example.kstylenest;

import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.kstylenest.databinding.ActivityAddressBinding;
import com.example.kstylenest.databinding.DialogAddAddressBinding;
import java.util.List;

public class AddressActivity extends AppCompatActivity {

    private ActivityAddressBinding binding;
    private AddressAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddressBinding.inflate(getLayoutInflater());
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

        setupRecyclerView();

        binding.addNewAddressBtn.setOnClickListener(v -> showAddressDialog(null));
    }

    private void setupRecyclerView() {
        List<Address> addresses = AddressManager.getInstance(this).getAddresses();
        adapter = new AddressAdapter(addresses, address -> {
            showAddressDialog(address);
        });
        binding.addressRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.addressRecyclerView.setAdapter(adapter);
    }

    private void showAddressDialog(Address existingAddress) {
        DialogAddAddressBinding dialogBinding = DialogAddAddressBinding.inflate(getLayoutInflater());
        
        if (existingAddress != null) {
            dialogBinding.editLabel.setText(existingAddress.getLabel());
            dialogBinding.editFullName.setText(existingAddress.getFullName());
            dialogBinding.editPhone.setText(existingAddress.getPhone());
            dialogBinding.editStreet.setText(existingAddress.getStreet());
            dialogBinding.editCity.setText(existingAddress.getCity());
            dialogBinding.checkDefault.setChecked(existingAddress.isDefault());
        }

        new AlertDialog.Builder(this)
                .setView(dialogBinding.getRoot())
                .setPositiveButton("Save", (dialog, which) -> {
                    String label = dialogBinding.editLabel.getText().toString().trim();
                    String name = dialogBinding.editFullName.getText().toString().trim();
                    String phone = dialogBinding.editPhone.getText().toString().trim();
                    String street = dialogBinding.editStreet.getText().toString().trim();
                    String city = dialogBinding.editCity.getText().toString().trim();
                    boolean isDefault = dialogBinding.checkDefault.isChecked();

                    if (label.isEmpty() || name.isEmpty() || phone.isEmpty() || street.isEmpty() || city.isEmpty()) {
                        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (existingAddress != null) {
                        AddressManager.getInstance(this).removeAddress(existingAddress.getId());
                    }

                    String id = existingAddress != null ? existingAddress.getId() : String.valueOf(System.currentTimeMillis());
                    Address address = new Address(id, label, name, phone, street, city, isDefault);
                    AddressManager.getInstance(this).addAddress(address);
                    
                    setupRecyclerView();
                    Toast.makeText(this, "Address saved successfully!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
