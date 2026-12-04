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
import com.worldplanetesolution.aadarshcabuser.model.Schedule;

import java.util.ArrayList;

public class HalfCourseAdapter extends RecyclerView.Adapter<HalfCourseAdapter.HalfViewHolder> {

    private Context mContext;
    private ArrayList<Schedule> mHalfArrayList = new ArrayList<>();

    public HalfCourseAdapter(Context mContext, ArrayList<Schedule> mHalfArrayList) {
        this.mContext = mContext;
        this.mHalfArrayList = mHalfArrayList;
    }

    @NonNull
    @Override
    public HalfCourseAdapter.HalfViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.schedule_item_list, viewGroup, false);
        mContext = viewGroup.getContext();
        return new HalfViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HalfCourseAdapter.HalfViewHolder holder, int i) {

        holder.setIsRecyclable(false);
        final Schedule mSchedule = mHalfArrayList.get(i);

//        holder.mPeriod.setText(mSchedule.getPeriod());
//        holder.mDate.setText(mSchedule.getDate());
      //  holder.mTrainee.setText(mSchedule.getTrainee());
//        holder.mInstructor.setText(mSchedule.getInstructor());

        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                AppCompatActivity activity = (AppCompatActivity) view.getContext();
                Intent intent = new Intent(mContext, ScheduleDetailsFragment.class);
                activity.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount()
    {
        return mHalfArrayList.size();
    }

    public class HalfViewHolder extends RecyclerView.ViewHolder {

        private View view;
        private TextView mPeriod, mDate, mTrainee, mInstructor;

        public HalfViewHolder(@NonNull View itemView) {
            super(itemView);

            view = itemView;

            mPeriod = (TextView) view.findViewById(R.id.period_txt);
            mDate = (TextView) view.findViewById(R.id.date_txt);
         //   mTrainee = (TextView) view.findViewById(R.id.trainee_txt);
            mInstructor = (TextView) view.findViewById(R.id.instructor_txt);
        }
    }
}
