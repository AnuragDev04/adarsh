package com.worldplanetesolution.aadarshcabuser.adapter.instructor;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.StudentDetailsModel;

import java.util.ArrayList;

public class StudentDetailsAdapter extends RecyclerView.Adapter<StudentDetailsAdapter.Holder> {
    private Context context;
    private ArrayList<StudentDetailsModel> listBatches = new ArrayList<>();

    public StudentDetailsAdapter(Context context, ArrayList<StudentDetailsModel> listBatches) {
        this.context = context;
        this.listBatches = listBatches;
    }

    @NonNull
    @Override
    public StudentDetailsAdapter.Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.instructor_cardinfo_item, viewGroup, false);
        return new StudentDetailsAdapter.Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int i) {

        final StudentDetailsModel model = listBatches.get(i);
        holder.pick.setText(model.getPick());
         holder.location.setText(model.getLocation());
         holder.timing.setText(model.getTiming());

//        holder.view.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AppCompatActivity activity = (AppCompatActivity) v.getContext();
//                activity.getSupportFragmentManager().beginTransaction()
//                        .replace(R.id.instructor_container, new StudentDetailsFragment())
//                        .commit();
//            }
//        });
    }

    @Override
    public int getItemCount() {
        return listBatches.size();
    }
    public class Holder extends RecyclerView.ViewHolder {
        View view;
        TextView pick, location,timing;

        public Holder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            pick = view.findViewById(R.id.pick);
            location = view.findViewById(R.id.location);
            timing = view.findViewById(R.id.timing);
            //  txt_mobile = view.findViewById(R.id.txt_mobile);
        }
    }
}
