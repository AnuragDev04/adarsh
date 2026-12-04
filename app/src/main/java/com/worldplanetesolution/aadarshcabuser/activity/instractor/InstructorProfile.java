package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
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
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;

import de.hdodenhof.circleimageview.CircleImageView;

public class InstructorProfile extends AppCompatActivity {
    TextView iname,iemail, imobile, ivehicle_no, iaddresss;
    CircleImageView img;
    Toolbar toolbar1;
    SQLiteDataHelpers db;
    private  String userId ="";
    ProgressDialog progressDialog;
    Button btnUpdate;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.instructor_profile);

        toolbar1 = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(" Instructor Profile");

        toolbar1.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        iname=(TextView)findViewById(R.id.iname);
//        iemail=(TextView)findViewById(R.id.iemail);
        imobile=(TextView)findViewById(R.id.imobile);
        ivehicle_no=(TextView)findViewById(R.id.ivehicle_no);
        iaddresss=(TextView)findViewById(R.id.iaddresss);
        img=(CircleImageView)findViewById(R.id.img);
        btnUpdate = findViewById(R.id.btn_updateprofile);

        InstructorProfile();

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(InstructorProfile.this, UpdateInstProfile.class));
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
                                iname.setText(object.getString("name"));
//                                iemail.setText(object.getString("full_name"));
                                imobile.setText(object.getString("mobile"));
                                ivehicle_no.setText(object.getString("vehicle_no"));
                                iaddresss.setText(object.getString("address"));

                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
                                        .thumbnail(0.5f)
                                        .into(img);
                            }
                        }
                        catch (JSONException e) {
                            progressDialog.dismiss();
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

}

