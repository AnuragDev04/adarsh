package com.worldplanetesolution.aadarshcabuser.activity.student;


import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.UpdateProfile;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.helper.SessionManager;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;

import de.hdodenhof.circleimageview.CircleImageView;

/**
 * A simple {@link Fragment} subclass.
 */
public class StudentProfileActivity extends AppCompatActivity {

    TextView register_id, name, email, Dob, mobile, address,regId,courseName,totalClasses
            ,attendedClasses,balAmount;
    private SessionManager sessionManager;
    Button updateprofile;
    CircleImageView img;
    SQLiteDataHelpers db;
    private  String userId ="";
    Toolbar toolbar;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.student_profile);
//        register_id = findViewById(R.id.register_id);

         toolbar = findViewById(R.id.toolbar);
          setSupportActionBar(toolbar);
          getSupportActionBar().setDisplayHomeAsUpEnabled(true);
          getSupportActionBar().setTitle("Profile");

        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        Dob = findViewById(R.id.Dob);
        mobile = findViewById(R.id.mobile);
        address = findViewById(R.id.address);
        regId=findViewById(R.id.reg_id);
        courseName=findViewById(R.id.courseName);
        totalClasses=findViewById(R.id.totalClasses);
        attendedClasses=findViewById(R.id.attendedClasses);
        balAmount=findViewById(R.id.balAmount);
        updateprofile = findViewById(R.id.updateprofile);
        img = findViewById(R.id.img);


        studentdetails();

        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        updateprofile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(StudentProfileActivity.this, UpdateProfile.class));
                finish();
            }
        });
    }

    private void studentdetails() {

        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.STUDENT_DETAILS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        Log.d("TAGGGG", "onResponse1: " + response);
                        try {
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
                                Log.d("TAGGGG", "onResponse1: " + object);
//                                register_id.setText(object.getString("reg_id"));
                                Dob.setText(object.getString("dob"));
                                name.setText(object.getString("full_name"));
                                email.setText(object.getString("email"));
                                mobile.setText(object.getString("mobile"));
                                address.setText(object.getString("address"));
                                regId.setText(object.getString("reg_id"));
                                courseName.setText(object.getString("course_name"));
                                totalClasses.setText(object.getString("total_classes"));
                                attendedClasses.setText(object.getString("attended_classes"));
                                balAmount.setText(object.getString("bal_amt"));



                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
                                        .thumbnail(0.5f)
                                        .into(img);
                            }
                        }
                        catch (JSONException e) {

                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Log.i("TAG", "onErrorResponse: " + error);
            }
        });
        AppController.getInstance(getApplication()).addToRequest(jsonRequest);
    }

    @Override
    protected void onStart() {
        super.onStart();
        studentdetails();
    }
}
