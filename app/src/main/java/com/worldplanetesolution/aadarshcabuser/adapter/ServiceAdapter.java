package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.student.DocumentUploadActivity;
import com.worldplanetesolution.aadarshcabuser.activity.student.ExamActivity;
import com.worldplanetesolution.aadarshcabuser.activity.student.PaymentMiliActivity;
import com.worldplanetesolution.aadarshcabuser.fragment.student.FeesPaymentFragment;
import com.worldplanetesolution.aadarshcabuser.activity.student.MainActivity;
import com.worldplanetesolution.aadarshcabuser.activity.student.QuizActivity;
import com.worldplanetesolution.aadarshcabuser.fragment.student.FullCourseFragment;
import com.worldplanetesolution.aadarshcabuser.fragment.student.NearestRTOFragment;
import com.worldplanetesolution.aadarshcabuser.fragment.student.QuestionBankFragment;
import com.worldplanetesolution.aadarshcabuser.model.ServiceModel;

import java.util.ArrayList;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.Holder> {
    private Context context;
    private ArrayList<ServiceModel> arrayList = new ArrayList<>();

    public ServiceAdapter(Context context, ArrayList<ServiceModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.driving_seva_service, viewGroup, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int i) {
        final ServiceModel model = arrayList.get(i);
        holder.rc_info_name.setText(model.getS_info_name());
        holder.rc_info_img.setImageResource(model.getS_info_img());
        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (model.getS_info_name().contains("My Classes")) {
                    ((MainActivity) context).getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new FullCourseFragment()).addToBackStack("data").commit();
                    //context.startActivity(new Intent(context, MyClass.class));
                }

                if (model.getS_info_name().contains("Question Bank")) {
                    ((MainActivity) context).getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new QuestionBankFragment()).addToBackStack("data").commit();
                }

                if (model.getS_info_name().contains("Practice")) {
                    context.startActivity(new Intent(context, QuizActivity.class));
                }

                if (model.getS_info_name().contains("Office")) {
                    ((MainActivity) context).getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new NearestRTOFragment()).addToBackStack("data").commit();
                }

                if (model.getS_info_name().contains("Payment")) {
                    context.startActivity(new Intent(context, PaymentMiliActivity.class));
//                    ((MainActivity) context).getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new FeesPaymentFragment()).addToBackStack("data").commit();
                }
                if (model.getS_info_name().contains("Exam")) {
                    context.startActivity(new Intent(context, ExamActivity.class));
                }

            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        ImageView rc_info_img;
        TextView rc_info_name;
        View view;

        public Holder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            rc_info_img = view.findViewById(R.id.rc_info_img);
            rc_info_name = view.findViewById(R.id.rc_info_name);
        }
    }
}