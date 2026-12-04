package com.worldplanetesolution.aadarshcabuser.activity.instractor;




import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID1;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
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
import com.google.gson.Gson;
import com.worldplanetesolution.aadarshcabuser.BaseActivity;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.StudentListBatchesAdapter1;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.AllListModel;
import com.worldplanetesolution.aadarshcabuser.model.BatchesStudentListModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class AllStudentsAgainstInstructorActivity extends BaseActivity {
    RecyclerView recyclerView;
    Button buttonAdd;
    SwipeRefreshLayout mSwipeRefreshLayout;
    EditText edSearchview;
    Spinner spinnerSchedule, spinnerRack, spinnerDiscount;
    StudentListBatchesAdapter1 adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_students_against_instructor);


        recyclerView = (RecyclerView) findViewById(R.id.rvData);
        recyclerView.setHasFixedSize(true);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(AllStudentsAgainstInstructorActivity.this);
        recyclerView.setLayoutManager(layoutManager);

        edSearchview = findViewById(R.id.edSearch);
        edSearchview.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (adapter != null) {
                    adapter.filter(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        if (MyApplication.getInstance().isConnectedToNetwork(AllStudentsAgainstInstructorActivity.this)) {
            getAllStudentList();
        } else {
            Toast.makeText(this, "No Network", Toast.LENGTH_SHORT).show();
        }

       /* buttonAdd = findViewById(R.id.add);
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //startActivity(new Intent(ProductManagement.this, AddProduct.class));
                gotoHome2();
            }
        });*/


        ImageView ivBack = (ImageView) findViewById(R.id.back);
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void getAllStudentList() {
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("instructor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID1));
            new NetworkRequestUtil(this).postData(Contract.STUDENT_lIST, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    AllListModel getList = new Gson().fromJson(response.toString(), AllListModel.class);
                    if (getList.getSuccess()==1) {
                        if (getList != null) {
                            showList(getList);
                            //gotoHome();
                            //MyApplication.getInstance().addToSharedPreference(IDD, getList.getResult());

                        } else if (getList == null) {
                            Toast.makeText(AllStudentsAgainstInstructorActivity.this, "No Data", Toast.LENGTH_SHORT).show();
                        }
                    }if (getList.getSuccess() == 0){
                        Toast.makeText(AllStudentsAgainstInstructorActivity.this, "No Data", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onError(VolleyError error) {

                }

            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showList(final AllListModel getList) {
        adapter = new StudentListBatchesAdapter1(getApplicationContext(), getList.getData(), new StudentListBatchesAdapter1.OnItemClickListener() {


        });
        recyclerView.setItemViewCacheSize(100000);
        recyclerView.setAdapter(adapter);


    }








    public void gotoHome() {
        //showProgress(false);
        startActivity(new Intent(AllStudentsAgainstInstructorActivity.this, Inst_StudentActivity1.class));
        finish();
    }





    @Override
    protected String getTag() {
        return "Tag";
    }

    @Override
    protected void onResume() {
        super.onResume();
    }



}


