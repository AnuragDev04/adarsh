package com.worldplanetesolution.aadarshcabuser.activity;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;

public class GuestProfileActivity extends AppCompatActivity {
    TextView name,mobile,emailguest,addressguest;

    String mobileNo,nameGuest,email,address;
    Button logout;
    String gmailLoginName,gmailLoginEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guest_profile);

        name=findViewById(R.id.name);
        mobile=findViewById(R.id.mobile);
        emailguest=findViewById(R.id.email);
        addressguest=findViewById(R.id.address);
        logout=findViewById(R.id.logoutguest);

        Intent intent=getIntent();

        nameGuest=intent.getStringExtra("Name");
        mobileNo=intent.getStringExtra("Mobile");
        email=intent.getStringExtra("EMAIL");
        address=intent.getStringExtra("ADDRESS");


        gmailLoginName=intent.getStringExtra("GMAILOGINAME");
        gmailLoginEmail=intent.getStringExtra("GMAILOGINEMAIL");

        Log.d("mobile","mobile===="+gmailLoginName);

        Log.d("mobile","mobile===="+mobileNo);
        Log.d("name","name====="+nameGuest);

        if(nameGuest==null){
            name.setText(gmailLoginName);
            emailguest.setText(gmailLoginEmail);
        }else {
            name.setText(nameGuest);
            mobile.setText(mobileNo);
            emailguest.setText(email);
            addressguest.setText(address);
        }



        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getApplicationContext(),StudentLoginActivity.class);
                startActivity(intent);
                finish();
            }
        });



    }
}