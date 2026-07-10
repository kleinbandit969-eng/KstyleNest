package com.example.kstylenest;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.example.kstylenest.databinding.DialogEditProfileBinding;
import com.example.kstylenest.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private UserManager userManager;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    if (imageUri != null) {
                        userManager.setProfileImage(imageUri.toString());
                        loadProfileImage(imageUri.toString());
                        Toast.makeText(getContext(), "Profile picture updated!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
    );

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        userManager = UserManager.getInstance(requireContext());
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        displayUserData();
        setupClickListeners();
    }

    private void displayUserData() {
        binding.profileName.setText(userManager.getName());
        binding.profileEmail.setText(userManager.getEmail());
        
        String savedImagePath = userManager.getProfileImage();
        if (savedImagePath != null) {
            loadProfileImage(savedImagePath);
        } else {
            binding.profileImage.setImageResource(R.drawable.t1);
        }
    }

    private void loadProfileImage(String path) {
        Glide.with(this)
                .load(path)
                .placeholder(R.drawable.t1)
                .circleCrop()
                .into(binding.profileImage);
    }

    private void setupClickListeners() {
        binding.profileImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            imagePickerLauncher.launch(intent);
        });

        binding.editProfileButton.setOnClickListener(v -> showEditProfileDialog());
            
        binding.myOrdersButton.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), OrdersActivity.class);
            startActivity(intent);
        });

        binding.wishlistButton.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), WishlistActivity.class);
            startActivity(intent);
        });

        binding.addressButton.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), AddressActivity.class);
            startActivity(intent);
        });

        binding.settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), SettingsActivity.class);
            startActivity(intent);
        });

        binding.logoutButton.setOnClickListener(v -> {
            userManager.logout();
            CartManager.getInstance().clearCart();
            Toast.makeText(getContext(), "Logged out successfully", Toast.LENGTH_SHORT).show();
            
            Intent intent = new Intent(requireActivity(), SplashActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    private void showEditProfileDialog() {
        DialogEditProfileBinding dialogBinding = DialogEditProfileBinding.inflate(getLayoutInflater());
        dialogBinding.editName.setText(userManager.getName());
        dialogBinding.editEmail.setText(userManager.getEmail());

        new AlertDialog.Builder(requireContext())
                .setView(dialogBinding.getRoot())
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = dialogBinding.editName.getText().toString().trim();
                    String email = dialogBinding.editEmail.getText().toString().trim();

                    if (name.isEmpty() || email.isEmpty()) {
                        Toast.makeText(getContext(), "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    userManager.updateUser(email, name);
                    displayUserData();
                    Toast.makeText(getContext(), "Profile updated!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
