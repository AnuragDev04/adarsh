package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.TrafficSignAdapter;
import com.worldplanetesolution.aadarshcabuser.model.Traffic_Sign;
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

public class TrafficFragment extends Fragment {

    private Context context;
    private RecyclerView nRecycler;
    private TrafficSignAdapter signAdapter;
    private ArrayList<Traffic_Sign> signArrayList = new ArrayList<>();

    public TrafficFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_traffic, container, false);
        nRecycler = (RecyclerView) view.findViewById(R.id.traffic_sign);
        nRecycler.setHasFixedSize(true);
        nRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        Rto_Sign();
//        signAdapter = new TrafficSignAdapter(getContext(), getTrafficSignList());
//        nRecycler.setAdapter(signAdapter);

        return view;
    }

    public void Rto_Sign() {
        Map<String, String> params = new HashMap<>();
//        params.put("instrctor_id", instrctor_id);
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.RTO_SIGN,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getInt("success" ) == 1) {
                                ManageData(response);
                                //  progressDialog.dismiss();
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

    private void ManageData(JSONObject response) {

        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                Log.d("TrafficSign","tra"+object);
                Traffic_Sign optionModel = new Traffic_Sign(
                        object.getString("title"),
                        object.getString("image")
                );
                signArrayList.add(optionModel);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        signAdapter = new TrafficSignAdapter(getContext(), signArrayList);
        nRecycler.setAdapter(signAdapter);
    }



}
