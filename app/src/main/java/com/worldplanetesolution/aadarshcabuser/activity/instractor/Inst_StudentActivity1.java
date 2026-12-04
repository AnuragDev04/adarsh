package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.BATCH_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.worldplanetesolution.aadarshcabuser.BaseActivity;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.BatchAdapter1;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.model.AllListModel;
import com.worldplanetesolution.aadarshcabuser.model.ListModel;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONObject;

public class Inst_StudentActivity1 extends BaseActivity {
    RecyclerView recyclerView;
    Button buttonAdd;
    SwipeRefreshLayout mSwipeRefreshLayout;
    EditText edSearchview;
    Spinner spinnerSchedule, spinnerRack, spinnerDiscount;

    String device_id = "";
    String vehical_id = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inst_student);

        // Receive device_id and vehical_id passed from BatchesFragment
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            device_id  = extras.getString("device_id", "");
            vehical_id = extras.getString("vehical_id", "");
        }

        ImageView imageView = (ImageView) findViewById(R.id.back);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        recyclerView = (RecyclerView) findViewById(R.id.recycler4);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(Inst_StudentActivity1.this);
        recyclerView.setLayoutManager(layoutManager);

        if (MyApplication.getInstance().isConnectedToNetwork(Inst_StudentActivity1.this)) {
            getAllStudentList();
        } else {
            Toast.makeText(this, "No Network", Toast.LENGTH_SHORT).show();
        }
    }

    private void getAllStudentList() {
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("instrctor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID));
            new NetworkRequestUtil(this).postData(Contract.BATCHES, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    AllListModel getList = new Gson().fromJson(response.toString(), AllListModel.class);
                    if (getList.getSuccess()==1) {
                        if (getList != null) {
                            showList(getList);
                            //gotoHome();
                            //MyApplication.getInstance().addToSharedPreference(IDD, getList.getResult());

                        } else if (getList == null) {
                            Toast.makeText(Inst_StudentActivity1.this, "No Data", Toast.LENGTH_SHORT).show();
                        }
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
        final BatchAdapter1 adapter = new BatchAdapter1(getApplicationContext(), getList.getData(), new BatchAdapter1.OnItemClickListener() {

            @Override
            public void onItemClick(ListModel getData, ConstraintLayout constraintLayout, String pos) {
                MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID1, getData.getInstructor_id());
                MyApplication.getInstance().addToSharedPreference(BATCH_ID, getData.getId());
                if (getData.getBatch_name().equalsIgnoreCase("All Students List")) {
                    Intent intent1 = new Intent(Inst_StudentActivity1.this, AllStudentsAgainstInstructorActivity.class);
                    startActivity(intent1);
                } else {
                    Intent intent = new Intent(Inst_StudentActivity1.this, Int_Batch_StudentListActivity1.class);
                    MyApplication.getInstance().addToSharedPreference(BATCH_ID, getData.getId());
                    intent.putExtra("batch", getData.getId());
                    intent.putExtra("device_id", device_id);
                    intent.putExtra("vehical_id", vehical_id);
                    startActivity(intent);
                }
            }
        });
        recyclerView.setItemViewCacheSize(100000);
        recyclerView.setAdapter(adapter);
    }
    public void gotoHome() {
        //showProgress(false);
        startActivity(new Intent(Inst_StudentActivity1.this, InstructorMainActivity.class));
        finish();
    }

    @Override
    protected String getTag() {
        return "Tag";
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (MyApplication.getInstance().isConnectedToNetwork(Inst_StudentActivity1.this)) {
            getAllStudentList();
        }
    }



}


