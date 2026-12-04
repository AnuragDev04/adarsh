package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.fragment.student.ScheduleDetailsFragment;
import com.worldplanetesolution.aadarshcabuser.model.Schedule;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ShortTermAdapter extends RecyclerView.Adapter<ShortTermAdapter.ShortViewHolder> {

    private Context mContext;
    private ArrayList<Schedule> mArrayList = new ArrayList<>();

    public ShortTermAdapter(Context mContext, ArrayList<Schedule> mArrayList) {
        this.mContext = mContext;
        this.mArrayList = mArrayList;
    }

    @NonNull
    @Override
    public ShortTermAdapter.ShortViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.schedule_item_list, viewGroup, false);
        mContext = viewGroup.getContext();
        return new ShortViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ShortTermAdapter.ShortViewHolder holder, int i) {

        holder.setIsRecyclable(false);
        final Schedule mSchedule = mArrayList.get(i);

//        holder.mPeriod.setText(mSchedule.getPeriod());
        holder.total_class.setText(mSchedule.getNo_of_classess());
        holder.attempt_class.setText(mSchedule.getAttendence_days());
        holder.date_txt.setText(mSchedule.getTodays_date());

        // holder.mTrainee.setText(mSchedule.getTrainee());
        //  holder.mInstructor.setText(mSchedule.getInstructor());
/*
        if (mSchedule.getDate().contains("12/01/19")) {
            holder.mDate.setText(mSchedule.getDate());
            holder.mSendOTP_Request.setEnabled(false);
        } else {
            holder.mDate.setText(mSchedule.getDate());
        }*/

//        holder.mDate.setText(mSchedule.getDate());

        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AppCompatActivity activity = (AppCompatActivity) view.getContext();
                Intent intent = new Intent(mContext, ScheduleDetailsFragment.class);
                activity.startActivity(intent);
            }
        });


        holder.btn_request_otp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               // requestForPick();
                holder.btn_request_otp.setEnabled(false);
            }
        });

//        holder.btn_drop.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                holder.btn_drop.setEnabled(false);
//            }
//        });

       /* holder.mSendOTP_Request.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(mContext);
                //tell the Dialog to use the dialog.xml as it's layout description
                dialog.setContentView(R.layout.opt_dailog);
                dialog.show();

            }
        });*/

    }

    private void requestForPick() {
        Map<String, String> params = new HashMap<>();
        params.put("user_id", "35");
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.OTP_PICKUP_STUDENT,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.i("TAG", "onResponse: " + response);
                    }
                },

                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                    }
                }
        );
        AppController.getInstance(mContext).addToRequest(jsonRequest);
    }

    @Override
    public int getItemCount() {
        return mArrayList.size();
    }

    public class ShortViewHolder extends RecyclerView.ViewHolder {

        private View view;
        private TextView mPeriod, mDate, mTrainee, mInstructor,total_class,attempt_class,date_txt;
        private Button mSendOTP_Request, btn_request_otp, btn_start, btn_stop, btn_drop;

        public ShortViewHolder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            mPeriod = (TextView) view.findViewById(R.id.period_txt);
            mDate = (TextView) view.findViewById(R.id.date_txt);
            //   mTrainee = (TextView)view.findViewById(R.id.trainee_txt);
            mInstructor = (TextView) view.findViewById(R.id.instructor_txt);
            mSendOTP_Request = (Button) view.findViewById(R.id.otp_request);
            btn_request_otp = (Button) view.findViewById(R.id.btn_request_otp);
            total_class=(TextView)view.findViewById(R.id.total_class);
            attempt_class=(TextView)view.findViewById(R.id.attempt_class);
            date_txt=(TextView)view.findViewById(R.id.date_txt);
//            btn_start = (Button) view.findViewById(R.id.btn_start);
//            btn_stop = (Button) view.findViewById(R.id.btn_stop);
//            btn_drop = (Button) view.findViewById(R.id.btn_drop);
        }
    }
}
