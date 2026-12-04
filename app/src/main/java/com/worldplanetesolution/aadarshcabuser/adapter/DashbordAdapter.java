package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.Dashboard;

import java.util.ArrayList;

public class DashbordAdapter extends RecyclerView.Adapter<DashbordAdapter.DashbordHolder> {

    private Context context;
    private ArrayList<Dashboard> arrayList = new ArrayList<>();

    public DashbordAdapter(Context context, ArrayList<Dashboard> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public DashbordAdapter.DashbordHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {

        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_list,viewGroup,false);
        context = viewGroup.getContext();
        return new DashbordHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DashbordAdapter.DashbordHolder holder, int i) {

        holder.setIsRecyclable(false);
        final Dashboard dashboard = arrayList.get(i);
        holder.mIcon.setImageResource(dashboard.getIcon());
        holder.mTitle.setText(dashboard.getTitle());
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class DashbordHolder extends RecyclerView.ViewHolder {

        private View view;
        private ImageView mIcon;
        private TextView mTitle;

        public DashbordHolder(@NonNull View itemView) {
            super(itemView);

            view = itemView;
            mIcon = (ImageView)view.findViewById(R.id.icon);
            mTitle = (TextView)view.findViewById(R.id.title);
        }
    }
}
