package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.Sign;

import java.util.ArrayList;

public class RTOItemAdapter extends RecyclerView.Adapter<RTOItemAdapter.RtoViewHolder> {

    private Context context;
    private ArrayList<Sign> arrayList = new ArrayList<>();

    public RTOItemAdapter(Context context, ArrayList<Sign> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public RTOItemAdapter.RtoViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {

        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.rto_item_list, viewGroup, false);
        context = viewGroup.getContext();
        return new RtoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RTOItemAdapter.RtoViewHolder holder, int i) {

        holder.setIsRecyclable(false);
        final Sign mSign = arrayList.get(i);
//        holder.mTitle.setText(mSign.getTitle());
//        holder.mDescription.setText(mSign.getDes());
//        holder.mIcon.setImageResource(mSign.getThumbnail());

        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               /* AppCompatActivity activity = (AppCompatActivity) v.getContext();
                activity.getSupportFragmentManager().beginTransaction()
                        .replace(R.id.guest_container, new QuestionBankFragment())
                        .commit();*/

                // Toast.makeText(v.getContext(),String.valueOf(mSign.getId()) , Toast.LENGTH_SHORT).show();
//                switch (mSign.getId()) {
//                    case 1:
//                        AppCompatActivity activity = (AppCompatActivity) v.getContext();
//                        activity.getSupportFragmentManager().beginTransaction()
//                                .replace(R.id.student_container, new QuestionBankFragment())
//                                .commit();
//
//                        break;
//                    default:
//                        context.startActivity(new Intent(context, QuizActivity.class));
//                        break;
//                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class RtoViewHolder extends RecyclerView.ViewHolder {

        private View view;
        private TextView mTitle, mDescription;
        private ImageView mIcon;

        public RtoViewHolder(@NonNull View itemView) {
            super(itemView);


            view = itemView;

            mTitle = (TextView) view.findViewById(R.id.title_txt);
            mDescription = (TextView) view.findViewById(R.id.des_txt);
            mIcon = (ImageView) view.findViewById(R.id.icon);
        }
    }
}
