package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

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
import com.worldplanetesolution.aadarshcabuser.activity.student.MyClass;
import com.worldplanetesolution.aadarshcabuser.adapter.FullCourseAdapter;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.GetClasses;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.DividerItemDecoration;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class FullCourseFragment extends Fragment {

    private ArrayList<GetClasses> mFullArrayList = new ArrayList<>();
    private FullCourseAdapter mFullAdapter;
    private RecyclerView mFullRecycler;
    private Button btn, btn_class_attend;

    private SQLiteDataHelpers db;

    private String mUserId;

    public FullCourseFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, final ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_full_course, container, false);

        // Show a back arrow instead of the hamburger menu in the host toolbar.
        if (getActivity() != null) {
            Toolbar toolbar = getActivity().findViewById(R.id.toolbar);
            if (toolbar != null) {
                toolbar.setNavigationIcon(R.drawable.ic_arrow_back_black_24dp);
                toolbar.setNavigationOnClickListener(v -> {
                    if (getActivity() != null) getActivity().onBackPressed();
                });
            }
            if (getActivity() instanceof AppCompatActivity) {
                androidx.appcompat.app.ActionBar ab = ((AppCompatActivity) getActivity()).getSupportActionBar();
                if (ab != null) {
                    ab.setDisplayHomeAsUpEnabled(true);
                }
            }
        }

        db = new SQLiteDataHelpers(getContext());
        HashMap<String, String> user = db.getUserDetails();
        mUserId = user.get("uid");

        mFullRecycler = (RecyclerView) view.findViewById(R.id.full_recycler);
        mFullRecycler.setHasFixedSize(true);
        mFullRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        mFullRecycler.addItemDecoration(new DividerItemDecoration(getContext(), DividerItemDecoration.VERTICAL_LIST, 8));
//        mFullAdapter = new FullCourseAdapter(getContext(), getFullItems());
        mFullRecycler.setAdapter(mFullAdapter);
        GetClasses();

        // btn = view.findViewById(R.id.btn);
        btn_class_attend = view.findViewById(R.id.btn_class_attend);

//        btn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                btn.setText("OTP SEND");
//            }
//        });

        btn_class_attend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getContext(), MyClass.class));
            }
        });

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Restore the hamburger menu in the host toolbar.
        if (getActivity() != null) {
            Toolbar toolbar = getActivity().findViewById(R.id.toolbar);
            androidx.drawerlayout.widget.DrawerLayout drawer = getActivity().findViewById(R.id.adminDrawerlayout);
            if (toolbar != null && drawer != null) {
                ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(getActivity(), drawer, toolbar,
                        R.string.open, R.string.close);
                drawer.addDrawerListener(toggle);
                toggle.syncState();
            }
            if (getActivity() instanceof AppCompatActivity) {
                androidx.appcompat.app.ActionBar ab = ((AppCompatActivity) getActivity()).getSupportActionBar();
                if (ab != null) {
                    ab.setDisplayHomeAsUpEnabled(true);
                }
            }
        }
    }

    public void GetClasses() {

        Map<String, String> params = new HashMap<>();
        params.put("user_id", mUserId);

        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                 Contract.GET_CLASSES,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("SSSS", "onResponse: " + response);
                        try {
                            if (response.getInt("success") == 1) {
                                ManageData(response);
                                getAuthToken();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                }
        );
        AppController.getInstance(getContext()).addToRequest(jsonRequest);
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
                                Preferance.setStringValue(getContext(), "token", jsonObject.getString("token"));
                                Preferance.setStringValue(getContext(), "authenticationkey", jsonObject.getString("authenticationkey"));
                                Log.d("TAG", "onResponse: Token = " + jsonObject.getString("token"));
                                Log.d("TAG", "onResponse: Auth = " + jsonObject.getString("authenticationkey"));
//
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

    private void ManageData(JSONObject response) {
        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                GetClasses optionModels = new GetClasses(
                        object.getString("id"),
                        object.getString("date"),
                        object.getString("distance"),
                        object.getString("instructor")
                );
                mFullArrayList.add(optionModels);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        mFullAdapter = new FullCourseAdapter(getContext(), mFullArrayList);
        mFullRecycler.setAdapter(mFullAdapter);
    }


//    private ArrayList<Schedule> getFullItems() {
//        mFullArrayList.clear();
//
//        Schedule schedule = new Schedule(
//                1,
//                "12/01/19",
//                "Aniket"
//        );
//        mFullArrayList.add(schedule);
//
//        schedule = new Schedule(
//                2,
//                "13/01/19",
//                "Aniket"
//        );
//        mFullArrayList.add(schedule);
//        schedule = new Schedule(
//                3,
//                "14/01/19",
//                "Sneha"
//        );
//        mFullArrayList.add(schedule);
//
//        schedule = new Schedule(
//                4,
//                "15/01/19",
//                "Sneha"
//        );
//        mFullArrayList.add(schedule);
//        schedule = new Schedule(
//                5,
//                "16/01/19",
//                "Sneha"
//        );
//        mFullArrayList.add(schedule);
//        schedule = new Schedule(
//                6,
//                "17/01/19",
//                "Sneha"
//        );
//
//        mFullArrayList.add(schedule);
//        return mFullArrayList;
}
