package com.example.kstylenest;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.kstylenest.databinding.FragmentCartBinding;
import java.util.Locale;

public class CartFragment extends Fragment implements CartAdapter.OnCartChangedListener {

    private FragmentCartBinding binding;
    private CartAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCartBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupRecyclerView();
        updateUI();

        binding.checkoutButton.setOnClickListener(v -> {
            if (CartManager.getInstance().getCartCount() > 0) {
                // Navigate to CheckoutActivity for payment and credentials
                startActivity(new Intent(requireContext(), CheckoutActivity.class));
            }
        });

        binding.startShoppingButton.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).loadFragment(new HomeFragment());
                // Also update the bottom navigation selection
                ((MainActivity) getActivity()).findViewById(R.id.nav_home).performClick();
            }
        });
    }

    private void setupRecyclerView() {
        adapter = new CartAdapter(CartManager.getInstance().getCartItems(), this);
        binding.cartRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.cartRecyclerView.setAdapter(adapter);
    }

    private void updateUI() {
        int itemCount = CartManager.getInstance().getCartCount();
        if (itemCount == 0) {
            binding.emptyCartView.setVisibility(View.VISIBLE);
            binding.cartRecyclerView.setVisibility(View.GONE);
            binding.bottomBar.setVisibility(View.GONE);
        } else {
            binding.emptyCartView.setVisibility(View.GONE);
            binding.cartRecyclerView.setVisibility(View.VISIBLE);
            binding.bottomBar.setVisibility(View.VISIBLE);
            
            double total = CartManager.getInstance().getTotalPrice();
            binding.totalPriceText.setText(String.format(Locale.getDefault(), "Ksh. %,.0f", total));
        }
    }

    @Override
    public void onCartChanged() {
        updateUI();
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresh UI in case cart was cleared in CheckoutActivity
        updateUI();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
