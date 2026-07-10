package com.example.kstylenest;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.kstylenest.databinding.ItemOrderBinding;
import java.util.List;
import java.util.Locale;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private final List<Order> orders;

    public OrderAdapter(List<Order> orders) {
        this.orders = orders;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemOrderBinding binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new OrderViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);
        holder.binding.orderIdText.setText("Order #" + order.getOrderId().substring(0, Math.min(order.getOrderId().length(), 12)) + "...");
        holder.binding.orderStatusText.setText(order.getStatus());
        holder.binding.orderDateText.setText(order.getDate());
        holder.binding.orderItemsText.setText(order.getItems().size() + " items");
        holder.binding.orderTotalText.setText(String.format(Locale.getDefault(), "Ksh. %,.0f", order.getTotalAmount()));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), OrderTrackingActivity.class);
            intent.putExtra("order_id", order.getOrderId());
            intent.putExtra("order_date", order.getDate());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        ItemOrderBinding binding;

        public OrderViewHolder(ItemOrderBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
