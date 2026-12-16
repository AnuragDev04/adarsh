package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.worldplanetesolution.aadarshcabuser.R;
import java.util.ArrayList;
import java.util.List;

public final class DiscoverServiceAdapter extends RecyclerView.Adapter<DiscoverServiceAdapter.Holder> {
    public static final class Item {
        final int title, description, icon;
        final boolean blue;
        final Runnable open;

        public Item(int title, int description, int icon, boolean blue, Runnable open) {
            this.title = title;
            this.description = description;
            this.icon = icon;
            this.blue = blue;
            this.open = open;
        }
    }

    private final List<Item> items;

    public DiscoverServiceAdapter(List<Item> items) {
        this.items = new ArrayList<>(items);
    }

    @NonNull @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_discover_service, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Item item = items.get(position);
        Context context = holder.itemView.getContext();
        holder.title.setText(item.title);
        holder.description.setText(item.description);
        holder.itemView.setContentDescription(context.getString(item.title) + ". "
                + context.getString(item.description));
        holder.itemView.setBackgroundResource(item.blue ? R.drawable.discover_blue_tile : R.drawable.discover_red_tile);
        holder.wave.setImageResource(item.blue ? R.drawable.discover_wave_blue : R.drawable.discover_wave_red);
        holder.chip.setBackgroundResource(item.blue ? R.drawable.discover_blue_chip : R.drawable.discover_red_chip);
        holder.icon.setImageResource(item.icon);
        holder.icon.setColorFilter(Color.parseColor(item.blue ? "#0644B8" : "#B20014"));
        holder.itemView.setOnClickListener(v -> item.open.run());
    }

    @Override public int getItemCount() { return items.size(); }

    static final class Holder extends RecyclerView.ViewHolder {
        final TextView title, description;
        final ImageView wave, icon;
        final View chip;

        Holder(View view) {
            super(view);
            title = view.findViewById(R.id.discover_service_title);
            description = view.findViewById(R.id.discover_service_description);
            wave = view.findViewById(R.id.discover_service_wave);
            icon = view.findViewById(R.id.discover_service_icon);
            chip = view.findViewById(R.id.discover_service_chip);
        }
    }
}
