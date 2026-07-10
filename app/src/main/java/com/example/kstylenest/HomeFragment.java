package com.example.kstylenest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.kstylenest.databinding.FragmentHomeBinding;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {

    private static final String ARG_CATEGORY = "category";
    private FragmentHomeBinding binding;
    private ProductAdapter adapter;
    private List<Product> allProducts;
    private List<Product> displayedProducts;
    private String currentCategory = "All";
    private String currentQuery = "";

    public static HomeFragment newInstance(String category) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATEGORY, category);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            currentCategory = getArguments().getString(ARG_CATEGORY, "All");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupRecyclerView();
        loadProducts();
        setupSearch();
        setupCategoryFilters();
        
        // Apply initial category if coming from CategoriesFragment
        if (!currentCategory.equals("All")) {
            for (int i = 0; i < binding.categoryChipGroup.getChildCount(); i++) {
                View child = binding.categoryChipGroup.getChildAt(i);
                if (child instanceof Chip) {
                    Chip chip = (Chip) child;
                    if (chip.getText().toString().equalsIgnoreCase(currentCategory)) {
                        chip.setChecked(true);
                        break;
                    }
                }
            }
        }
    }

    private void setupRecyclerView() {
        allProducts = new ArrayList<>();
        displayedProducts = new ArrayList<>();
        adapter = new ProductAdapter(displayedProducts);
        binding.productRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.productRecyclerView.setAdapter(adapter);
    }

    private void setupSearch() {
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                currentQuery = query;
                applyFilters();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                currentQuery = newText;
                applyFilters();
                return true;
            }
        });
    }

    private void setupCategoryFilters() {
        binding.categoryChipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                currentCategory = "All";
            } else {
                int checkedId = checkedIds.get(0);
                Chip chip = group.findViewById(checkedId);
                if (chip != null) {
                    currentCategory = chip.getText().toString();
                }
            }
            applyFilters();
        });
    }

    private void applyFilters() {
        displayedProducts.clear();
        for (Product product : allProducts) {
            boolean matchesCategory = currentCategory.equals("All") || product.getCategory().equalsIgnoreCase(currentCategory);
            boolean matchesSearch = product.getName().toLowerCase(Locale.ROOT).contains(currentQuery.toLowerCase(Locale.ROOT)) ||
                                   product.getDescription().toLowerCase(Locale.ROOT).contains(currentQuery.toLowerCase(Locale.ROOT));
            
            if (matchesCategory && matchesSearch) {
                displayedProducts.add(product);
            }
        }
        adapter.notifyDataSetChanged();
    }

    private void loadProducts() {
        allProducts.clear();
        allProducts.addAll(ProductRepository.getInstance().getAllProducts());
        displayedProducts.clear();
        displayedProducts.addAll(allProducts);
        applyFilters(); // Apply filters in case a category was passed in
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
