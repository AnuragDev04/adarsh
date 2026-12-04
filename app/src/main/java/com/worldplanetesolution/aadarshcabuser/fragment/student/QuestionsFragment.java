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
import android.widget.ProgressBar;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.QuestionAdapter;
import com.worldplanetesolution.aadarshcabuser.model.Sign;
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
public class QuestionsFragment extends Fragment {

    private Context context;
    private ArrayList<Sign> arrayList = new ArrayList<>();
    private QuestionAdapter questionAdapter;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;

    public QuestionsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_questions, container, false);
        progressBar = view.findViewById(R.id.progressBar);
        recyclerView = (RecyclerView) view.findViewById(R.id.que_recycler);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Question_bank();

        return view;
    }

    public void Question_bank() {
        progressBar.setVisibility(View.VISIBLE);


        Map<String, String> params = new HashMap<>();
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.QUESTION_BANK,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getInt("success") == 1) {
                                ManageData(response);
                                progressBar.setVisibility(View.INVISIBLE);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        progressBar.setVisibility(View.INVISIBLE);

                    }
                }
        );
        AppController.getInstance(getContext()).addToRequest(jsonRequest);

    }

    private void ManageData(JSONObject response) {
        arrayList.clear();
        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                Log.d("Question","question"+object);
                Sign optionModel = new Sign(
                        object.getString("question"),
                        object.getString("question_img"),
                        object.getString("answer")
                );
                arrayList.add(optionModel);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        questionAdapter = new QuestionAdapter(getContext(), arrayList);
        recyclerView.setAdapter(questionAdapter);
    }

}
