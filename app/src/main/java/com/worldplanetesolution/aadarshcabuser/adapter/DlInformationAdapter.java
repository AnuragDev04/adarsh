package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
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
import com.worldplanetesolution.aadarshcabuser.model.DlInfoModel;


import java.util.ArrayList;


public class DlInformationAdapter extends RecyclerView.Adapter<DlInformationAdapter.Holder> {

    private Context context;
    private ArrayList<DlInfoModel> list = new ArrayList<>();


    public DlInformationAdapter(Context context, ArrayList<DlInfoModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.dl_info_cart, viewGroup, false);
        return new Holder(view);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull Holder holder, int i) {
        final DlInfoModel model = list.get(i);
        holder.dl_info_name.setText(model.getTitle());
       // Picasso.get().load(Uri.parse( model.getImage())).into(holder.dl_info_img);


//        Glide.with(holder.view.getContext()).load(model.getImage())
//                .thumbnail(0.5f)
//                .into(holder.rc_info_img);


//        Glide.with(holder.view.getContext()).
//                load(model.getImage())
//                .into(holder.rc_info_img);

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
        ImageView dl_info_img;
        TextView dl_info_name;
        View view;

        public Holder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            dl_info_img = view.findViewById(R.id.dl_info_img);
            dl_info_name = view.findViewById(R.id.dl_info_name);
        }
    }
}
