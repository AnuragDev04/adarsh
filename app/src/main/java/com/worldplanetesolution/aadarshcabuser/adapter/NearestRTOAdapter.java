package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.NearestRTOModel;

import java.util.ArrayList;

public class NearestRTOAdapter extends RecyclerView.Adapter<NearestRTOAdapter.MyRTO> {

    private ArrayList<NearestRTOModel> models = new ArrayList<>();
    private Context context;
    private int row_index = -1;

    public NearestRTOAdapter(ArrayList<NearestRTOModel> models, Context context) {
        this.models = models;
        this.context = context;
    }

    @NonNull
    @Override
    public MyRTO onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.car_list, viewGroup, false);
        return new MyRTO(view);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull final MyRTO myRTO, final int i) {
        final NearestRTOModel list = models.get(i);
        myRTO.iv.setImageResource(R.drawable.ic_office_worker);
        myRTO.tv.setText(list.getLocation());
        myRTO.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                row_index = i;
                notifyDataSetChanged();
            }
        });

        if (row_index == i) {
            myRTO.view.setBackgroundResource(R.drawable.recycler_background);
            myRTO.view.setElevation(4);
        } else {
            myRTO.view.setBackgroundColor(Color.TRANSPARENT);
        }
    }

    @Override
    public int getItemCount() {
        return models.size();
    }

    public class MyRTO extends RecyclerView.ViewHolder {
        ImageView iv;
        View view;
        TextView tv;

        public MyRTO(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            iv = view.findViewById(R.id.iv);
            tv = view.findViewById(R.id.tv);
        }
    }
}
