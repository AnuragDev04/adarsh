package com.worldplanetesolution.aadarshcabuser.adapter.instructor;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.ListModel;

import java.util.ArrayList;
import java.util.List;

public class StudentListBatchesAdapter2 extends RecyclerView.Adapter<StudentListBatchesAdapter2.MyViewHolder> {
    Context context;
    private List<ListModel> getDetails;
    private List<ListModel> getDetailsFull;
    OnItemClickListener listener;
    String demo;

    public StudentListBatchesAdapter2(Context context, List<ListModel> getDetails, OnItemClickListener listener) {
        this.context = context;
        this.getDetails = getDetails;
        this.getDetailsFull = new ArrayList<>(getDetails);
        this.listener = listener;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.student_cart, parent, false);
        return new MyViewHolder(view);
    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onBindViewHolder(MyViewHolder holder, final int position) {
        final ListModel getData = getDetails.get(position);

        holder.tvName.setText(getData.getStudent_name());
        holder.tvLoc.setText(getData.getPick_location());
        holder.tvCourseName.setText(getData.getCourse_name());
        holder.tvCourseDay.setText(getData.getCourse_day());
        holder.tvClass.setText(getData.getAttended_classes());
        holder.tvBalAmt.setText(getData.getBal_amt());
        holder.tvBranch.setText(getData.getBranch_name());
        holder.tvTime.setText(getData.getBatch_timing());

        Glide.with(context).
                load(Uri.parse(getData.getStudent_image()))
                .into(holder.ivimgpic);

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
        void onLocClick(ListModel getData, ImageView imageView, String pos);

        void onCallClick(ListModel getData, ImageView imageView, String pos);
        void onStartClick(ListModel getData, Button button, String pos);

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView tvName, tvLoc, tvCourseName, tvCourseDay, tvClass, tvBalAmt,  tvBranch, tvTime;
        CardView cardView;
        Button btnStart, btnEdit, btnDelete;
        ImageView ivLoc, ivCall, ivimgpic;
        // Button btnStatus;
        //ShimmerRibbonView ribbonView1, ribbonView2;


        public MyViewHolder(View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.txt_name);
            ivimgpic = itemView.findViewById(R.id.imgpic);
            ivLoc = itemView.findViewById(R.id.iv_location);
            ivCall = itemView.findViewById(R.id.iv_call);
            tvLoc = itemView.findViewById(R.id.txt_location);
            tvCourseName = itemView.findViewById(R.id.viewcourseName);
            tvCourseDay = itemView.findViewById(R.id.viewcourseDay);
            tvClass = itemView.findViewById(R.id.viewattendedClass);
            tvBalAmt = itemView.findViewById(R.id.viewbal_amt);
            btnStart = itemView.findViewById(R.id.btnstart);
            tvBranch = itemView.findViewById(R.id.viewbranch);
            tvTime = itemView.findViewById(R.id.viewtime);

            itemView.setOnClickListener(this);

        }

        @Override
        public void onClick(View v) {
            switch (v.getId()) {
            }
        }

        public void bind(final ListModel getData, final OnItemClickListener listener, final String s) {
            ivLoc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onLocClick(getData, ivLoc, s);
                }
            });
            ivCall.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onCallClick(getData, ivCall, s);
                }
            });
            btnStart.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onStartClick(getData, btnStart, s);
                }
            });

        }

    }

    public void filter(String query) {
        getDetails.clear();
        if (query.isEmpty()) {
            getDetails.addAll(getDetailsFull);
        } else {
            String lowerCaseQuery = query.toLowerCase();
            for (ListModel student : getDetailsFull) {
                if (matches(student.getStudent_name(), lowerCaseQuery) ||
                    matches(student.getMobile_no(), lowerCaseQuery) ||
                    matches(student.getBranch_name(), lowerCaseQuery) ||
                    matches(student.getBatch_time(), lowerCaseQuery)) {
                    getDetails.add(student);
                }
            }
        }
        notifyDataSetChanged();
    }

    private boolean matches(String value, String query) {
        return value != null && value.toLowerCase().contains(query);
    }

}