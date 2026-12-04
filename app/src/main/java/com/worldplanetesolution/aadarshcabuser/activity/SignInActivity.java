package com.worldplanetesolution.aadarshcabuser.activity;

import android.app.ProgressDialog;
import android.content.Context;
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
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


public class SignInActivity extends AppCompatActivity {

    public static final String TAG = SignInActivity.class.getCanonicalName();
    private Context context;
    private Button guest_login;
    EditText userid, password;
    TextView sign_up_text,guest_forgotpass;
    ProgressBar progressBar;
    GoogleSignInClient mGoogleSignInClient;
    private int RC_SIGN_IN=100;
    ImageView showImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        context = SignInActivity.this;
        guest_login = findViewById(R.id.guest_login);
        userid = findViewById(R.id.username);
        password = findViewById(R.id.password);
        progressBar = findViewById(R.id.progressBar);
        sign_up_text = (TextView) findViewById(R.id.sign_up_text);
        guest_forgotpass=findViewById(R.id.guest_forgotpass);
        showImage=findViewById(R.id.showpassimage);

        GoogleSignInOptions gso=new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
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


        showImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(view.getId()==R.id.showpassimage){
                    if(password.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())){


                        //Show Password
                        password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    }
                    else{


                        //Hide Password
                        password.setTransformationMethod(PasswordTransformationMethod.getInstance());

                    }
                }
            }
        });

        guest_forgotpass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SignInActivity.this,CommonStudentForgotPasswordActivity.class));
                finish();
            }
        });
        // OneSignal Initialization
      /*  OneSignal.startInit(this)
                .inFocusDisplaying(OneSignal.OSInFocusDisplayOption.Notification)
                .unsubscribeWhenNotificationsAreDisabled(true)
                .init();*/

        guest_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                final ProgressDialog progressDialog = new ProgressDialog(SignInActivity.this);

                progressDialog.setTitle("Login");
                progressDialog.setMessage("Please wait,while we are checking you account credentials.");
                progressDialog.setCancelable(false);
                progressDialog.show();
//                Intent intent = new Intent(context, CommonStudentDashboard.class);
//                Bundle bundle = new Bundle();
//                bundle.putString("from", "sign_in");
//                intent.putExtras(bundle);
//                startActivity(intent);

                Map<String, String> params = new HashMap<>();
                params.put("mobile", userid.getText().toString());
                params.put("password", password.getText().toString());
                JSONObject parameters = new JSONObject(params);
                JsonObjectRequest jsonRequest = new JsonObjectRequest(
                        Request.Method.POST,
                        Contract.GENERAL_USER_LOGIN,
                        parameters,
                        new Response.Listener<JSONObject>() {
                            @Override
                            public void onResponse(JSONObject response) {
                                progressDialog.dismiss();
                                try {
                                    Log.d("Taggg", "onResponse: " + response);
                                    if (response.getInt("success") == 1) {

                                        Intent intent = new Intent(SignInActivity.this, CommonStudentDashboard.class);
                                        JSONObject object = response.getJSONObject("Data");
                                        Log.d("UUUU", "onResponse: "+object);
                                        object.getString("full_name");
                                        object.getString("email");
                                        object.getString("mobile");
                                        object.getString("address");
                                        object.getString("id");

                                        intent.putExtra("LOGIN_NAME", object.getString("full_name"));
                                        intent.putExtra("MOBILE", object.getString("mobile"));
                                        intent.putExtra("EMAIL",object.getString("email"));
                                        intent.putExtra("ADDRESS",object.getString("address"));

                                        startActivity(intent);

//                                        Intent intent = new Intent(StudentLoginActivity.this, MainActivity.class);
//                                        Bundle bundle = new Bundle();
//                                        bundle.putString("from", "sign_in");
//                                        intent.putExtras(bundle);
//                                        startActivity(intent);

                                    } else
                                        Toast.makeText(getApplicationContext(), "Invalid Credentials", Toast.LENGTH_SHORT).show();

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

        sign_up_text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignInActivity.this, CommonStudentRegistration.class);
                Bundle bundle = new Bundle();
                bundle.putString("from", "sign_up");
                intent.putExtras(bundle);
                startActivity(intent);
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
                Intent intent=new Intent(getApplicationContext(),CommonStudentDashboard.class);

               // String personName = acct.getDisplayName();

                intent.putExtra("LoginName",acct.getDisplayName());

                Log.d("Name","Name"+acct.getDisplayName());
                intent.putExtra("GMAILEMAIL",acct.getEmail());
                Log.d("Email","Email"+acct.getEmail());


//                String personGivenName = acct.getGivenName();
//                String personFamilyName = acct.getFamilyName();
      //         String personEmail = acct.getEmail();
//                String personId = acct.getId();
//                Uri personPhoto = acct.getPhotoUrl();

                startActivity(intent);

               // startActivity(new Intent(SignInActivity.this,CommonStudentDashboard.class));
            }

        } catch (ApiException e) {
            // The ApiException status code indicates the detailed failure reason.
            // Please refer to the GoogleSignInStatusCodes class reference for more information.
            Log.d("TAG", "signInResult:failed code=" + e.getStatusCode());

        }
    }
}
