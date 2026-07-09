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
import com.example.kstylenest.databinding.FragmentSearchBinding;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SearchFragment extends Fragment {

    private FragmentSearchBinding binding;
    private ProductAdapter adapter;
    private List<Product> searchResults;
    private List<Product> allProducts;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        allProducts = ProductRepository.getInstance().getAllProducts();
        searchResults = new ArrayList<>();
        adapter = new ProductAdapter(searchResults);

        binding.searchResultRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.searchResultRecyclerView.setAdapter(adapter);

        setupSearch();
        setupChips();
    }

    private void setupSearch() {
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                performSearch(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                performSearch(newText);
                return true;
            }
        });
    }

    private void setupChips() {
        binding.trendingChipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (!checkedIds.isEmpty()) {
                Chip chip = group.findViewById(checkedIds.get(0));
                String category = chip.getText().toString();
                binding.searchView.setQuery(category, true);
            }
        });
    }

    private void performSearch(String query) {
        searchResults.clear();
        if (query.isEmpty()) {
            binding.noResultsView.setVisibility(View.GONE);
        } else {
            for (Product product : allProducts) {
                if (product.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) ||
                    product.getCategory().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    searchResults.add(product);
                }
            }
            
            if (searchResults.isEmpty()) {
                binding.noResultsView.setVisibility(View.VISIBLE);
            } else {
                binding.noResultsView.setVisibility(View.GONE);
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
