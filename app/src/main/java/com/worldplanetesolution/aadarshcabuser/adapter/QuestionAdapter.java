package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.model.Sign;

import java.util.ArrayList;

public class QuestionAdapter extends RecyclerView.Adapter<QuestionAdapter.QuestionHolder> {

    private Context context;
    private ArrayList<Sign> arrayList = new ArrayList<>();

    public QuestionAdapter(Context context, ArrayList<Sign> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public QuestionAdapter.QuestionHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.question_item_list, viewGroup, false);
        context = viewGroup.getContext();
        return new QuestionHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuestionAdapter.QuestionHolder holder, int i) {
        final Sign nSign = arrayList.get(i);
        holder.setIsRecyclable(false);
        holder.nQue.setText("" + (i + 1) + "." + nSign.getQuestion());
        holder.nAns.setText("A. " + nSign.getAnswer());
//        holder.no.setText("" + (i + 1) + ".");

        if (nSign.getImage().contains("http")) {
            holder.question_img.setVisibility(nSign.getImage() == null ? View.GONE : View.VISIBLE);
            Glide.with(context).
                    load(nSign.getImage())
                    .into(holder.question_img);
        }

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class QuestionHolder extends RecyclerView.ViewHolder {
        private View view;
        private TextView nQue, nAns, no;
        ImageView question_img;

        public QuestionHolder(@NonNull View itemView) {
            super(itemView);
            view = itemView;
            nQue = (TextView) view.findViewById(R.id.question_txt);
            nAns = (TextView) view.findViewById(R.id.ans_txt);
//            no = (TextView) view.findViewById(R.id.no);
            question_img = (ImageView) view.findViewById(R.id.question_img);


        }
    }
}
