package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.LlDetailsModel;

import java.util.ArrayList;

public class LlDetailsAdapter extends RecyclerView.Adapter<LlDetailsAdapter.Holder> {

    private ArrayList<LlDetailsModel> list = new ArrayList<>();
    private Context context;

    public LlDetailsAdapter(ArrayList<LlDetailsModel> list, Context context) {
        this.list = list;
        this.context = context;
    }


    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dl_details, viewGroup, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int i) {
        final LlDetailsModel detailsModel = list.get(i);
        holder.application_date.setText(detailsModel.getApplication_date());
        holder.exam_time.setText(detailsModel.getExam_time());
        holder.exam_status.setText(detailsModel.getExam_status());
        holder.exam_attempts.setText(detailsModel.getExam_attempts());
        holder.receipt_no.setText(detailsModel.getReceipt_no());
        holder.gov_fees.setText(detailsModel.getGov_fees());
        holder.retest_fee.setText(detailsModel.getRetest_fee());
        holder.appointment_date.setText(detailsModel.getAppointment_date());
        holder.receipt_date.setText(detailsModel.getReceipt_date());

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class Holder extends RecyclerView.ViewHolder {

        View view;

        TextView appointment_date, exam_time, exam_status, exam_attempts, application_date, receipt_no, receipt_date,
                gov_fees, retest_fee;

        public Holder(@NonNull View itemView) {
            super(itemView);
            view = itemView;

            appointment_date = view.findViewById(R.id.appointment_date);
            exam_time = view.findViewById(R.id.exam_time);
            exam_status = view.findViewById(R.id.exam_status);
            exam_attempts = view.findViewById(R.id.exam_attempts);
            receipt_no = view.findViewById(R.id.receipt_no);
            receipt_date = view.findViewById(R.id.receipt_date);
            gov_fees = view.findViewById(R.id.gov_fees);
            retest_fee = view.findViewById(R.id.retest_fee);
            application_date = view.findViewById(R.id.application_date);
        }
    }
}
