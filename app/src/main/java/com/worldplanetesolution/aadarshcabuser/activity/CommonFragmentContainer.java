package com.worldplanetesolution.aadarshcabuser.activity;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.fragment.student.QuestionBankFragment;

public class CommonFragmentContainer extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_fragment_container);


        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.commmon_container, new QuestionBankFragment()).commit();
        }
    }
}
