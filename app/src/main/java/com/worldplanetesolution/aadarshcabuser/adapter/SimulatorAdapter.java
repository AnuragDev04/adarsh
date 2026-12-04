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

public class SimulatorAdapter extends RecyclerView.Adapter<SimulatorAdapter.SimulatorViewHolder> {

    private Context mContext;
    private ArrayList<Schedule> mSimArrayList = new ArrayList<>();

    public SimulatorAdapter(Context mContext, ArrayList<Schedule> mSimArrayList) {
        this.mContext = mContext;
        this.mSimArrayList = mSimArrayList;
    }

    @NonNull
    @Override
    public SimulatorAdapter.SimulatorViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {

        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.schedule_item_list, viewGroup, false);
        mContext = viewGroup.getContext();
        return new SimulatorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SimulatorAdapter.SimulatorViewHolder holder, int i) {

        holder.setIsRecyclable(false);
        final Schedule mSchedule = mSimArrayList.get(i);
//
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
    public int getItemCount() {
        return mSimArrayList.size();
    }

    public class SimulatorViewHolder extends RecyclerView.ViewHolder {

        private View view;
        private TextView mPeriod, mDate, mTrainee, mInstructor;

        public SimulatorViewHolder(@NonNull View itemView) {
            super(itemView);

            view = itemView;

            mPeriod = (TextView) view.findViewById(R.id.period_txt);
            mDate = (TextView) view.findViewById(R.id.date_txt);
            //   mTrainee = (TextView)view.findViewById(R.id.trainee_txt);
          //  mInstructor = (TextView) view.findViewById(R.id.instructor_txt);
        }
    }
}
