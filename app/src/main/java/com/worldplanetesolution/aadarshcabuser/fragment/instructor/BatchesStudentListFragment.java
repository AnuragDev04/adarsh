package com.worldplanetesolution.aadarshcabuser.fragment.instructor;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.StudentListBatchesAdapter;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.BatchesStudentListModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class BatchesStudentListFragment extends Fragment {

    private RecyclerView recyclerView;
    private StudentListBatchesAdapter adapter;

    ArrayList<BatchesStudentListModel> listBatches = new ArrayList<>();

    String userId = "";
    String batch_id = "";
    SQLiteDataHelpers db;

    public BatchesStudentListFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_batches, container, false);


        Bundle bundle = getArguments();
        batch_id = bundle.getString("batch");
        //    Log.d("batch", "onCreateView: " + batch_id);

        db = new SQLiteDataHelpers(getContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(manager);
        studentList(userId, batch_id);
        return view;
    }

    public String studentList(String instructor_id, String batch_id) {
        Map<String, String> params = new HashMap<>();
        params.put("instructor_id", instructor_id);
        params.put("batch_id", batch_id);

        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.BASE_URL + Contract.STUDENT_lIST,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        ManageData(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                }
        );
        AppController.getInstance(getContext()).addToRequest(jsonRequest);
        return "Done";
    }

    private void ManageData(JSONObject response) {
        listBatches.clear();
        try {
            Log.i("TAG", "ManageData: " + response);

            //{"success":0,"Data":"Data not found!"}

            String results = response.getString("success");
            if (results.equals("1")) {
                JSONArray jsonArray = response.getJSONArray("Data");

                for (int i = 0; i < jsonArray.length(); i++) {


                    if (jsonArray.length() != 0) {

                        JSONObject object = jsonArray.getJSONObject(i);

                        BatchesStudentListModel optionModel = new BatchesStudentListModel(
                                object.getString("user_id"),
                                object.getString("student_name"),
                                object.getString("student_image"),
                                object.getString("pick_location"),
                                object.getString("mobile_no"),
                                object.getString("course_name"),
                                object.getString("course_day"),
                                object.getString("attended_classes"),
                                object.getString("bal_amt"),
                                "vehical_id",
                                object.getString("lat"),
                                object.getString("long"),
                                0

                        );
                        listBatches.add(optionModel);
                    }

                }
            } else {
                Toast.makeText(getContext(), response.getString("Data"), Toast.LENGTH_LONG).show();


            }


        } catch (JSONException e) {
            e.printStackTrace();
        }
        adapter = new StudentListBatchesAdapter(getContext(), listBatches);
        recyclerView.setAdapter(adapter);
        getAuthToken();

    }

    public void getAuthToken() {
        RequestQueue queue = Volley.newRequestQueue(getContext());


//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Tracking_Api_token_auth,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
//                            dialog.dismiss();
                            JSONObject obj = new JSONObject(response);
                            if (obj.getBoolean("status") == true) {
                                JSONObject jsonObject = obj.getJSONObject("entity");
//                                token=jsonObject.getString("tocken").toString();
//                                Auth = jsonObject.getString("authenticationkey").toString();
                                Preferance.setStringValue(getContext(), "token", jsonObject.getString("tocken"));
                                Preferance.setStringValue(getContext(), "authenticationkey", jsonObject.getString("authenticationkey"));
                                Log.d("TAG", "onResponse: Token = " + jsonObject.getString("tocken"));
                                Log.d("TAG", "onResponse: Auth = " + jsonObject.getString("authenticationkey"));
//                                Toast.makeText(getApplicationContext(), "Login Successfully", Toast.LENGTH_SHORT).show();
//                                if(value == 0) {
//                                    value = 1;
//                                getData1();
//                                }
                            } else {
//                                Toast.makeText(getApplicationContext(), "Invalid Username  or Password", Toast.LENGTH_SHORT).show();
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
//                dialog.dismiss();

                String errorMessage = "";
                if (error instanceof NetworkError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof ServerError) {

                    errorMessage = "The server could not be found. Please try again after some time!!";
                } else if (error instanceof AuthFailureError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof ParseError) {
                    errorMessage = "Parsing error! Please try again after some time!!";
                } else if (error instanceof NoConnectionError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof TimeoutError) {
                    errorMessage = "Connection TimeOut! Please check your internet connection.";
                }
//                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("username", Contract.username);
                params.put("password", Contract.password);
                return params;
            }
        };
        queue.add(stringRequest);
    }
}
