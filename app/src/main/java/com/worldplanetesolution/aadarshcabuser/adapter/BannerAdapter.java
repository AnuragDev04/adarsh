package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {

    private final Context context;
    private final List<String> imageUrls;
    private final int fallbackImage;

    public BannerAdapter(Context context, List<String> imageUrls) {
        this(context, imageUrls, 0);
    }

    public BannerAdapter(Context context, List<String> imageUrls, int fallbackImage) {
        this.context = context;
        this.fallbackImage = fallbackImage;
        this.imageUrls = imageUrls;
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_banner, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        String url = imageUrls.get(position);
        com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable> request =
                url == null && fallbackImage != 0
                        ? Glide.with(holder.imageView).load(fallbackImage)
                        : Glide.with(holder.imageView).load(url);
        if (fallbackImage != 0) request.placeholder(fallbackImage).error(fallbackImage);
        if (fallbackImage != 0 && url != null) {
            // Announcements can include text near the edges.
            holder.imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            request.fitCenter().into(holder.imageView);
        } else {
            holder.imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            request.centerCrop().into(holder.imageView);
        }
    }

    @Override
    public int getItemCount() {
        return imageUrls.size();
    }

    static class BannerViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.banner_image);
        }
    }
}
