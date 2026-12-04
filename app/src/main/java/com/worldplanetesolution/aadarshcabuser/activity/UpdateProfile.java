package com.worldplanetesolution.aadarshcabuser.activity;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.student.StudentProfileActivity;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.helper.SessionManager;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;

public class UpdateProfile extends AppCompatActivity {
    Toolbar toolbar;
    Button btn_updateprofile;
    EditText Firstname1, middlename1, lastname1, email1, mobile1, address1;

    private SessionManager sessionManager;
    private String userId = "";
    SQLiteDataHelpers db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Update Profile");


        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        Firstname1 = findViewById(R.id.Firstname1);
        middlename1 = findViewById(R.id.middlename1);
        lastname1 = findViewById(R.id.lastname1);
        email1 = findViewById(R.id.email1);
        mobile1 = findViewById(R.id.mobile1);
        address1 = findViewById(R.id.address1);
        btn_updateprofile = (Button) findViewById(R.id.btn_updateprofile);
        studentdetails();

        btn_updateprofile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String firstname = Firstname1.getText().toString();
                String middlename = middlename1.getText().toString();
                String lastname = lastname1.getText().toString();
                String email = email1.getText().toString();
                String mobile = mobile1.getText().toString();
                String address = address1.getText().toString();

                HashMap<String, String> hashMap = new HashMap<>();
                hashMap.put("user_id", userId);
                hashMap.put("first_name", firstname);
                hashMap.put("middle_name", middlename);
                hashMap.put("last_name", lastname);
                hashMap.put("email", email);
                hashMap.put("mobile", mobile);
                hashMap.put("address", address);

                JSONObject parameters = new JSONObject(hashMap);
                Log.d("Param","param"+parameters);
                JsonObjectRequest jsonRequest = new JsonObjectRequest(
                        Request.Method.POST, Contract.STUDENT_PROFILE,
                        parameters,
                        new Response.Listener<JSONObject>() {
                            @Override
                            public void onResponse(JSONObject response) {
                                Log.d("TAG", "onResponse: " + response);

                                Toast.makeText(UpdateProfile.this, "Profile Updated Successfully", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(UpdateProfile.this, StudentProfileActivity.class);
                                startActivity(intent);
                                finish();


                            }
                        }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.i("TAG", "onErrorResponse: " + error);
                    }
                });
                AppController.getInstance(getApplication()).addToRequest(jsonRequest);
            }
        });
    }

    private void studentdetails() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        Log.d("YYYY", "studentdetails: "+userId);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST, Contract.STUDENT_DETAILS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("TAGGGG", "onResponse====: " + response);
                        try {
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
                                Firstname1.setText(object.getString("first_name"));
                                middlename1.setText(object.getString("middle_name"));
                                lastname1.setText(object.getString("last_name"));
                                email1.setText(object.getString("email"));
                                mobile1.setText(object.getString("mobile"));
                                address1.setText(object.getString("address"));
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
        AppController.getInstance(getApplication()).addToRequest(jsonRequest);
    }
    @Override
    protected void onStart() {
        super.onStart();
        studentdetails();
    }
}
