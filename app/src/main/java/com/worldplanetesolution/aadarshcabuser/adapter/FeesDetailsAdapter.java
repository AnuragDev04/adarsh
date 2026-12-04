package com.worldplanetesolution.aadarshcabuser.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.FeesDetailsModel;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import java.util.ArrayList;
import java.util.HashMap;

public class FeesDetailsAdapter extends RecyclerView.Adapter<FeesDetailsAdapter.Holder> {


    private ArrayList<FeesDetailsModel> detailsModels = new ArrayList<>();
    private Context context;
    String receiptNO="";
    private SQLiteDataHelpers db;
    String userId;


    public FeesDetailsAdapter(ArrayList<FeesDetailsModel> detailsModels, Context context) {
        this.detailsModels = detailsModels;
        this.context = context;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fees_detail_item, viewGroup, false);

        db = new SQLiteDataHelpers(view.getContext());

        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");
        Log.d("UserId",userId);
        return new Holder(view);


    }

    @Override
    public void onBindViewHolder(@NonNull FeesDetailsAdapter.Holder holder, int i) {
        final FeesDetailsModel list = detailsModels.get(i);
        holder.collectdata.setText(list.getCollect_date());
        holder.amount.setText(list.getAmount() + " /-");
         receiptNO=list.getReceipt_id();




        holder.btnreceipt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                receiptNO=list.getReceipt_id();
                String url= Contract.URL_RECEIPT+receiptNO+"/"+userId;
                Log.d("resNo","ResNo"+url);
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                browserIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(browserIntent);
            }
        });


    }

    @Override
    public int getItemCount() {
        return detailsModels.size();
    }

    public class Holder extends RecyclerView.ViewHolder {
        View view;
        TextView collectdata, amount;
        Button btnreceipt;
        WebView webView;
        String receiptNO;

        public Holder(@NonNull View itemView) {

            super(itemView);
            view = itemView;
            collectdata = (TextView) view.findViewById(R.id.Date);
            amount = (TextView) view.findViewById(R.id.txtAmount);
            btnreceipt = (Button) view.findViewById(R.id.btnreceipt);
            webView = (WebView) view.findViewById(R.id.webView);

        }
    }
}


