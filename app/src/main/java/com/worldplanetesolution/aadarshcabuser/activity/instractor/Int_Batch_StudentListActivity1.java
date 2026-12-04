package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.BATCH_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID1;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.VEHICLE_ID;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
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
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.BatchAdapter1;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.StudentListBatchesAdapter;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.StudentListBatchesAdapter1;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.StudentListBatchesAdapter2;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.MakeCalling;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.AllListModel;
import com.worldplanetesolution.aadarshcabuser.model.BatchesStudentListModel;
import com.worldplanetesolution.aadarshcabuser.model.ListModel;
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

public class Int_Batch_StudentListActivity1 extends BaseActivity {
    RecyclerView recyclerView;
    Button buttonAdd;
    SwipeRefreshLayout mSwipeRefreshLayout;
    EditText edSearchview;
    Spinner spinnerSchedule, spinnerRack, spinnerDiscount;
    StudentListBatchesAdapter2 adapter;

    String device_id  = "";
    String vehical_id = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_int_batch_student_list);

        // Receive device_id and vehical_id passed from Inst_StudentActivity1
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            device_id  = extras.getString("device_id", "");
            vehical_id = extras.getString("vehical_id", "");
        }

        recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        //recyclerView.setHasFixedSize(true);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(Int_Batch_StudentListActivity1.this);
        recyclerView.setLayoutManager(layoutManager);

        edSearchview = findViewById(R.id.edSearch);
        edSearchview.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (adapter != null) {
                    adapter.filter(s.toString());
                }
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });

        if (MyApplication.getInstance().isConnectedToNetwork(Int_Batch_StudentListActivity1.this)) {
            getAllStudentListAgainstBatch();
        } else {
            Toast.makeText(this, "No Network", Toast.LENGTH_SHORT).show();
        }

       /* buttonAdd = findViewById(R.id.add);
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //startActivity(new In tent(ProductManagement.this, AddProduct.class));
                gotoHome2();
            }
        });*/


        ImageView ivBack = (ImageView) findViewById(R.id.images);
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    private void getAllStudentListAgainstBatch() {
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("instructor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID1));
            requestJson.put("batch_id", MyApplication.getInstance().getFromSharedPreference(BATCH_ID));
            new NetworkRequestUtil(this).postData(Contract.STUDENT_lIST, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    AllListModel getList = new Gson().fromJson(response.toString(), AllListModel.class);
                    if (getList.getSuccess() == 1) {
                        if (getList != null) {
                            showList(getList);
                            //gotoHome();
                            //MyApplication.getInstance().addToSharedPreference(IDD, getList.getResult());

                        } else if (getList == null) {
                            Toast.makeText(Int_Batch_StudentListActivity1.this, "No Data", Toast.LENGTH_SHORT).show();
                        }
                    } else if (getList.getSuccess()==0) {
                        Toast.makeText(Int_Batch_StudentListActivity1.this, "No Data", Toast.LENGTH_SHORT).show();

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
        adapter = new StudentListBatchesAdapter2(getApplicationContext(), getList.getData(), new StudentListBatchesAdapter2.OnItemClickListener() {


            @Override
            public void onLocClick(ListModel getData, ImageView imageView, String pos) {
                String url = "https://www.google.com/maps/dir/?api=1&destination=" +getData.getLat()+ "," +getData.getLongs()+"&travelmode=driving";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                getApplication().startActivity(intent);
               /* MyApplication.getInstance().addToSharedPreference(USER_ID, getData.getUser_id());
                MyApplication.getInstance().addToSharedPreference(VEHICLE_ID, getData.getId());
                MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID1, getData.getInstructor_id());
                startActivity(new Intent(Int_Batch_StudentListActivity1.this, PolylineActivity.class));*/
            }

            @Override
            public void onCallClick(ListModel getData, ImageView imageView, String pos) {
                String mobile = getData.getMobile_no();
                int permissionCheck = ContextCompat.checkSelfPermission(Int_Batch_StudentListActivity1.this, Manifest.permission.CALL_PHONE);

                if (permissionCheck != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(
                            Int_Batch_StudentListActivity1.this,
                            new String[]{Manifest.permission.CALL_PHONE},
                            Integer.parseInt("123"));
                } else {
                    mobile = getData.getMobile_no();
                    String uri = "tel:" + mobile.trim();
                    Intent intent = new Intent(Intent.ACTION_CALL);
                    intent.setData(Uri.parse(uri));
                    startActivity(intent);
                }
            }

            @Override
            public void onStartClick(ListModel getData, Button button, String pos) {
                MyApplication.getInstance().addToSharedPreference(USER_ID, getData.getUser_id());
                MyApplication.getInstance().addToSharedPreference(VEHICLE_ID, vehical_id);
                MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID1, getData.getInstructor_id());
               MyApplication.getInstance().addToSharedPreference(BATCH_ID, getData.getBatch_id());
                if ( Integer.parseInt(getData.getAttended_classes().toString().trim()) < Integer.parseInt(getData.getCourse_day().toString().trim())) {
//                    Intent intent = new Intent(context, DriverInstActivity.class);
//                    intent.putExtra("user_id", model.getUser_id());
//                    intent.putExtra("vehical_id", model.getVehical_id());
//                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                    context.startActivity(intent);

                    Intent intent = new Intent(getApplicationContext(), PickupStudentActivity1.class);
                    intent.putExtra("user_id", getData.getUser_id());
                    intent.putExtra("vehical_id", vehical_id);
                    intent.putExtra("device_id", device_id);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    getApplicationContext().startActivity(intent);
                }else{
                    Toast.makeText(getApplicationContext(),"Not Class Available ",Toast.LENGTH_SHORT)
                            .show();
                }

            }
        });
        recyclerView.setItemViewCacheSize(100000);
        recyclerView.setAdapter(adapter);


    }

    public void gotoHome() {
        //showProgress(false);
        startActivity(new Intent(Int_Batch_StudentListActivity1.this, InstructorMainActivity.class));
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


