package com.worldplanetesolution.aadarshcabuser.model;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.ItemClickListener;
import com.worldplanetesolution.aadarshcabuser.R;

import java.util.List;

public class DocumentAdapter extends RecyclerView.Adapter<DocumentAdapter.RecycleViewModel> {

    private List<Document_ListModel> document_listModels;
    private Context context;

    private ItemClickListener clickListener;

    //declare interface
    private OnItemClicked onClick;

    //make interface like this
    public interface OnItemClicked {
        void onItemClick(int position);
    }

    public DocumentAdapter(List<Document_ListModel> document_listModels, Context context,ItemClickListener itemClickListener) {
        this.document_listModels = document_listModels;
        this.context = context;
        this.clickListener = itemClickListener;
    }

    @NonNull
    @Override
    public RecycleViewModel onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.document_layout,viewGroup,false);
        return new RecycleViewModel(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecycleViewModel recycleViewModel, int i) {
        Document_ListModel document_listModel = document_listModels.get(i);
        recycleViewModel.courseTV.setText(document_listModel.getImg_name());
        Glide.with(context).load(document_listModel.getImage())
                .thumbnail(0.5f)
                .into(recycleViewModel.courseIV);

//        recycleViewModel.courseIV.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                onClick.onItemClick(i);
//            }
//        });
    }

    public void setClickListener(ItemClickListener clickListener) {
        this.clickListener = clickListener;
    }

    @Override
    public int getItemCount() {
        return document_listModels.size();
    }

    public void setOnClick(OnItemClicked onClick){
        this.onClick=onClick;
    }

    public class RecycleViewModel extends RecyclerView.ViewHolder implements View.OnClickListener{
        private TextView courseTV;

        private ImageView courseIV;

        public RecycleViewModel(@NonNull View itemView) {
            super(itemView);
            courseTV = itemView.findViewById(R.id.idTVCourse);
            courseIV = itemView.findViewById(R.id.idIVcourseIV);

            itemView.setTag(itemView);
            itemView.setOnClickListener(this);

//            itemView.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    onClick.onItemClick(getAdapterPosition());
//                }
//            });
        }

        @Override
        public void onClick(View v) {
            Log.d("TAG", "onClick: Adapter "+getAdapterPosition());
//            if (clickListener != null)
                clickListener.onClick(v, getAdapterPosition());
        }
    }
}
