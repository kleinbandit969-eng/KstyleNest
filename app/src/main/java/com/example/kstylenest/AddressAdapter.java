package com.example.kstylenest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.kstylenest.databinding.ItemAddressBinding;
import java.util.List;

public class AddressAdapter extends RecyclerView.Adapter<AddressAdapter.AddressViewHolder> {

    private final List<Address> addresses;
    private final OnAddressClickListener listener;

    public interface OnAddressClickListener {
        void onEditClick(Address address);
    }

    public AddressAdapter(List<Address> addresses, OnAddressClickListener listener) {
        this.addresses = addresses;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AddressViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAddressBinding binding = ItemAddressBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new AddressViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull AddressViewHolder holder, int position) {
        Address address = addresses.get(position);
        holder.binding.addressLabel.setText(address.getLabel());
        holder.binding.addressName.setText(address.getFullName());
        holder.binding.addressDetails.setText(address.getStreet() + ", " + address.getCity());
        holder.binding.addressPhone.setText(address.getPhone());
        
        holder.binding.defaultBadge.setVisibility(address.isDefault() ? View.VISIBLE : View.GONE);

        holder.binding.editAddressButton.setOnClickListener(v -> {
            if (listener != null) listener.onEditClick(address);
        });
    }

    @Override
    public int getItemCount() {
        return addresses.size();
    }

    public static class AddressViewHolder extends RecyclerView.ViewHolder {
        ItemAddressBinding binding;

        public AddressViewHolder(ItemAddressBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
