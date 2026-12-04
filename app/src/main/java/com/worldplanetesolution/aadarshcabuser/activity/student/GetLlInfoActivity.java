package com.worldplanetesolution.aadarshcabuser.activity.student;


import android.app.ProgressDialog;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.LlDetailsAdapter;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.LlDetailsModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;


public class GetLlInfoActivity extends AppCompatActivity {

    private RecyclerView rv;
    private ArrayList<LlDetailsModel> llDetailsModels = new ArrayList<>();
    private LlDetailsAdapter adapter;
    private TextView name, meddle_name, last_name, regiNo, rto, app_no, lic_no, appl_date, issue_date;
    private String userId="";
    private SQLiteDataHelpers db;
    CardView card;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_get_dl_info);

        Toolbar toolbar = findViewById(R.id.tool_bar1);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Learning Licence Information");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //getSupportActionBar().setDisplayShowHomeEnabled(true);
        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");
        Log.e("UserId",userId);



        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        name = findViewById(R.id.name);
        meddle_name = findViewById(R.id.meddle_name);
        last_name = findViewById(R.id.last_name);
        regiNo = findViewById(R.id.regiNo);
        rto = findViewById(R.id.rto);
        app_no = findViewById(R.id.app_no);
        lic_no = findViewById(R.id.lic_no);
        appl_date = findViewById(R.id.appl_date);
        issue_date = findViewById(R.id.issue_date);
        card=findViewById(R.id.card);


        rv = findViewById(R.id.rv);
        rv.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
        rv.setLayoutManager(manager);
        getDetails();
    }

    private void getDetails() {

        ProgressDialog progressDialog = new ProgressDialog(GetLlInfoActivity.this);
        progressDialog.setMessage("Please Wait..");
        progressDialog.show();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id",userId);
        JSONObject parameters = new JSONObject(hashMap);

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.LL_DETAILS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {

                            progressDialog.dismiss();
                            if(response.getString("success").equalsIgnoreCase("0")){
                                String error=response.getString("Data");
                                Toast.makeText(getApplicationContext(),error,Toast.LENGTH_LONG).show();
                                card.setVisibility(View.GONE);
                            }else {

                                JSONObject object_li = response.getJSONObject("student_detail");

                                regiNo.setText(object_li.getString("registration_no"));
                                name.setText(object_li.getString("first_name"));
                                meddle_name.setText(object_li.getString("middle_name"));
                                last_name.setText(object_li.getString("last_name"));
                                rto.setText(object_li.getString("rto"));
                                app_no.setText(object_li.getString("application_no"));
                                appl_date.setText(object_li.getString("application_date"));
                                lic_no.setText(object_li.getString("learning_lic_no"));
                                issue_date.setText(object_li.getString("date_issue"));


                                JSONArray jsonArray = response.getJSONArray("exam_details");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);
                                    LlDetailsModel detailsModel = new LlDetailsModel(
                                            object.getString("appointment_date"),
                                            object.getString("exam_time"),
                                            object.getString("exam_status"),
                                            object.getString("exam_attempts"),
                                            object.getString("application_date"),
                                            object.getString("receipt_no"),
                                            object.getString("receipt_date"),
                                            object.getString("gov_fees"),
                                            object.getString("retest_fee")
                                    );

                                    llDetailsModels.add(detailsModel);
                                }
                                adapter = new LlDetailsAdapter(llDetailsModels, getApplicationContext());
                                rv.setAdapter(adapter);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        progressDialog.dismiss();
                    }
                }
        );

        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);
    }

}
