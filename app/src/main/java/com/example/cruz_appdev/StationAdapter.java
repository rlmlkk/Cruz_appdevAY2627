package com.example.cruz_appdev;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.cruz_appdev.databinding.ItemStationCardBinding;
import java.util.ArrayList;
import java.util.List;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.StationViewHolder> {

    public interface OnStationClickListener {
        void onStationClick(Workstation station);
    }

    // Enhancement 2: status colors
    private static final int COLOR_READY = Color.parseColor("#4CAF50");        // green
    private static final int COLOR_NEEDS_CHECK = Color.parseColor("#FFA000");  // amber
    private static final int COLOR_ISSUE = Color.parseColor("#F44336");        // red

    private final List<Workstation> items = new ArrayList<>();
    private final OnStationClickListener listener;

    public StationAdapter(OnStationClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Workstation> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemStationCardBinding rowBinding = ItemStationCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new StationViewHolder(rowBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull StationViewHolder holder, int position) {
        Workstation station = items.get(position);
        holder.binding.tvCardStationName.setText(station.getStationCode() + " • " + station.getLabRoom());
        holder.binding.tvCardStatus.setText("Status: " + station.getStatus());
        holder.binding.tvCardNote.setText(station.getIssueNote());

        // Always set a color in every branch, because RecyclerView reuses views.
        String status = station.getStatus();
        if ("Ready".equalsIgnoreCase(status)) {
            holder.binding.tvCardStatus.setTextColor(COLOR_READY);
        } else if ("Needs Check".equalsIgnoreCase(status)) {
            holder.binding.tvCardStatus.setTextColor(COLOR_NEEDS_CHECK);
        } else if ("Issue Logged".equalsIgnoreCase(status)) {
            holder.binding.tvCardStatus.setTextColor(COLOR_ISSUE);
        } else {
            holder.binding.tvCardStatus.setTextColor(holder.defaultStatusColor);
        }

        holder.itemView.setOnClickListener(v -> listener.onStationClick(station));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class StationViewHolder extends RecyclerView.ViewHolder {
        final ItemStationCardBinding binding;
        final int defaultStatusColor;

        StationViewHolder(ItemStationCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
            this.defaultStatusColor = binding.tvCardStatus.getCurrentTextColor();
        }
    }
}