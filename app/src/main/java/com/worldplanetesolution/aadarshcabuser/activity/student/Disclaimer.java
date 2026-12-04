package com.worldplanetesolution.aadarshcabuser.activity.student;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.worldplanetesolution.aadarshcabuser.LaunherActivity;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.StudentLoginActivity;

public class Disclaimer extends AppCompatActivity {
    Button buttonContine;
    CheckBox checkBox;
    String prevStarted = "yes";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disclaimer);


        checkBox = findViewById(R.id.check);
        buttonContine = findViewById(R.id.continue1);
        buttonContine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                validation();
                //moveToSecondary();
            }
        });

    }

    public void validation() {
        if (!checkBox.isChecked()) {
            Toast.makeText(this, "Please click of Checkbox to continue", Toast.LENGTH_SHORT).show();
        } else {
            startActivity(new Intent(Disclaimer.this, LaunherActivity.class));
            //finish();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences sharedpreferences = getSharedPreferences(getString(R.string.app_name), Context.MODE_PRIVATE);
        if (!sharedpreferences.getBoolean(prevStarted, false)) {
            SharedPreferences.Editor editor = sharedpreferences.edit();
            editor.putBoolean(prevStarted, Boolean.TRUE);
            editor.apply();
        } else {
            moveToSecondary();
        }
    }

    public void moveToSecondary(){
       validation();
    }


}