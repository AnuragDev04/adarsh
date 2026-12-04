package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.Sign;

import java.util.ArrayList;

public class SignAdapter extends RecyclerView.Adapter<SignAdapter.SignViewHolder> {

    private Context context;
    private ArrayList<Sign> signArrayList = new ArrayList<>();

    public SignAdapter(Context context, ArrayList<Sign> signArrayList) {
        this.context = context;
        this.signArrayList = signArrayList;
    }

    @NonNull
    @Override
    public SignAdapter.SignViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {

        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.sign_item_list,viewGroup,false);
        context = viewGroup.getContext();
        return new SignViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SignAdapter.SignViewHolder holder, int i) {

        holder.setIsRecyclable(false);
        final Sign sign = signArrayList.get(i);
//        holder.mTitle.setText(sign.getTitle());
//        holder.mDescription.setText(sign.getDes());
    }

    @Override
    public int getItemCount() {
        return signArrayList.size();
    }

    public class SignViewHolder extends RecyclerView.ViewHolder {

        private View view;
        private TextView mTitle,mDescription;

        public SignViewHolder(@NonNull View itemView) {
            super(itemView);

            view = itemView;

            mTitle = (TextView)view.findViewById(R.id.title);
            mDescription = (TextView)view.findViewById(R.id.des);
        }
    }
}
