package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.student.StudentProfileActivity;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.helper.SessionManager;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;

public class UpdateInstProfile extends AppCompatActivity {
    Toolbar toolbar;
    Button btn_updateprofile;
    EditText Firstname1, desc1, mobile1, address1;

    private SessionManager sessionManager;
    private String userId = "";
    SQLiteDataHelpers db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_inst_profile);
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
        desc1 = findViewById(R.id.desc);
        mobile1 = findViewById(R.id.mobile1);
        address1 = findViewById(R.id.address1);
        btn_updateprofile = (Button) findViewById(R.id.btn_updateprofile);
        InstructorProfile();

        btn_updateprofile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String firstname = Firstname1.getText().toString();
                String desc = desc1.getText().toString();
                String mobile = mobile1.getText().toString();
                String address = address1.getText().toString();

                HashMap<String, String> hashMap = new HashMap<>();
                hashMap.put("id", userId);
                hashMap.put("trainee_name", firstname);
                hashMap.put("description", desc);
                hashMap.put("contact_no", mobile);
                hashMap.put("address", address);

                JSONObject parameters = new JSONObject(hashMap);
                Log.d("Param","param"+parameters);
                JsonObjectRequest jsonRequest = new JsonObjectRequest(
                        Request.Method.POST, Contract.UPDATE_INSTRUCTOR_API,
                        parameters,
                        new Response.Listener<JSONObject>() {
                            @Override
                            public void onResponse(JSONObject response) {
                                Log.d("TAG", "onResponse: " + response);

                                Toast.makeText(UpdateInstProfile.this, "Profile Updated Successfully", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(UpdateInstProfile.this, InstructorProfile.class);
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

    private void InstructorProfile() {

        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("instructor_id",userId);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.INSTRUCTOR_PROFILE,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        Log.d("TAGGGG", "onResponse: " + response);
                        try {
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
//                                register_id.setText(object.getString("reg_id"));
                                Firstname1.setText(object.getString("name"));
//                                iemail.setText(object.getString("full_name"));
                                mobile1.setText(object.getString("mobile"));
                                desc1.setText(object.getString("description"));
                                address1.setText(object.getString("address"));

                            }
                        }
                        catch (JSONException e) {
                            //progressDialog.dismiss();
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
        InstructorProfile();
    }
}
