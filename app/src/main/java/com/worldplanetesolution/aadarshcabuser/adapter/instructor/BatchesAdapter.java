package com.worldplanetesolution.aadarshcabuser.adapter.instructor;

import android.content.Context;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.AllStudentsAgainstInstructorActivity;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.Int_Batch_StudentListActivity;
import com.worldplanetesolution.aadarshcabuser.model.BatchesModel;

import java.util.ArrayList;

public class BatchesAdapter extends RecyclerView.Adapter<BatchesAdapter.Holder> {
    private Context context;
    private ArrayList<BatchesModel> listBatches = new ArrayList<>();

    public BatchesAdapter(Context context, ArrayList<BatchesModel> listBatches) {
        this.context = context;
        this.listBatches = listBatches;
    }

    @NonNull
    @Override
    public BatchesAdapter.Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.instructor_dashboard_item, viewGroup, false);
        return new BatchesAdapter.Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BatchesAdapter.Holder holder, int i) {
        final BatchesModel model = listBatches.get(i);
        holder.batches.setText(model.getBatch_name());
        holder.fromtiming.setText(model.getBatch_time_from());
        holder.totiming.setText(model.getBatch_time_to());

        if (model.getBatch_name().equalsIgnoreCase("All Students List")) {
            holder.totxt.setVisibility(View.GONE);


        }

        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                AppCompatActivity activity = (AppCompatActivity) v.getContext();
//                Fragment fragment = new BatchesStudentListFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("batch", model.getId());
//                fragment.setArguments(bundle);
//                activity.getSupportFragmentManager().beginTransaction()
//                        .replace(R.id.instructor_container, fragment)
//                        .addToBackStack(null)
//                        .commit();

                Intent intent = new Intent(context, Int_Batch_StudentListActivity.class);
                intent.putExtra("batch", model.getId());
                //Toast.makeText(context, model.getId()+"", Toast.LENGTH_SHORT).show();
                intent.putExtra("vehical_id", model.getVehical_id());
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);

                if (model.getBatch_name().equalsIgnoreCase("All Students List")) {
                    Intent intent1 = new Intent(context, AllStudentsAgainstInstructorActivity.class);
                   /* intent.putExtra("batch",model.getId());
                    intent.putExtra("vehical_id",model.getVehical_id());*/
                    intent1.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent1);

                }


            }
        });
    }

    @Override
    public int getItemCount() {
        return listBatches.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        View view;
        TextView batches, fromtiming, totiming, totxt;

        public Holder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            batches = view.findViewById(R.id.batches);
            fromtiming = view.findViewById(R.id.fromtiming);
            totiming = view.findViewById(R.id.totiming);
            totxt = view.findViewById(R.id.totxt);
            //  txt_mobile = view.findViewById(R.id.txt_mobile);


        }
    }
}
