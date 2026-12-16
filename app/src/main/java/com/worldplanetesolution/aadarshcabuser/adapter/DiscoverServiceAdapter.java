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
import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import java.util.ArrayList;
import java.util.List;

public final class DiscoverServiceAdapter extends RecyclerView.Adapter<DiscoverServiceAdapter.Holder> {
    private static final int SINGLE = 0;
    private static final int MOSAIC = 1;
    private static final int RED = Color.rgb(178, 0, 20);
    private static final int BLUE = Color.rgb(6, 68, 184);

    public static final class Item {
        final String title, description, iconUrl;
        final int fallbackIcon;
        final Runnable open;

        public Item(String title, String description, String iconUrl, int fallbackIcon, Runnable open) {
            this.title = title;
            this.description = description;
            this.iconUrl = iconUrl;
            this.fallbackIcon = fallbackIcon;
            this.open = open;
        }

        public Item(Context context, int title, int description, int icon, Runnable open) {
            this(context.getString(title), context.getString(description), null, icon, open);
        }
    }

    private final List<Item> services = new ArrayList<>();

    public void submitServices(List<Item> items) {
        services.clear();
        services.addAll(items);
        notifyDataSetChanged();
    }

    @NonNull @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layout = viewType == MOSAIC ? R.layout.item_discover_service_mosaic : R.layout.item_discover_service;
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(layout, parent, false),
                viewType == MOSAIC);
    }

    @Override
    public int getItemViewType(int position) {
        return services.size() >= 3 && position == 0 ? MOSAIC : SINGLE;
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        if (holder.topCard != null && holder.bottomCard != null) {
            bind(holder.firstCard, services.get(0), false);
            bind(holder.topCard, services.get(1), true);
            bind(holder.bottomCard, services.get(2), true);
        } else {
            int index = services.size() >= 3 ? position + 2 : position;
            bind(holder.firstCard, services.get(index), index < 3 ? index != 0 : (index - 3) % 2 != 0);
        }
    }

    private void bind(Card card, Item item, boolean blue) {
        String description = item.description == null ? "" : item.description.trim();
        card.title.setText(item.title);
        card.description.setText(description);
        card.description.setVisibility(description.isEmpty() ? View.GONE : View.VISIBLE);
        card.root.setContentDescription(description.isEmpty() ? item.title : item.title + ". " + description);
        card.root.setBackgroundResource(blue ? R.drawable.discover_blue_tile : R.drawable.discover_red_tile);
        card.wave.setImageResource(blue ? R.drawable.discover_wave_blue : R.drawable.discover_wave_red);
        card.chip.setBackgroundResource(blue ? R.drawable.discover_blue_chip : R.drawable.discover_red_chip);
        int icon = item.fallbackIcon != 0 ? item.fallbackIcon : R.drawable.discover_school;
        Glide.with(card.icon).clear(card.icon);
        if (item.iconUrl != null && item.iconUrl.startsWith("https://")) {
            card.icon.clearColorFilter();
            Glide.with(card.icon).load(item.iconUrl).placeholder(icon).error(icon).fitCenter().into(card.icon);
        } else {
            card.icon.setImageResource(icon);
            card.icon.setColorFilter(blue ? BLUE : RED);
        }
        card.root.setOnClickListener(item.open == null ? null : v -> item.open.run());
        card.root.setClickable(item.open != null);
    }

    @Override
    public int getItemCount() {
        return services.size() >= 3 ? services.size() - 2 : services.size();
    }

    static final class Holder extends RecyclerView.ViewHolder {
        final Card firstCard, topCard, bottomCard;

        Holder(View view, boolean mosaic) {
            super(view);
            if (mosaic) {
                firstCard = new Card(view.findViewById(R.id.discover_service_featured));
                resizeIcon(firstCard.chip, 39);
                resizeIcon(firstCard.icon, 25);
                firstCard.title.setTextSize(15);
                topCard = new Card(view.findViewById(R.id.discover_service_top));
                bottomCard = new Card(view.findViewById(R.id.discover_service_bottom));
            } else {
                firstCard = new Card(view);
                topCard = null;
                bottomCard = null;
            }
        }
    }

    private static void resizeIcon(View view, int dp) {
        int size = Math.round(dp * view.getResources().getDisplayMetrics().density);
        ViewGroup.LayoutParams params = view.getLayoutParams();
        params.width = size;
        params.height = size;
        view.setLayoutParams(params);
    }

    private static final class Card {
        final View root, chip;
        final TextView title, description;
        final ImageView wave, icon;

        Card(View root) {
            this.root = root;
            title = root.findViewById(R.id.discover_service_title);
            description = root.findViewById(R.id.discover_service_description);
            wave = root.findViewById(R.id.discover_service_wave);
            icon = root.findViewById(R.id.discover_service_icon);
            chip = root.findViewById(R.id.discover_service_chip);
        }
    }
}
