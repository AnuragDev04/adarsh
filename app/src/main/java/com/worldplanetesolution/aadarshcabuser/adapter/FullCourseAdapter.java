package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.fragment.student.ScheduleDetailsFragment;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.GetClasses;

import java.util.ArrayList;
import java.util.HashMap;

public class FullCourseAdapter extends RecyclerView.Adapter<FullCourseAdapter.FillViewHolder> {

    private Context mContext;
    private ArrayList<GetClasses> mFullArrayList = new ArrayList<>();
    private SQLiteDataHelpers db;

    public FullCourseAdapter(Context mContext, ArrayList<GetClasses> mFullArrayList) {
        this.mContext = mContext;
        this.mFullArrayList = mFullArrayList;
    }

    @NonNull
    @Override
    public FullCourseAdapter.FillViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.schedule_item_list, viewGroup, false);
        mContext = viewGroup.getContext();
        db = new SQLiteDataHelpers(mContext);
        return new FillViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FullCourseAdapter.FillViewHolder holder, int i) {

        holder.setIsRecyclable(false);
        final GetClasses mSchedule = mFullArrayList.get(i);

        final HashMap<String, String> user = db.getUserDetails();

        holder.mPeriod.setText(String.valueOf(i+1));
        holder.mDate.setText(mSchedule.getDate());
        holder.mTrainee.setText(mSchedule.getInstructor());
//        holder.mInstructor.setText(mSchedule.getInstructor());
        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AppCompatActivity activity = (AppCompatActivity) view.getContext();
                Intent intent = new Intent(mContext, ScheduleDetailsFragment.class);
                intent.putExtra("user_id", user.get("uid"));
                intent.putExtra("class_id", mSchedule.getId());
                intent.putExtra("date", mSchedule.getDate());
                activity.startActivity(intent);

            }
        });

    }

    @Override
    public int getItemCount() {
        return mFullArrayList.size();
    }

    public class FillViewHolder extends RecyclerView.ViewHolder {

        private View view;
        private TextView mPeriod, mDate, mTrainee, mInstructor;

        public FillViewHolder(@NonNull View itemView) {
            super(itemView);

            view = itemView;

            mPeriod = (TextView) view.findViewById(R.id.period_txt);
            mDate = (TextView) view.findViewById(R.id.date_txt);
            mTrainee = (TextView) view.findViewById(R.id.btn_request_otp);
            mInstructor = (TextView) view.findViewById(R.id.instructor_txt);
        }
    }
}
