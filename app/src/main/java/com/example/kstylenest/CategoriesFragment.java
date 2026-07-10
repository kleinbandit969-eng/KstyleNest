package com.example.kstylenest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.kstylenest.databinding.FragmentCategoriesBinding;
import java.util.ArrayList;
import java.util.List;

public class CategoriesFragment extends Fragment {

    private FragmentCategoriesBinding binding;
    private boolean isShowingProducts = false;
    private String currentCategoryName = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCategoriesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        showCategoryList();

        // Handle back press within the fragment
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (isShowingProducts) {
                    showCategoryList();
                } else {
                    setEnabled(false);
                    requireActivity().getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

        binding.toolbar.setNavigationOnClickListener(v -> {
            if (isShowingProducts) {
                showCategoryList();
            }
        });
    }

    private void showCategoryList() {
        isShowingProducts = false;
        binding.toolbar.setTitle("Categories");
        binding.toolbar.setNavigationIcon(null);

        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Men", String.valueOf(R.drawable.mt1)));
        categories.add(new Category("Women", String.valueOf(R.drawable.lt1)));
        categories.add(new Category("Kids", String.valueOf(R.drawable.k1)));
        categories.add(new Category("Shoes", String.valueOf(R.drawable.ms2)));

        CategoryAdapter adapter = new CategoryAdapter(categories, category -> {
            showProductsByCategory(category.getName());
        });

        binding.categoriesRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.categoriesRecyclerView.setAdapter(adapter);
    }

    private void showProductsByCategory(String categoryName) {
        isShowingProducts = true;
        currentCategoryName = categoryName;
        binding.toolbar.setTitle(categoryName);
        binding.toolbar.setNavigationIcon(R.drawable.ic_launcher_foreground); // You might want a better back icon here
        // Using a standard material back icon if available, or just set it later. 
        // For now, let's use the default navigation icon which we can style.
        binding.toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material);
        binding.toolbar.setNavigationIconTint(getResources().getColor(R.color.white, null));

        List<Product> filteredProducts = ProductRepository.getInstance().getProductsByCategory(categoryName);
        ProductAdapter adapter = new ProductAdapter(filteredProducts);

        binding.categoriesRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.categoriesRecyclerView.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
