package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.CommonFragmentContainer;
import com.worldplanetesolution.aadarshcabuser.activity.student.QuizActivity;
import com.worldplanetesolution.aadarshcabuser.model.CommonStudentModel;

import java.util.ArrayList;

public class CommonStudentAdapter extends RecyclerView.Adapter<CommonStudentAdapter.Holder> {

    private ArrayList<CommonStudentModel> list = new ArrayList<>();
    private Context context;

    public CommonStudentAdapter(Context context, ArrayList<CommonStudentModel> list) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public CommonStudentAdapter.Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.common_student_itemlist, viewGroup, false);
        return new CommonStudentAdapter.Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CommonStudentAdapter.Holder holder, int i) {
        final CommonStudentModel detailsModel = list.get(i);
        holder.imgpic.setImageResource(detailsModel.getImage());
        holder.txt_name.setText(detailsModel.getTitle());
        holder.info.setText(detailsModel.getInfo());

        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (detailsModel.getTitle().contains("Question Bank")) {
                    AppCompatActivity activity = (AppCompatActivity) view.getContext();
                    Intent intent = new Intent(context, CommonFragmentContainer.class);
                    activity.startActivity(intent);
                } else if (detailsModel.getTitle().contains("Practice")) {
                    AppCompatActivity activity = (AppCompatActivity) view.getContext();
                    Intent intent = new Intent(context, QuizActivity.class);
                    activity.startActivity(intent);
                } else if (detailsModel.getTitle().contains("Exam")) {

                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class Holder extends RecyclerView.ViewHolder {

        View view;

        TextView txt_name, info;
        ImageView imgpic;

        public Holder(@NonNull View itemView) {
            super(itemView);
            view = itemView;

            txt_name = view.findViewById(R.id.txt_name);
            info = view.findViewById(R.id.info);
            imgpic = view.findViewById(R.id.imgpic);
        }
    }
}


