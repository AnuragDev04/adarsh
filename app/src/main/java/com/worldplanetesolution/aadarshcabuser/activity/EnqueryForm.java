package com.worldplanetesolution.aadarshcabuser.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import com.worldplanetesolution.aadarshcabuser.R;

public class EnqueryForm extends AppCompatActivity {

    EditText edtFirstName,edtLastName,edtEmail,edtMobile,edtCity;
    Spinner spinBranch;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enquery_form);

        edtFirstName=findViewById(R.id.firstName);
        edtLastName=findViewById(R.id.lastName);
        edtEmail=findViewById(R.id.email);
        edtMobile=findViewById(R.id.mobileno);
        edtCity=findViewById(R.id.city);
        spinBranch=findViewById(R.id.branch);
        btnSubmit=findViewById(R.id.btn_enquery);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });


    }

    public void saveEnquery(){

    }
}