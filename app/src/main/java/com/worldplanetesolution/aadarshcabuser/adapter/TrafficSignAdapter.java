package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.Traffic_Sign;

import java.util.ArrayList;

public class TrafficSignAdapter extends RecyclerView.Adapter<TrafficSignAdapter.TrafficHolder> {

    private Context context;
    private ArrayList<Traffic_Sign> signArrayList = new ArrayList<>();

    public TrafficSignAdapter(Context context, ArrayList<Traffic_Sign> signArrayList) {
        this.context = context;
        this.signArrayList = signArrayList;
    }

    @NonNull
    @Override
    public TrafficSignAdapter.TrafficHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.traffic_sign_item_list, viewGroup, false);
        context = viewGroup.getContext();
        return new TrafficHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrafficSignAdapter.TrafficHolder holder, int i) {
        final Traffic_Sign trafficSign = signArrayList.get(i);
        holder.title.setText(trafficSign.getTitle());
        Glide.with(context).
                load(Uri.parse(trafficSign.getImage()))
                .into(holder.image);
        holder.nSignID.setText("" + (i + 1) + ".");
    }
    @Override
    public int getItemCount() {
        return signArrayList.size();
    }

    public class TrafficHolder extends RecyclerView.ViewHolder {
        private View view;
        private TextView title, nSignID;
        private ImageView image;

        public TrafficHolder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            title = (TextView) view.findViewById(R.id.sign_name);
            image = (ImageView) view.findViewById(R.id.sign_icon);
            nSignID = (TextView) view.findViewById(R.id.number);
        }
    }
}
