package com.worldplanetesolution.aadarshcabuser.activity;


import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.telephony.PhoneNumberUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.daimajia.slider.library.SliderLayout;
import com.daimajia.slider.library.SliderTypes.BaseSliderView;
import com.daimajia.slider.library.SliderTypes.DefaultSliderView;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.student.About;
import com.worldplanetesolution.aadarshcabuser.adapter.CommonStudentAdapter;
import com.worldplanetesolution.aadarshcabuser.model.CommonStudentModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import pl.droidsonroids.gif.GifImageView;

public class CommonStudentDashboard extends AppCompatActivity {

    private ArrayList<CommonStudentModel> commonStudentDashboards  = new ArrayList<>();
    private CommonStudentAdapter commomadapter;
    private  RecyclerView common_recycler;
    private ArrayList<String> bannerArrayList = new ArrayList<>();
    DefaultSliderView textSliderView;
    SliderLayout imageSlider;
    GifImageView btnEnqury;
    Button btnEnquery,btnLogin,btnEnquery2;

    private ActionBar toolbar;
    String loginName;
    TextView txtloginName,stumob;
    ImageView gmailimage;
    String profileimage;
    String mobile,email,address,gmailLoginName,gmailLoginEmail;
    GifImageView Chat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_student_dashboard);
        common_recycler=findViewById(R.id.common_recycler);
        common_recycler.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.HORIZONTAL, false);
        common_recycler.setLayoutManager(manager);
        commomadapter = new CommonStudentAdapter(getApplicationContext(), getFullItems());
        common_recycler.setAdapter(commomadapter);
        imageSlider = (SliderLayout) findViewById(R.id.fh_slider);
        txtloginName=(TextView)findViewById(R.id.stuName);
        gmailimage=(ImageView)findViewById(R.id.student1_icon);
        btnEnquery=findViewById(R.id.btnEnquery);
        stumob=findViewById(R.id.stumob);
        Intent intent = getIntent();
        loginName=intent.getStringExtra("LOGIN_NAME");  // LoginName
        Log.d("name","name"+loginName);
        btnLogin=findViewById(R.id.login);
        btnEnquery2=findViewById(R.id.inquery);
        Chat=(GifImageView) findViewById(R.id.chat);//        mobile=intent.getStringExtra(("MOBILE"));
//        email=intent.getStringExtra("EMAIL");
//        address=intent.getStringExtra("ADDRESS");
//
//        gmailLoginName=intent.getStringExtra("LoginName");
//        gmailLoginEmail=intent.getStringExtra("GMAILEMAIL");
//
//        if(loginName==null){
//            txtloginName.setText(gmailLoginName);
//        }else {
//            txtloginName.setText(loginName);
//        }
//
//
//        stumob.setText(mobile);
//       // txtloginName.setText(loginName);




        toolbar = getSupportActionBar();

        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);


        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getApplicationContext(),StudentLoginActivity.class);
                startActivity(intent);
            }
        });

        btnEnquery2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(),StudentInquiryActivity.class);
                startActivity(intent);
            }
        });

        btnEnquery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(),StudentInquiryActivity.class);
                startActivity(intent);
            }
        });


        Chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String smsNumber = "918888334786";
                Intent sendIntent = new Intent("android.intent.action.MAIN");
                sendIntent.setComponent(new ComponentName("com.whatsapp", "com.whatsapp.Conversation"));
                sendIntent.putExtra("jid", PhoneNumberUtils.stripSeparators(smsNumber) + "@s.whatsapp.net");//phone number without "+" prefix
                startActivity(sendIntent);
                if (sendIntent.resolveActivity(getApplicationContext().getPackageManager()) != null) {
                    startActivity(sendIntent);
                } else {
                    Toast.makeText(getApplicationContext(), "Whatsapp isn't install please install whatsapp", Toast.LENGTH_LONG).show();
                }
            }
        });
        getBannerlist();
    }
    private ArrayList<CommonStudentModel> getFullItems() {
        commonStudentDashboards.clear();
//
        CommonStudentModel common_model = new CommonStudentModel(
                R.drawable.ic_question_bank,
                "Question Bank",
                "List of questions and answers and meaning of road signs"
        );
        commonStudentDashboards.add(common_model);

        common_model = new CommonStudentModel(
                R.drawable.ic_practice,
                "Practice",
                "Test your Knowledge without worrying about time"
        );
        commonStudentDashboards.add(common_model);
        common_model = new CommonStudentModel(
                R.drawable.ic_exam,
                "Exam",
                "Time and question bound test exactly same as actual RTO test"
        );
        commonStudentDashboards.add(common_model);
        return commonStudentDashboards;
    }

    public void getBannerlist() {
//    progressBar.setVisibility(View.VISIBLE);


        Map<String, String> params = new HashMap<>();
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.BANNERS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getInt("success") == 1) {
                                ManageData(response);
                                //progressBar.setVisibility(View.INVISIBLE);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //  progressBar.setVisibility(View.INVISIBLE);

                    }
                }
        );
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);

    }

    private void ManageData(JSONObject response) {

        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                Log.d("Baner","ajjaa"+object);

                String bannerimage=object.getString("image");
                Log.d("Baner","ajjaa"+bannerimage);

                bannerArrayList.add(bannerimage);

                textSliderView = new DefaultSliderView(getApplicationContext());
                textSliderView
                        .description("")
                        .image("https://drivingseva.com/development/AndroidApis/../admin/uploads/banner_image/"+bannerArrayList.get(i))
                        .setScaleType(BaseSliderView.ScaleType.Fit)
                                   /* .setOnSliderClickListener(new BaseSliderView.OnSliderClickListener() {
                                        @Override
                                        public void onSliderClick(BaseSliderView slider) {
                                            Intent intent = new Intent(getActivity(), ActCreatedPackages.class);
                                            intent.putExtra("banner_id", banner_id);
                                            startActivity(intent);
                                            Log.w("TAG", "Banner id =="+ banner_id);
                                        }
                                    })*/;
                textSliderView.bundle(new Bundle());
                textSliderView.getBundle()
                        .putString("extra", "");
                imageSlider.addSlider(textSliderView);
                final int finalI = i;
                textSliderView.setOnSliderClickListener(new DefaultSliderView.OnSliderClickListener() {
                    @Override
                    public void onSliderClick(BaseSliderView slider) {

                    }
                });

            }
            imageSlider.startAutoCycle();
            imageSlider.getPagerIndicator().setVisibility(View.INVISIBLE);



        } catch (JSONException e) {
            e.printStackTrace();
        }


    }


    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            Fragment fragment;
            int id = item.getItemId();
            if (id == R.id.navigation_home) {
                return true;
            } else if (id == R.id.navigation_call) {
                String phone = "+918888334786";
                Intent intent2 = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", phone, null));
                startActivity(intent2);
                return true;
            } else if (id == R.id.navigation_profile) {
                Intent intent=new Intent(getApplicationContext(), GuestProfileActivity.class);
                intent.putExtra("Name",loginName);
                intent.putExtra("Mobile",mobile);
                intent.putExtra("EMAIL",email);
                intent.putExtra("ADDRESS",address);
                intent.putExtra("GMAILOGINAME",gmailLoginName);
                intent.putExtra("GMAILOGINEMAIL",gmailLoginEmail);
                startActivity(intent);
                return true;
            } else if (id == R.id.navigation_about) {
                Intent intent1=new Intent(getApplicationContext(), About.class);
                startActivity(intent1);
                return true;
            }
            return false;
        }
    };


    @Override
    public void onBackPressed()
    {
        super.onBackPressed();
        finishAffinity();
    }

}