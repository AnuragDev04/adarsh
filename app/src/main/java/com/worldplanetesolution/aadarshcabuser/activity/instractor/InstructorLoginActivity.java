package com.worldplanetesolution.aadarshcabuser.activity.instractor;



import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID;

import android.app.ProgressDialog;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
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
import com.google.gson.Gson;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.InstructorForgotPasswordActivity;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.Data;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class InstructorLoginActivity extends AppCompatActivity {
    EditText email1, password1;
    private Button mInstButton;
    TextView instructor_forgotpass;
    private boolean isLogedIn = false;
    String id = "";
    private SQLiteDataHelpers db;
    ImageView showImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instructor_login);
        // sessionManager = new SessionManager(StudentLoginActivity.this);
        db = new SQLiteDataHelpers(InstructorLoginActivity.this);

        email1 = findViewById(R.id.email1);
        password1 = findViewById(R.id.password1);
        instructor_forgotpass = findViewById(R.id.instructor_forgotpass);
        mInstButton = (Button) findViewById(R.id.inst_login);
        showImage = findViewById(R.id.showpassimage);


        showImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (view.getId() == R.id.showpassimage) {
                    if (password1.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                        //Show Password
                        password1.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    } else {
                        //Hide Password
                        password1.setTransformationMethod(PasswordTransformationMethod.getInstance());

                    }
                }
            }
        });


        instructor_forgotpass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(InstructorLoginActivity.this, InstructorForgotPasswordActivity.class));
                finish();
            }
        });

        mInstButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validation();
            }
        });
    }

    private void validation() {
        if (email1.getText().toString().isEmpty()) {
            Toast.makeText(this, "mobileno is Empty", Toast.LENGTH_SHORT).show();
        } else if (password1.getText().toString().isEmpty()) {
            Toast.makeText(this, "password is Empty", Toast.LENGTH_SHORT).show();
        } else {
//            Log.i(TAG, "validation: ");
            instructor_login();
            authenticateUser();
        }
    }

    private void instructor_login() {
        final ProgressDialog progressDialog = new ProgressDialog(InstructorLoginActivity.this);
        progressDialog.setTitle("Login");
        progressDialog.setMessage("Please wait,while we are checking you account credentials.");
        progressDialog.setCancelable(false);
        progressDialog.show();

        Map<String, String> params = new HashMap<>();
        params.put("mobile", email1.getText().toString());
        params.put("password", password1.getText().toString());
        params.put("player_id", "1234");

        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.LOGIN_INSTRUCTOR,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        progressDialog.dismiss();
                        try {
                            Log.d("Taggg", "onResponse: " + response);
                            if (response.getInt("success") == 1) {


                                JSONObject object = response.getJSONObject("Data");
                                Log.d("UUUU", "onResponse: " + object);

                                String contactno = object.getString("contact_no");
                                String instructorname = object.getString("trainee_name");
                                String address = object.getString("address");
                                String licence_no = object.getString("licence_no");
                                String adhar_no = object.getString("adhar_no");
                                String id = object.getString("id");
                                String photo = object.getString("photo");

                                //creating a new user object
                                Data user = new Data(
                                        id,
                                        instructorname,
                                        licence_no,
                                        contactno,
                                        address,
                                        photo

                                );
                                //MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID1, user.getUserId());


                                //MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID, object.get);

                                db.addUser(user.getName(), user.getEmailId(), user.getUserId(), user.getMobileNo(), user.getAddress(), "instructor");


//                                AppCompatActivity activity = (AppCompatActivity) v.getContext();
//                                BatchesFragment fragment = new BatchesFragment();
//                                FragmentManager fragmentManager = activity.getSupportFragmentManager();  // this is basically context of the class
//                                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//                                fragmentTransaction.replace(R.id.instructor_container, fragment);
//                                fragmentTransaction.addToBackStack("tag");
//                                Bundle bundle = new Bundle();
//                                bundle.putString("contact_no", contactno);
//                                bundle.putString("trainee_name", instructorname);
//                                bundle.putString("address", address);
//                                bundle.putString("licence_no", licence_no);
//                                bundle.putString("adhar_no", adhar_no);
//                                bundle.putString("id", id);
//                                bundle.putString("photo", photo);
//                                fragment.setArguments(bundle);
//                                fragmentTransaction.commit();

// set Fragmentclass Arguments
//                                BatchesFragment batchesFragment = new BatchesFragment();
//                                batchesFragment.setArguments(bundle);
//                                BatchesFragment.beginTransaction().replace(R.id.fragmentContainer, argumentFragment).commit();//now replace the argument fragment


                                //storing the user in shared preferences
//                                sessionManager.getInstance(getApplicationContext()).userLogin(user);

                                MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID, user.getUserId());
                                //Toast.makeText(InstructorLoginActivity.this, user.getUserId()+"", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(InstructorLoginActivity.this, InstructorMainActivity.class);
                                startActivity(intent);
                                finish();
                            } else {
                               // Toast.makeText(getApplicationContext(), response.getString("Data"), Toast.LENGTH_LONG).show();
                            }
                        } catch (
                                JSONException e) {
                            progressDialog.dismiss();
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        progressDialog.dismiss();
                    }
                }
        );
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
    }

    private void authenticateUser() {
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("mobile", email1.getText().toString().trim());
            requestJson.put("password", password1.getText().toString().trim());
            requestJson.put("player_id", "1234");
            new NetworkRequestUtil(this).postData( Contract.LOGIN_INSTRUCTOR, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) throws JSONException {
                    LoginModel loginModel = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (loginModel != null) {
                        if (loginModel.getSuccess() == 1) {
                            MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID, loginModel.getData().getId());
                            //Toast.makeText(InstructorLoginActivity.this, loginModel.getData().getId() + "", Toast.LENGTH_SHORT).show();

                        } else {

                            //finish();
                        }
                    }


                }

                //@Override
                public void onError(VolleyError error) {

                }
            });
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}


