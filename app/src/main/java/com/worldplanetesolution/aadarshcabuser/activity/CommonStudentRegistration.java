package com.worldplanetesolution.aadarshcabuser.activity;

import android.app.Dialog;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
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
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class CommonStudentRegistration extends AppCompatActivity {
    private Button btn_register;
    private EditText fullname, email, mobileno, address, password;
    public static final String TAG = CommonStudentRegistration.class.getCanonicalName();
    Dialog dialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_student_registration);
        btn_register = (Button) findViewById(R.id.btn_register);
        fullname = (EditText) findViewById(R.id.fullname);
        email = (EditText) findViewById(R.id.email);
        mobileno = (EditText) findViewById(R.id.mobileno);
        address = (EditText) findViewById(R.id.address);
        password = (EditText) findViewById(R.id.password);

        btn_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validation();
            }
        });
    }
    private void validation() {
        if (fullname.getText().toString().isEmpty()) {
            Toast.makeText(this, "Name is Empty", Toast.LENGTH_SHORT).show();
        } else if (email.getText().toString().isEmpty()) {
            Toast.makeText(this, "EmailId is Empty", Toast.LENGTH_SHORT).show();

        } else if (mobileno.getText().toString().isEmpty()) {
            Toast.makeText(this, "Mobile N0 is Empty", Toast.LENGTH_SHORT).show();

        } else if (address.getText().toString().isEmpty()) {
            Toast.makeText(this, "Address is Empty", Toast.LENGTH_SHORT).show();

        } else if (password.getText().toString().isEmpty()) {
            Toast.makeText(this, "Password is Empty", Toast.LENGTH_SHORT).show();
        } else {
            Log.i(TAG, "validation: ");
            registorUser();
        }
    }
    private void registorUser() {
        Log.i(TAG, "registorUser: ");
        Map<String, String> params = new HashMap<>();
        params.put("full_name", fullname.getText().toString());
        params.put("email", email.getText().toString());
        params.put("mobile", mobileno.getText().toString());
        params.put("password", password.getText().toString());
        params.put("address", address.getText().toString());
        JSONObject parameters = new JSONObject(params);

        Log.i(TAG, "registorUser: " +parameters);

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, Contract.General_login,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.i(TAG, "onResponse: " + response);
                        try {
                            if (response.getInt("success") == 1) {
                                JSONObject object = response.getJSONObject("Data");
                                Log.i(TAG, "onResponse: " + object.getString("otp"));

                                Intent intent = new Intent(CommonStudentRegistration.this, OptVerificationActivity.class);
                                intent.putExtra("otp", object.getString("otp"));
                                intent.putExtra("id", object.getString("id"));
                                intent.putExtra("mobile", mobileno.getText().toString());
                                startActivity(intent);

                                Toast.makeText(CommonStudentRegistration.this, "" + object.getString("otp"), Toast.LENGTH_LONG).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.i(TAG, "onErrorResponse: " + error);
                    }
                });

        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);
    }
}
