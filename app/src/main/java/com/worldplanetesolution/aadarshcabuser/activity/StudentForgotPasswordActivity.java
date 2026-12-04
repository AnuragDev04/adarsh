package com.worldplanetesolution.aadarshcabuser.activity;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.worldplanetesolution.aadarshcabuser.R;

public class StudentForgotPasswordActivity extends AppCompatActivity {
    Button btnback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_forgot_password);

        btnback=findViewById(R.id.btn_back);
        btnback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(StudentForgotPasswordActivity.this,StudentLoginActivity.class));
                finish();
            }

        });
    }

    @Override
    public void onBackPressed() {
        Intent intent=new Intent(getApplicationContext(),StudentLoginActivity.class);
        startActivity(intent);
    }
}
