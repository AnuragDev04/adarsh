package com.worldplanetesolution.aadarshcabuser.adapter.instructor;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.DriverInstActivity;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.DriverInstrationActivity;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.PickupStudentActivity;
import com.worldplanetesolution.aadarshcabuser.helper.MakeCalling;
import com.worldplanetesolution.aadarshcabuser.model.BatchesStudentListModel;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class StudentListBatchesAdapter extends RecyclerView.Adapter<StudentListBatchesAdapter.Holder> {
    private Context context;
    private ArrayList<BatchesStudentListModel> listBatches = new ArrayList<>();
    private String path;

    public StudentListBatchesAdapter(Context context, ArrayList<BatchesStudentListModel> listBatches) {
        this.context = context;
        this.listBatches = listBatches;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.student_cart, viewGroup, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int i) {
        final BatchesStudentListModel model = listBatches.get(i);
        holder.txt_name.setText(model.getStudent_name());
        holder.txt_location.setText(model.getPick_location());
        holder.viewcourseName.setText(model.getViewcourseName());
        holder.viewcourseDay.setText(model.getViewcourseDay());
        holder.viewattendedClass.setText(model.getViewattendedClass());
        holder.viewbal_amt.setText(model.getViewbal_amt());

        Glide.with(context).
                load(Uri.parse(model.getStudent_image()))
                .into(holder.imgpic);
        // holder.txt_mobile.setText(model.getStudentMob());

        holder.btnstart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                AppCompatActivity activity = (AppCompatActivity) v.getContext();
//                Intent intent = new Intent(context, DriverInstrationActivity.class);
//                intent.putExtra("user_id",model.getUser_id());
//                intent.putExtra("vehical_id",model.getVehical_id());
//                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                context.startActivity(intent);

                if ( Integer.parseInt(model.getViewattendedClass().toString().trim()) < Integer.parseInt(model.getViewcourseDay().toString().trim())) {
//                    Intent intent = new Intent(context, DriverInstActivity.class);
//                    intent.putExtra("user_id", model.getUser_id());
//                    intent.putExtra("vehical_id", model.getVehical_id());
//                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                    context.startActivity(intent);

                    Intent intent = new Intent(context, PickupStudentActivity.class);
                    intent.putExtra("user_id", model.getUser_id());
                    intent.putExtra("vehical_id", model.getVehical_id());
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }else{
                    Toast.makeText(context,"Not Class Available ",Toast.LENGTH_SHORT)
                            .show();
                 }
            }
        });
        holder.iv_call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MakeCalling.calling(context, model.getMobile_no());
            }
        });

        holder.iv_location.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://www.google.com/maps/dir/?api=1&destination=" +model.getLat()+ "," +model.getLongs()+"&travelmode=driving";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return listBatches.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        View view;
        TextView txt_name, txt_location,viewcourseName,viewcourseDay,viewattendedClass,viewbal_amt;
        CircleImageView imgpic;
        ImageView iv_call,iv_location;
        Button btnstart;

        public Holder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            txt_name = view.findViewById(R.id.txt_name);
            txt_location = view.findViewById(R.id.txt_location);
            imgpic = view.findViewById(R.id.imgpic);
            //  txt_mobile = view.findViewById(R.id.txt_mobile);
            iv_call = view.findViewById(R.id.iv_call);
            viewcourseName=view.findViewById(R.id.viewcourseName);
            viewcourseDay=view.findViewById(R.id.viewcourseDay);
            viewattendedClass=view.findViewById(R.id.viewattendedClass);
            viewbal_amt=view.findViewById(R.id.viewbal_amt);
            btnstart=view.findViewById(R.id.btnstart);
            iv_location = view.findViewById(R.id.iv_location);


        }
    }
}
