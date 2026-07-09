package com.example.kstylenest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.kstylenest.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.editProfileButton.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Edit Profile clicked", Toast.LENGTH_SHORT).show());
            
        binding.myOrdersButton.setOnClickListener(v -> 
            Toast.makeText(getContext(), "My Orders clicked", Toast.LENGTH_SHORT).show());
            
        binding.logoutButton.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Logged out", Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
