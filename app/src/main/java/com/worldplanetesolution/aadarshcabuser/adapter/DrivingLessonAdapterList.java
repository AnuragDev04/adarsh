package com.worldplanetesolution.aadarshcabuser.adapter;

import android.app.Dialog;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.Lesson;

import java.util.ArrayList;
import java.util.List;

public class DrivingLessonAdapterList extends RecyclerView.Adapter<DrivingLessonAdapterList.LessonViewHolder> {

    private List<Lesson> mLessonList = new ArrayList<>();
    private Context mContext;

    public DrivingLessonAdapterList(List<Lesson> mLessonList, Context mContext) {
        this.mLessonList = mLessonList;
        this.mContext = mContext;
    }


    @NonNull
    @Override
    public LessonViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.lesson_list_items, viewGroup, false);

        mContext = viewGroup.getContext();
        return new LessonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LessonViewHolder holder, int i) {
        holder.setIsRecyclable(false);
        Lesson lesson = mLessonList.get(i);
        holder.mLessonName.setText(lesson.getLesson());
        holder.mLessonDescription.setText(lesson.getDesc());
        holder.mDate.setText(lesson.getTimestamp());

        holder.mSendOTP_Request.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(mContext);
                //tell the Dialog to use the dialog.xml as it's layout description
                dialog.setContentView(R.layout.opt_dailog);
                dialog.show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return mLessonList.size();
    }

    public class LessonViewHolder extends RecyclerView.ViewHolder {

        private View mView;
        private TextView mLessonName, mLessonDescription, mDate;
        private Button mSendOTP_Request;


        public LessonViewHolder(@NonNull View itemView) {
            super(itemView);

            mView = itemView;

            mLessonName = (TextView) mView.findViewById(R.id.lesson);
            mLessonDescription = (TextView) mView.findViewById(R.id.description);
            mSendOTP_Request = (Button) mView.findViewById(R.id.otp_request);
            mDate = (TextView) mView.findViewById(R.id.date);


        }

    }
}
