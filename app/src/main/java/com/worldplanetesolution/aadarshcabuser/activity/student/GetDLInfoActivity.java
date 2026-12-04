package com.worldplanetesolution.aadarshcabuser.activity.student;



import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;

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
import com.google.gson.Gson;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.DLDetailsAdapter;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.DLDetailModel;
import com.worldplanetesolution.aadarshcabuser.model.Data;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.model.SameModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class GetDLInfoActivity extends AppCompatActivity {
    private RecyclerView rv;
    private ArrayList<DLDetailModel> dlDetailsModels = new ArrayList<>();
    private DLDetailsAdapter adapter;
    private TextView tvDl, regiNo, name, middle_name, last_name, rto, app_no, appl_date, lic_no, issue_date;
    public static final String TAG = GetDLInfoActivity.class.getCanonicalName();
    private SQLiteDataHelpers db;
    private String userId = "";
    CardView card;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dl);

        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");
        Log.e("UserId", userId);
        tvDl = findViewById(R.id.dl);


//        Toolbar toolbar = findViewById(R.id.tool_bar2);
//        setSupportActionBar(toolbar);
//        getSupportActionBar().setTitle("Driving Licence Information");
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Toolbar toolbar = findViewById(R.id.tool_bar2);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Driving Licence Information");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);


        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
      /*  name = findViewById(R.id.name);
        middle_name = findViewById(R.id.meddle_name);
        last_name = findViewById(R.id.last_name);
        regiNo = findViewById(R.id.regiNo);
        rto = findViewById(R.id.rto);
        app_no = findViewById(R.id.app_no);
        lic_no = findViewById(R.id.lic_no);
        appl_date = findViewById(R.id.appl_date);
        issue_date = findViewById(R.id.issue_date);
        card=findViewById(R.id.card);
        getDetails();*/

       /* rv = findViewById(R.id.rv1);
        rv.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
        rv.setLayoutManager(manager);*/

        //getDetails();

        detailsSet();
    }

    private void detailsSet() {
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("user_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            new NetworkRequestUtil(this).postData(Contract.DL_DETAILS, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) throws JSONException {
                    SameModel model = new Gson().fromJson(response.toString(), SameModel.class);
                    if (model != null) {
                        if (model.getSuccess() == (0)) {
                            tvDl.setText(model.getData());
                            //Toast.makeText(InstructorLoginActivity.this, loginModel.getData().getId() + "", Toast.LENGTH_SHORT).show();

                        } else {

                            //finish();
                        }
                    }


                }

                //@Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {

        }
    }

    private void getDetails() {
        ProgressDialog progressDialog = new ProgressDialog(GetDLInfoActivity.this);
        progressDialog.setMessage("Please Wait..");
        progressDialog.show();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        JSONObject parameters = new JSONObject(hashMap);

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.DL_DETAILS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        progressDialog.dismiss();

                        Log.d(TAG, "onResponse: " + response);


                        try {
                            Log.d("ajjaj", "onResponse1: " + response.getString("success"));

                            if (response.getString("success").equalsIgnoreCase("0")) {
                                String error = response.getString("Data");
                                Toast.makeText(getApplicationContext(), error, Toast.LENGTH_LONG).show();
                                card.setVisibility(View.GONE);
                            } else {


                                JSONObject object_li = response.getJSONObject("student_detail");


                                regiNo.setText(object_li.getString("registration_no"));
                                name.setText(object_li.getString("first_name"));
                                middle_name.setText(object_li.getString("middle_name"));
                                last_name.setText(object_li.getString("last_name"));
                                rto.setText(object_li.getString("rto"));
                                app_no.setText(object_li.getString("application_no"));
                                appl_date.setText(object_li.getString("application_date"));
                                lic_no.setText(object_li.getString("learning_lic_no"));
                                issue_date.setText(object_li.getString("date_issue"));


                                JSONArray jsonArray = response.getJSONArray("exam_details");
                                Log.d("detail", "onResponse: " + jsonArray);
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);
                                    DLDetailModel detailsModel = new DLDetailModel(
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

                                    dlDetailsModels.add(detailsModel);
                                }

                                adapter = new DLDetailsAdapter(dlDetailsModels, getApplicationContext());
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
                        //Log.i(TAG, "onErrorResponse: " + error.getMessage());
                    }
                }
        );

        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);
    }

}
