package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.IDD;

import android.content.Intent;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.BatchesAdapter;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.BatchesModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class Inst_StudentActivity extends AppCompatActivity {

    private RecyclerView recycler4;
    SQLiteDataHelpers db;
    String userId = "";
    public ArrayList<BatchesModel> batchesModels = new ArrayList<>();
    private BatchesAdapter adapter;
    AppCompatImageView images;
    String vehical_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inst_student);
        Intent intent = getIntent();
        vehical_id = intent.getStringExtra("vehical_id");
        images = findViewById(R.id.images);
        images.setColorFilter(Color.argb(255, 255, 255, 255));
        recycler4 = findViewById(R.id.recycler4);
        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");
        //Toast.makeText(getContext(), "ID:" + userId, Toast.LENGTH_SHORT).show();
        InstructorDetails();


        recycler4.setVisibility(View.VISIBLE);
        recycler4.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getApplicationContext(),
                LinearLayoutManager.VERTICAL,
                false);
        recycler4.setLayoutManager(manager);
        Batches();

        images.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

    }

    private void InstructorDetails() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("instructor_id", userId);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.INSTRUCTOR_PROFILE,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("PPPP", "onResponse: " + response);
                        try {
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
//                                iName.setText(object.getString("name"));
//                                iAddress.setText(object.getString("mobile"));
//                                iCar.setText(object.getString("vehicle_no"));
//                                iNum.setText(object.getString("address"));
//
//                                Glide.with(getContext()).load(object.getString("profile_image"))
//                                        .thumbnail(0.5f)
//                                        .into(instImage);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.i("TAG", "onErrorResponse: " + error);
            }
        });
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
    }

    public String Batches() {

        Map<String, String> params = new HashMap<>();
        params.put("instrctor_id", userId);

        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.BATCHES,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("TTTTT","REsponse Bacher = "+response);

                        ManageData(response);

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                }
        );
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
        return "Done";
    }

    private void ManageData(JSONObject response) {
        batchesModels.clear();
        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                BatchesModel optionModel = new BatchesModel(
                        object.getString("batch_name"),
                        object.getString("batch_time_from"),
                        object.getString("batch_time_to"),
                        object.getString("id"),vehical_id
                );
                batchesModels.add(optionModel);
                //MyApplication.getInstance().addToSharedPreference(IDD, optionModel.getId());
            }
        } catch (JSONException e) {
            Toast.makeText(this, "Data not found. Please try again!", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
        adapter = new BatchesAdapter(getApplicationContext(), batchesModels);
        recycler4.setAdapter(adapter);
    }




    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}