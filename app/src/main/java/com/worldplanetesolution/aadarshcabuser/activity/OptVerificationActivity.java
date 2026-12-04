package com.worldplanetesolution.aadarshcabuser.activity;

import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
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

public class OptVerificationActivity extends AppCompatActivity {

    public static final String TAG = OptVerificationActivity.class.getCanonicalName();
    String id, otp, mobile;
    private Button codeInputButton;
    private ImageView checkmarkImage;
    private EditText inputCode;
    private TextView numberText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_opt_verification);

        codeInputButton = findViewById(R.id.codeInputButton);
        checkmarkImage = findViewById(R.id.checkmarkImage);
        inputCode = findViewById(R.id.inputCode);
        numberText = findViewById(R.id.numberText);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            id = extras.getString("id");
            otp = extras.getString("otp");
            mobile = extras.getString("mobile");
            numberText.setText(mobile);
        }

        codeInputButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validate_otp(id, otp);
                handle();
            }
        });


    }

    private void handle() {
        Thread timerThread = new Thread() {
            public void run() {
                try {
                    sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {

                    OptVerificationActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            Intent intent = new Intent(OptVerificationActivity.this, SignInActivity.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                            finish();
                        }
                    });

                }
            }
        };
        timerThread.start();

    }


    private void validate_otp(String id, String otp) {
        Log.i(TAG, "registorUser: ");
        Map<String, String> params = new HashMap<>();
        params.put("user_id", id);
        params.put("otp", otp);
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, Contract.verify_otp,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            checkmarkImage.setVisibility(View.VISIBLE);
                            codeInputButton.setVisibility(View.INVISIBLE);
                            inputCode.setVisibility(View.INVISIBLE);
                            Toast.makeText(OptVerificationActivity.this, "" + response.getString("Data"), Toast.LENGTH_LONG).show();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.i(TAG, "onErrorResponse: " + error);
                        Toast.makeText(OptVerificationActivity.this, "" + error, Toast.LENGTH_SHORT).show();
                    }
                });

        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);
    }
}
