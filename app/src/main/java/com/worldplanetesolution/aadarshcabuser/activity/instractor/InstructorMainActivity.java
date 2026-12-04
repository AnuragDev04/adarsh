package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import android.content.Intent;
import androidx.annotation.NonNull;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.material.navigation.NavigationView;

import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;

import android.os.Handler;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.StudentLoginActivity;
import com.worldplanetesolution.aadarshcabuser.activity.student.About;
import com.worldplanetesolution.aadarshcabuser.activity.student.TermsOfUse;
import com.worldplanetesolution.aadarshcabuser.fragment.instructor.BatchesFragment;
import com.worldplanetesolution.aadarshcabuser.fragment.student.DiscoverFragment;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.LocationUtil;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class   InstructorMainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawer;
    private SQLiteDataHelpers db;

    LocationUtil locationUtil = null;
    Handler handler11;
    Runnable myRunnable11;
    int value = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instructor_main);

        db = new SQLiteDataHelpers(InstructorMainActivity.this);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        drawer = (DrawerLayout) findViewById(R.id.adminDrawerlayout);
        NavigationView navigationView = findViewById(R.id.nav_view_instructor);
//        handelerMethod();
//        getAuthToken();
        Preferance.setStringValue(getApplicationContext(),"start","false");
//        locationUtil = new LocationUtil(this, new locationListener() {
//            @Override
//            public void locationResponse(LocationResult response) {
//                double lat=response.getLastLocation().getLatitude();
//                double longs=response.getLastLocation().getLongitude();
////                Log.d("TAG", "displayLocation: 33333 "+lat+","+ longs);
//            }
//        });

//        getData1();

        //header
        View header = navigationView.getHeaderView(0);
        //   ImageView singin_btn = (ImageView) header.findViewById(R.id.singin_btn);
        navigationView.setNavigationItemSelectedListener(this);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        if (savedInstanceState == null) {
            // Bundle bundle = getIntent().getExtras();
            /* *//*   String title = bundle.getString("from");
            Log.i(TAG, "title: " + title);*//*
            if (title.contains("sign_in")) {
                getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new DiscoverFragment()).commit();
                // navigationView.setCheckedItem(R.id.nav_rc_info);
            } else if (title.ontains("sign_up")) {
                getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new StudentRegisterFragment()).commit();
                // navigationView.setCheckedItem(R.id.nav_rc_info);
            }*/
            getSupportFragmentManager().beginTransaction().replace(R.id.instructor_container, new BatchesFragment()).commit();
        }


    }

    private void handelerMethod() {
        handler11 = new Handler();
        myRunnable11 = new Runnable() {
            @Override
            public void run() {
                Log.d("TAG", "run: 1");
                handler11.postDelayed(myRunnable11, 10000);
//                getAuthToken();
//                locationUtil = new LocationUtil(InstructorMainActivity.this, new locationListener() {
//                    @Override
//                    public void locationResponse(LocationResult response) {
//                        double lat=response.getLastLocation().getLatitude();
//                        double longs=response.getLastLocation().getLongitude();
////                        Log.d("TAG", "displayLocation: 11 milind"+lat+","+ longs);
                        if(Preferance.getStringValue(getApplicationContext(),"start").toString().trim() == "true"){
//                            SaveInstrattionData(lat,longs);
                            Log.d("TAG", "run: 2");
//                            getData1();
                        }
//                    }
//                });

            }
        };
        handler11.postDelayed(myRunnable11, 3000);
    }

    public void getAuthToken(){

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());



//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Tracking_Api_token_auth_new,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
//                            dialog.dismiss();
                            JSONObject obj = new JSONObject(response);
                            if (obj.getBoolean("status") == true) {
                                JSONObject jsonObject = obj.getJSONObject("entity");
//                                token=jsonObject.getString("tocken").toString();
//                                Auth = jsonObject.getString("authenticationkey").toString();
//                                Preferance.setStringValue(getContext(),"token",jsonObject.getString("tocken"));
//                                Preferance.setStringValue(getContext(),"authenticationkey",jsonObject.getString("authenticationkey"));
                                Log.d("TAG", "onResponse: Token = "+jsonObject.getString("tocken"));
                                Log.d("TAG", "onResponse: Auth = "+jsonObject.getString("authenticationkey"));
//                                Toast.makeText(getApplicationContext(), "Login Successfully", Toast.LENGTH_SHORT).show();

                                Preferance.setStringValue(getApplicationContext(),"token",""+jsonObject.getString("tocken"));
                                Preferance.setStringValue(getApplicationContext(),"authenticationkey",""+jsonObject.getString("authenticationkey"));

                                //
//
//
                                if(value == 0){
                                    value = 1;
                                    getData1();
                                }
//                                getData1();
//                                Intent intent = new Intent(getApplicationContext(),SecondActivity.class)
//                                        .putExtra("auth",""+jsonObject.getString("authenticationkey"))
//                                        .putExtra("token",""+jsonObject.getString("tocken"));
//                                startActivity(intent);
                            } else {
//                                Toast.makeText(getApplicationContext(), "Invalid Username  or Password", Toast.LENGTH_SHORT).show();
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
//                dialog.dismiss();

                String errorMessage = "";
                if (error instanceof NetworkError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof ServerError) {

                    errorMessage = "The server could not be found. Please try again after some time!!";
                } else if (error instanceof AuthFailureError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof ParseError) {
                    errorMessage = "Parsing error! Please try again after some time!!";
                } else if (error instanceof NoConnectionError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof TimeoutError) {
                    errorMessage = "Connection TimeOut! Please check your internet connection.!!!";
                }
                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("username",Contract.username);
                params.put("password", Contract.password);
                return params;
            }
        };
        queue.add(stringRequest);
    }

    public void getData1(){

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());



//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Tracking_Api_getvehicledatawithdeviceid_new,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
//                            dialog.dismiss();
                            Log.d("TAG", "onResponse: "+response);
                            JSONObject obj = new JSONObject(response);
                            if (obj.getBoolean("status") == true) {
                                Log.d("TAG", "onResponse: "+response);
                                JSONObject jsonObject = obj.getJSONObject("entity");
                                JSONArray jsonArray = jsonObject.getJSONArray("details");
                                JSONObject jsonObject1 = jsonArray.getJSONObject(0);
                                Log.d("TAG", "onResponse: lat = "+jsonObject1.getString("param6"));
                                Log.d("TAG", "onResponse: long = "+jsonObject1.getString("param7"));
//
                                Log.d("TAG", "onResponse: "+response);
                                String stringLatitude = jsonObject1.getString("param6");
                                String stringLongitude = jsonObject1.getString("param7");

                                Preferance.setStringValue(getApplicationContext(),"lat_1",stringLatitude);
                                Preferance.setStringValue(getApplicationContext(),"long_1",stringLongitude);
//                                SaveInstrattionData(Double.parseDouble(stringLatitude),Double.parseDouble(stringLongitude));
//                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();

                            } else {
//                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
//                dialog.dismiss();

                String errorMessage = "";
                if (error instanceof NetworkError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof ServerError) {

                    errorMessage = "The server could not be found. Please try again after some time!!";
                } else if (error instanceof AuthFailureError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof ParseError) {
                    errorMessage = "Parsing error! Please try again after some time!!";
                } else if (error instanceof NoConnectionError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof TimeoutError) {
                    errorMessage = "Connection TimeOut! Please check your internet connection.!";
                }
                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String,String> map = new HashMap<>();
                map.put("deviceid","220712977");
                map.put("authenticationkey",Preferance.getStringValue(getApplicationContext(),"authenticationkey"));
                map.put("tocken",Preferance.getStringValue(getApplicationContext(),"token"));
                return map;
            }
        };
        queue.add(stringRequest);
    }

    private void SaveInstrattionData(double lat,double longs) {
        Map<String, String> params = new HashMap<>();
        params.put("instructor_id", Preferance.getStringValue(getApplicationContext(),"instructor_id"));
        params.put("vehicle_id",Preferance.getStringValue(getApplicationContext(),"instructor_id"));
        params.put("purpose_id", ""+Preferance.getStringValue(getApplicationContext(),"purpose_id"));
        params.put("latitude",""+lat);
        params.put("longitude", ""+longs);
        params.put("reason","");
        params.put("status","1");
        params.put("student_id","0");

        Log.d("TAG", "SaveInstrattionData: "+params);

        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.Instratuctor_Add_Loaction,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
//                        ManageData(response);

                        Log.d("TAG","Response = 1212212 "+response);

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                }
        );
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_rc_profile) {
            startActivity(new Intent(InstructorMainActivity.this, InstructorProfile.class));
        } else if (id == R.id.nav_rc_info) {
            getSupportFragmentManager().beginTransaction().replace(R.id.instructor_container, new DiscoverFragment()).commit();
        } else if (id == R.id.nav_dl_info) {
            getSupportFragmentManager().beginTransaction().replace(R.id.instructor_container, new DiscoverFragment()).commit();
        } else if (id == R.id.nav_terms) {
            startActivity(new Intent(InstructorMainActivity.this, TermsOfUse.class));
        } else if (id == R.id.nav_about) {
            startActivity(new Intent(InstructorMainActivity.this, About.class));
        } else if (id == R.id.nav_logout) {
            db.deleteUsers();
            startActivity(new Intent(InstructorMainActivity.this, StudentLoginActivity.class));
            finish();
        }
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        locationUtil.onRequestPermissionResult(requestCode, permissions, grantResults);
    }

    protected void onResume() {
        super.onResume();
//        locationUtil.initializeLocation();
    }

    protected void onStop() {
        super.onStop();
//        locationUtil.initializeLocation();
    }


    public void onConnected(@Nullable Bundle bundle) {

    }

    public void onConnectionSuspended(int i) {

    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }
}
