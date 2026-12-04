package com.worldplanetesolution.aadarshcabuser.activity.student;

import android.content.Context;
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
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.material.navigation.NavigationView;

import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;

import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;

import android.os.Handler;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.StudentLoginActivity;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.DriverInstrationActivity;
import com.worldplanetesolution.aadarshcabuser.fragment.student.DiscoverFragment;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.LocationUtil;
import com.worldplanetesolution.aadarshcabuser.utils.locationListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    private DrawerLayout drawer;
    public static final String TAG = MainActivity.class.getCanonicalName();
    private Context context;
    String Instructorid;

    private SQLiteDataHelpers db;
    Bundle regId;

    LocationUtil locationUtil = null;

    Bundle bundle;
    private Handler handler11;
    private Runnable myRunnable11;
    int value = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        context = MainActivity.this;
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        regId = getIntent().getBundleExtra("reg_Code");
        Log.d("regid", "regid" + regId);


        db = new SQLiteDataHelpers(MainActivity.this);

        getAuthToken();

        drawer = (DrawerLayout) findViewById(R.id.adminDrawerlayout);
        NavigationView navigationView = findViewById(R.id.nav_view);

//        locationUtil = new LocationUtil(MainActivity.this, new locationListener() {
//            @Override
//            public void locationResponse(LocationResult response) {
//                double lat = response.getLastLocation().getLatitude();
//                double longs = response.getLastLocation().getLongitude();
//                Log.d("TAG", "displayLocation: " + lat + "," + longs);
////                        displayLocation();
////                LatLng latLng1 = new LatLng(lat, longs);
////                Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
////                targetLocation.setLatitude(lat);
////                targetLocation.setLongitude(longs);
//
//                Preferance.setStringValue(getApplicationContext(),"lat",""+lat);
//                Preferance.setStringValue(getApplicationContext(),"longs",""+longs);
//
//
//            }
//        });

        //header
        View header = navigationView.getHeaderView(0);
        // ImageView singin_btn = (ImageView) header.findViewById(R.id.singin_btn);
        navigationView.setNavigationItemSelectedListener(this);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        if (savedInstanceState == null) {

            getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new DiscoverFragment()).commit();


            /* Bundle bundle = getIntent().getExtras();
            String title = bundle.getString("from");
            Log.i(TAG, "title: " + title);
            if (title.contains("sign_in")) {
                // navigationView.setCheckedItem(R.id.nav_rc_info);
            } else if (title.contains("sign_up")) {
                getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new StudentRegisterFragment()).commit();
                // navigationView.setCheckedItem(R.id.nav_rc_info);
            }*/

        }

       /* singin_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //startActivity(new Intent(MainActivity.this, SignInActivity.class));
                getSupportFragmentManager().beginTransaction().replace(R.id.student_container, new BatchesFragment()).commit();
            }
        });*/
//        getHandler(1);

    }

    public void getHandler(int value) {
        Log.d("TAG", "RRRRRR = " + value);
        handler11 = new Handler();
        myRunnable11 = new Runnable() {
            @Override
            public void run() {

                Log.d("TAG", "RRRRRR = " + value);
                if (!(value == 0)) {
                    handler11.postDelayed(myRunnable11, 10000);


//                        getData(instructor_id);
                    getAuthToken();

//                        LatLng latLng = new LatLng(Double.parseDouble(stringLatitude),Double.parseDouble(stringLongitude));
////                        SaveInstrattionData();
//                        updateCarLocation(latLng);
//                        try {
//                            LatlngCalc(latLng);
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }

                } else {
                    handler11.removeCallbacks(myRunnable11);
                    //Toast.makeText(getApplicationContext(), "Trip Ends", Toast.LENGTH_SHORT).show();
                }
            }
        };

        handler11.postDelayed(myRunnable11, 1000);
    }

    @Override
    public void onBackPressed() {
        Log.i(TAG, "onBackPressed: ");
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_rc_profile) {
            startActivity(new Intent(MainActivity.this, StudentProfileActivity.class));
        } else if (id == R.id.nav_rc_info) {
            startActivity(new Intent(MainActivity.this, GetLlInfoActivity.class));
        } else if (id == R.id.nav_dl_info) {
            startActivity(new Intent(MainActivity.this, GetDLInfoActivity.class));
        } else if (id == R.id.nav_terms) {
            startActivity(new Intent(MainActivity.this, TermsOfUse.class));
        } else if (id == R.id.nav_about) {
            startActivity(new Intent(MainActivity.this, About.class));
        } else if (id == R.id.nav_doc) {
            startActivity(new Intent(MainActivity.this, DocumentUploadActivity1.class));
        } else if (id == R.id.nav_batch) {
            startActivity(new Intent(MainActivity.this, ChangeBatchActivity.class));
        } else if (id == R.id.nav_logout) {
            db.deleteUsers();
            Intent intent = new Intent(MainActivity.this, StudentLoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        }
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_share) {
            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT, "Hi there! Please check out Drivingseva application at : play store");
            sendIntent.setType("text/plain");
            startActivity(sendIntent);
            return true;
        } else if (id == R.id.nav_notification) {
            return true;
        }
        return false;
    }

    @Override
    protected void onDestroy() {
        //sessionManager.logout();
        super.onDestroy();
    }

//    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        locationUtil.onRequestPermissionResult(requestCode, permissions, grantResults);
//    }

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


    public void getAuthToken() {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());


//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Tracking_Api_token_auth,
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
                                Preferance.setStringValue(getApplicationContext(), "token", jsonObject.getString("tocken"));
                                Preferance.setStringValue(getApplicationContext(), "authenticationkey", jsonObject.getString("authenticationkey"));
                                Log.d("TAG", "onResponse: Token = " + jsonObject.getString("tocken"));
                                Log.d("TAG", "onResponse: Auth = " + jsonObject.getString("authenticationkey"));
//                                Toast.makeText(getApplicationContext(), "Login Successfully", Toast.LENGTH_SHORT).show();
                                if (value == 0) {
                                    value = 1;
                                    getData1();
                                }
                            } else {
                               // Toast.makeText(getApplicationContext(), "Invalid Username  or Password", Toast.LENGTH_SHORT).show();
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
                    errorMessage = "Connection TimeOut! Please check your internet connection.";
                }
//                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("username", Contract.username);
                params.put("password", Contract.password);
                return params;
            }
        };
        queue.add(stringRequest);
    }


    public void getData1() {

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());


//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Tracking_Api_getvehicledatawithdeviceid,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
//                            dialog.dismiss();
                            Log.d("TAG", "onResponse: " + response);
                            JSONObject obj = new JSONObject(response);
                            if (obj.getBoolean("status") == true) {
                                Log.d("TAG", "onResponse: " + response);
                                JSONObject jsonObject = obj.getJSONObject("entity");
                                JSONArray jsonArray = jsonObject.getJSONArray("details");
                                JSONObject jsonObject1 = jsonArray.getJSONObject(0);
                                Log.d("TAG", "onResponse: lat = " + jsonObject1.getString("param6"));
                                Log.d("TAG", "onResponse: long = " + jsonObject1.getString("param7"));
//
                                Preferance.setStringValue(getApplicationContext(), "lat_1", "" + jsonObject1.getString("param6"));
                                Preferance.setStringValue(getApplicationContext(), "long_1", "" + jsonObject1.getString("param7"));
                                Log.d("TAG", "onResponse: " + response);
//                                stringLatitude = jsonObject1.getString("param6");
//                                stringLongitude = jsonObject1.getString("param7");
//                                SaveInstrattionData();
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
                    errorMessage = "Connection TimeOut! Please check your internet connection.";
                }
//                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> map = new HashMap<>();
                map.put("deviceid", "220712977");
                map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(), "authenticationkey"));
                map.put("tocken", Preferance.getStringValue(getApplicationContext(), "token"));
                return map;
            }
        };
        queue.add(stringRequest);
    }
}
