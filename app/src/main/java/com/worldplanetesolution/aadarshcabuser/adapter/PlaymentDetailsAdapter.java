package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.PlaymentDetailsModel;

import java.util.ArrayList;

public class PlaymentDetailsAdapter extends RecyclerView.Adapter<PlaymentDetailsAdapter.Holder> {

    private Context context;
    private ArrayList<PlaymentDetailsModel> detailsModels = new ArrayList<PlaymentDetailsModel>();

    public PlaymentDetailsAdapter(Context context, ArrayList<PlaymentDetailsModel> detailsModels) {
        this.context = context;
        this.detailsModels = detailsModels;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.payment_details_cart, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {

        final PlaymentDetailsModel playmentList = detailsModels.get(position);
        holder.tvName.setText(playmentList.getName());
        holder.tvPlayment.setText(playmentList.getPlayment());
        holder.tvReceiptNo.setText(playmentList.getReceiptNo());
        holder.tvDate.setText(playmentList.getDate());

    }

    @Override
    public int getItemCount() {
        return detailsModels.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        TextView tvName, tvPlayment, tvReceiptNo, tvDate;
        View view;

        public Holder(View itemView) {
            super(itemView);

            view = itemView;
            tvName = view.findViewById(R.id.tvName);
            tvPlayment = view.findViewById(R.id.tvPlayment);
            tvReceiptNo = view.findViewById(R.id.tvReceiptNo);
            tvDate = view.findViewById(R.id.tvDate);
        }
    }
}

