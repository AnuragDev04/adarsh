package com.worldplanetesolution.aadarshcabuser.activity;


import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;

import com.google.android.material.textfield.TextInputLayout;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.gson.Gson;
import com.worldplanetesolution.aadarshcabuser.LaunherActivity;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.InstructorLoginActivity;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.InstructorMainActivity;
import com.worldplanetesolution.aadarshcabuser.activity.student.MainActivity;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.Data;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class StudentLoginActivity extends AppCompatActivity {

    Button student_signin;
    ImageView guest, instructor;
    TextView sign_up_text, student_forgotpassword;
    EditText email, password;
    ProgressBar progressBar;
    TextInputLayout inputMobile;

    SignInButton signInButton;
    GoogleSignInClient mGoogleSignInClient;
    private int RC_SIGN_IN = 100;
    ImageView showImage;
    SharedPreferences regId;
    // private SessionManager sessionManager;
    private boolean isLogedIn = false;
    private SQLiteDataHelpers db;
    String regCode = "";
    private static final String PREFS_NAME = "MyPrefsFile";
    private static final String FIRST_LAUNCH_KEY = "first_launch";
CheckBox checkBox;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_login);

        //addDetails();

        /*SharedPreferences settings = getSharedPreferences(PREFS_NAME, 0);
        boolean firstLaunch = settings.getBoolean(FIRST_LAUNCH_KEY, true);

        if (firstLaunch) {
            // If it's the first launch, show the WelcomeActivity
            SharedPreferences.Editor editor = settings.edit();
            editor.putBoolean(FIRST_LAUNCH_KEY, false);
            editor.apply();

            Intent intent = new Intent(this, Disclaimer.class);
            startActivity(intent);
            finish();
        } else {
            // Otherwise, continue as normal
            setContentView(R.layout.activity_student_login);
        }*/

        // sessionManager = new SessionManager(StudentLoginActivity.this);
        db = new SQLiteDataHelpers(StudentLoginActivity.this);

        if (db.getUserDetails() != null) {
            // Fetching user details from sqlite
            HashMap<String, String> user = db.getUserDetails();
            if (!user.isEmpty()) {

                if (user.get("type").contentEquals("student")) {
                    Intent intent = new Intent(StudentLoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else if (user.get("type").contentEquals("instructor")) {
                    Intent intent = new Intent(StudentLoginActivity.this, InstructorMainActivity.class);
                    startActivity(intent);
                    finish();
                }
            }
        }
        student_signin = (Button) findViewById(R.id.student_signin);
        sign_up_text = findViewById(R.id.sign_up_text);
        guest = findViewById(R.id.guest);
        instructor = findViewById(R.id.instructor);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        student_forgotpassword = findViewById(R.id.student_forgotpassword);
        inputMobile = (TextInputLayout) findViewById(R.id.input_layout_mobile);
        signInButton = findViewById(R.id.google_button);
        showImage = findViewById(R.id.showpassimage);

        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail().build();

        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);


        GoogleSignInAccount account = GoogleSignIn.getLastSignedInAccount(this);

        SignInButton signInButton = findViewById(R.id.google_button);
        signInButton.setSize(SignInButton.SIZE_STANDARD);

        signInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                signIn();
            }
        });

        student_forgotpassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentLoginActivity.this, StudentForgotPasswordActivity.class));
                finish();

            }
        });


        showImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (view.getId() == R.id.showpassimage) {
                    if (password.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {


                        //Show Password
                        password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    } else {


                        //Hide Password
                        password.setTransformationMethod(PasswordTransformationMethod.getInstance());

                    }
                }
            }
        });


        sign_up_text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentLoginActivity.this, CommonStudentRegistration.class));

            }
        });

        instructor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentLoginActivity.this, InstructorLoginActivity.class));
                finish();

            }
        });

        guest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(StudentLoginActivity.this, SignInActivity.class));
            }
        });
        student_signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (email.getText().toString().equalsIgnoreCase("")) {
                    Toast.makeText(getApplicationContext(), "Please enter mobile number", Toast.LENGTH_LONG).show();
                }
                if (password.getText().toString().equalsIgnoreCase("")) {
                    Toast.makeText(getApplicationContext(), "Please enter password", Toast.LENGTH_LONG).show();

                }
                final ProgressDialog progressDialog = new ProgressDialog(StudentLoginActivity.this);
                progressDialog.setTitle("Login");
                progressDialog.setMessage("Please wait,while we are checking you account credentials.");
                progressDialog.setCancelable(false);
                progressDialog.show();

                Map<String, String> params = new HashMap<>();
                params.put("mobile", email.getText().toString());
                params.put("password", password.getText().toString());
                params.put("player_id", "12345");
                JSONObject parameters = new JSONObject(params);
                JsonObjectRequest jsonRequest = new JsonObjectRequest(
                        Request.Method.POST,
                        Contract.LOGIN_STUDENT,
                        parameters,
                        new Response.Listener<JSONObject>() {


                            @Override
                            public void onResponse(JSONObject response) {
                                progressDialog.dismiss();
                                try {
                                    Log.d("Taggg", "onResponse: " + response);
                                    if (response.getInt("success") == 1) {

                                        JSONObject object = response.getJSONObject("Data");
                                        // Log.d("UUUU", "onResponse: " + object);
                                        object.getString("user_id");
                                        object.getString("name");
                                        object.getString("registration_code");
                                        object.getString("mobile_no");
                                        object.getString("email_id");
                                        object.getString("address");
                                        object.getString("profile_image");
                                        Log.d("UUUU", "onResponse: " + object);

                                        String userid = object.getString("user_id");
                                        String name = object.getString("name");
                                        String registration = object.getString("registration_code");
                                        String mobile = object.getString("mobile_no");
                                        String email = object.getString("email_id");
                                        String address = object.getString("address");
                                        String profile = object.getString("profile_image");
                                        //String intructorid=object.getString("instructor_id");
                                        SharedPreferences shared = getSharedPreferences("instructor_id", MODE_PRIVATE);
                                        SharedPreferences.Editor editor = shared.edit();
                                        //editor.putString("Instructorid", intructorid);
                                        editor.commit();

                                        regId = getSharedPreferences("registraioncode", MODE_PRIVATE);
                                        SharedPreferences.Editor regEditor = regId.edit();
                                        regEditor.putString("REG_ID", registration);
                                        regEditor.commit();

                                        //Log.d("RegiId","ggg"+intructorid.toString());

                                        //creating a new user object
                                        Data user = new Data(
                                                object.getString("user_id"),
                                                object.getString("name"),
                                                object.getString("email_id"),
                                                object.getString("mobile_no"),
                                                object.getString("address"),
                                                object.getString("profile_image")

                                        );

                                        //storing the user in sqlite database

                                        db.addUser(user.getName(), user.getEmailId(), user.getUserId(), user.getMobileNo(), user.getAddress(), "student");

                                        Intent intent = new Intent(StudentLoginActivity.this, MainActivity.class);
                                        Bundle bundle = new Bundle();

                                        bundle.putString("user_id", userid);
                                        bundle.putString("reg_Code", registration);

//                                        bundle.putString("name", name);
//                                        bundle.putString("registration_code", registration);
//                                        bundle.putString("mobile_no", mobile);
//                                        bundle.putString("email_id", email);
//                                        bundle.putString("address", address);
//                                        bundle.putString("profile_image", profile);
//                                        intent.putExtras(bundle);
                                        startActivity(intent);
                                        finish();

                                        authenticateUser();


//Add the bundle to the intent


//                                        Intent intent = new Intent(StudentLoginActivity.this, MainActivity.class);
//                                        Bundle bundle = new Bundle();
//                                        bundle.putString("from", "sign_in");
//                                        intent.putExtras(bundle);
//                                        startActivity(intent);

                                    } else {
                                        // Suppress the "invalid username and password" toast as requested.
                                        // Toast.makeText(getApplicationContext(), response.getString("Data"), Toast.LENGTH_SHORT).show();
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
        });
    }

    private void signIn() {
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();
        startActivityForResult(signInIntent, RC_SIGN_IN);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Result returned from launching the Intent from GoogleSignInClient.getSignInIntent(...);
        if (requestCode == RC_SIGN_IN) {
            // The Task returned from this call is always completed, no need to attach
            // a listener.
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            handleSignInResult(task);
        }
    }

    private void handleSignInResult(Task<GoogleSignInAccount> completedTask) {
        try {
            GoogleSignInAccount account = completedTask.getResult(ApiException.class);

            // Signed in successfully, show authenticated UI.

            GoogleSignInAccount acct = GoogleSignIn.getLastSignedInAccount(this);
            if (acct != null) {
                String personName = acct.getDisplayName();
                String personGivenName = acct.getGivenName();
                String personFamilyName = acct.getFamilyName();
                String personEmail = acct.getEmail();
                String personId = acct.getId();
                Uri personPhoto = acct.getPhotoUrl();

                startActivity(new Intent(StudentLoginActivity.this, MainActivity.class));
            }

        } catch (ApiException e) {
            // The ApiException status code indicates the detailed failure reason.
            // Please refer to the GoogleSignInStatusCodes class reference for more information.
            Log.d("TAG", "signInResult:failed code=" + e.getStatusCode());

        }
    }

    private void authenticateUser() {
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("mobile", email.getText().toString().trim());
            requestJson.put("password", password.getText().toString().trim());
            requestJson.put("player_id", "1234");
            new NetworkRequestUtil(this).postData(Contract.LOGIN_STUDENT, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) throws JSONException {
                    LoginModel loginModel = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (loginModel != null) {
                        if (loginModel.getSuccess() == 1) {
                            MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID, loginModel.getData().getId());
                            MyApplication.getInstance().addToSharedPreference(USER_ID, loginModel.getData().getUser_id());
                            //Toast.makeText(StudentLoginActivity.this, loginModel.getData().getUser_id()+ "", Toast.LENGTH_SHORT).show();

                        } else {

                            //finish();
                        }
                    }


                }

                //@Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {

        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(getApplicationContext(), LaunherActivity.class);
        startActivity(intent);
    }
}
