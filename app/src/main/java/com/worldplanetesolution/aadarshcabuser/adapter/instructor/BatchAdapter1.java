package com.worldplanetesolution.aadarshcabuser.adapter.instructor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.ListModel;

import java.util.List;

public class BatchAdapter1 extends RecyclerView.Adapter<BatchAdapter1.MyViewHolder> {
    Context context;
    private List<ListModel> getDetails;
    OnItemClickListener listener;
    String demo;

    public BatchAdapter1(Context context, List<ListModel> getDetails, OnItemClickListener listener) {
        this.context = context;
        this.getDetails = getDetails;
        this.listener = listener;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.instructor_dashboard_item, parent, false);
        return new MyViewHolder(view);
    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onBindViewHolder(MyViewHolder holder, final int position) {
        final ListModel getData = getDetails.get(position);

        holder.batches.setText(getData.getBatch_name());
        holder.fromtiming.setText(getData.getBatch_time_from());
        holder.totiming.setText(getData.getBatch_time_to());

        if (getData.getBatch_name().equalsIgnoreCase("All Students List")) {
            holder.totxt.setVisibility(View.GONE);


        }

        holder.bind(getData, listener, String.valueOf(position));


    }


    @Override
    public int getItemCount() {
        if (getDetails == null) {
            return 0;
        } else {
            return getDetails.size();
        }
    }


    public interface OnItemClickListener {
        void onItemClick(ListModel getData, ConstraintLayout constraintLayout, String pos);


    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView batches, fromtiming, totiming, totxt;
        ConstraintLayout constraintLayout;
        CardView cardView;
        // Button btnStatus;
        //ShimmerRibbonView ribbonView1, ribbonView2;


        public MyViewHolder(View itemView) {
            super(itemView);

            batches = itemView.findViewById(R.id.batches);
            fromtiming = itemView.findViewById(R.id.fromtiming);
            totiming = itemView.findViewById(R.id.totiming);
            totxt = itemView.findViewById(R.id.totxt);
            constraintLayout = itemView.findViewById(R.id.layout);


            itemView.setOnClickListener(this);

        }

        @Override
        public void onClick(View v) {
            switch (v.getId()) {
            }
        }

        public void bind(final ListModel getData, final OnItemClickListener listener, final String s) {
            constraintLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(getData, constraintLayout, s);
                }
            });

        }

    }


}