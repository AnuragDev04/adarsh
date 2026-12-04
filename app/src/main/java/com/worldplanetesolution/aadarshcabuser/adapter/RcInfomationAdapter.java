package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;

import com.worldplanetesolution.aadarshcabuser.fragment.student.InfomationContainerFragment;
import com.worldplanetesolution.aadarshcabuser.model.RcInfoModel;

import java.util.ArrayList;

public class RcInfomationAdapter extends RecyclerView.Adapter<RcInfomationAdapter.Holder> {

    private Context context;
    private ArrayList<RcInfoModel> list = new ArrayList<>();

    public RcInfomationAdapter(Context context, ArrayList<RcInfoModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.rc_info_cart, viewGroup, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int i) {
        final RcInfoModel model = list.get(i);
        holder.rc_info_name.setText(model.getTitle());
//        Glide.with(holder.view.getContext()).
//                load(model.getImage())
//                .into(holder.rc_info_img);

// Picasso.get().load(Uri.parse( model.getImage())).into(holder.rc_info_img);


        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AppCompatActivity activity = (AppCompatActivity) v.getContext();

                Fragment fragment = new InfomationContainerFragment();
                FragmentManager fragmentManager = activity.getSupportFragmentManager(); // this is basically context of the class
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                Bundle bundle = new Bundle();
                bundle.putString("url", model.getUrl()); //key and value
                bundle.putString("id", model.getId()); //key and value
                bundle.putString("title", model.getTitle()); //key and value

                //set Fragmentclass Arguments
                fragment.setArguments(bundle);
                fragmentTransaction.replace(R.id.student_container, fragment);
                fragmentTransaction.addToBackStack("");
                fragmentTransaction.commit();
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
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
