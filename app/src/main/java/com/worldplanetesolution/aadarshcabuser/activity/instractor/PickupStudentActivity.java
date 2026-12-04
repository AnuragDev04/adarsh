package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.IDD;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID1;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.Contract.Tracking_Api_getvehicledatawithdeviceid_new;
import static com.worldplanetesolution.aadarshcabuser.utils.Contract.Tracking_Api_token_auth_new;
import static com.worldplanetesolution.aadarshcabuser.utils.ImageUtil.printLog;

import static java.security.AccessController.getContext;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.animation.ValueAnimator;
import android.app.ProgressDialog;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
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
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.worldplanetesolution.DeleteActivity;
import com.worldplanetesolution.aadarshcabuser.AnimationUtils;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.MapUtils;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.AllListModel;
import com.worldplanetesolution.aadarshcabuser.model.AuthModel;
import com.worldplanetesolution.aadarshcabuser.model.GpsModel;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.model.SameModel;
import com.worldplanetesolution.aadarshcabuser.model.SaveLatLongsModel;
import com.worldplanetesolution.aadarshcabuser.model.VehicleDeviceIdModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.LocationUtil;
import com.worldplanetesolution.aadarshcabuser.utils.MultipartRequest;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyMultipartRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;


public class PickupStudentActivity extends AppCompatActivity {
    private GoogleMap googleMap;
    SupportMapFragment mapFragment;
    Marker marker;
    private boolean isMarkerRotating = false;
    ArrayList<LatLng> listOfPoints = new ArrayList<>();
    int currentPt = 0;
    LatLng finalPosition;
    Marker mMarker;
    TextView text_id;
    LocationUtil location = null;
    private Polyline grayPolyline = null;
    private Polyline blackPolyline = null;
    private PolylineOptions polylineOptions;
    private PolylineOptions blackPolylineOptions;
    private Marker originMarker = null;
    private Marker destinationMarker = null;
    ArrayList<LatLng> locationList = new ArrayList<>();
    double lat = 0.0;
    double longs = 0.0;
    double end_lat = 0.0;
    double end_longs = 0.0;
    public static final String Tracking_Api_token_auth = "http://103.177.225.87/indshareddata/getauthentication";
    public static final String Tracking_Api_getvehicledatawithdeviceid = "http://103.177.225.87/indshareddata/getvehicledatawithdeviceid";
    public static final String username = "Adarshds";
    public static final String password = "adarsh@ds68";
    String token = "";
    String auth = "";
    Handler handler = null;
    Runnable runnable;

    String Start_Date_time = "";
    String Start_time = "";

    String user_id, vehical_id;
    private TextView otp_text, otp_1, otp_2, otp_3, otp_4, otp_5, otp_6, skilometer, sName, smobile, sAddress, sBalance, sClass;

    Button sSendOTP, sStartTip, sStartTip1, sEndTip, sStopSound;
    EditText edit_otp;
    LinearLayoutCompat ll_otp, ll_kilo;
    ArrayList<SaveLatLongsModel> saveLatLongsModels = new ArrayList<>();
    JSONArray details = new JSONArray();
    ProgressDialog progressDialog = null;
    String userId = "";
    SQLiteDataHelpers db;
    final double[] dist_value = {0.0};
    double start_lat = 0.0;
    double start_long = 0.0;
    TextView text_km;
    boolean status = false;
    String lat1 = "";
    String long1 = "";
    private GoogleApiClient googleApiClient;
    LocationRequest locationRequest;
    final static int REQUEST_LOCATION = 199;
    TextView tvlat, tvlong;
    Location location1;
    String deviceId, deviceNo, date, name, latt, longg, status_val, direction1, tocken1, authkey1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pickup_student);

        Bundle bundle = getIntent().getExtras();
        user_id = bundle.getString("user_id");
        vehical_id = bundle.getString("vehical_id");

        db = new SQLiteDataHelpers(this);
        final HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        progressDialog = new ProgressDialog(this);


        setUpMapIfNeeded();
        text_id = findViewById(R.id.text_id1);
        //new location details
        listOfPoints.add(new LatLng(30.701623, 76.684220));
        listOfPoints.add(new LatLng(30.702486, 76.685487));
        listOfPoints.add(new LatLng(30.703135, 76.684891));
        listOfPoints.add(new LatLng(30.703256, 76.685000));
        listOfPoints.add(new LatLng(30.703883, 76.685941));
        listOfPoints.add(new LatLng(30.703413, 76.685190));
        getAuthToken();

//        getData1();

        sName = findViewById(R.id.sName);
        smobile = findViewById(R.id.smobile);
        sAddress = findViewById(R.id.sAddress);
        sBalance = findViewById(R.id.sBalance);
        sClass = findViewById(R.id.sClass);
        ll_otp = findViewById(R.id.ll_otp);
        skilometer = findViewById(R.id.skilometer);
        edit_otp = findViewById(R.id.edit_otp);
        sStartTip = findViewById(R.id.sStartTip);
        sEndTip = findViewById(R.id.sEndTip);

        ll_kilo = findViewById(R.id.ll_kilo);

        sStopSound = findViewById(R.id.sStopSound);

        StudentDetails();

        AppCompatImageView images = findViewById(R.id.images);
        images.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handler.removeCallbacks(runnable);
                finish();
            }
        });

        new Handler().postDelayed(new Runnable() {

// Using handler with postDelayed called runnable run method

            @Override

            public void run() {

                getAuthToken();

            }

        }, 5000);

//        location=new LocationUtil(SecondActivity.this, new locationListener() {
//            @Override
//            public void locationResponse(LocationResult response) {
//                // refresh current location
//                 lat=response.getLastLocation().getLatitude();
//                 longs=response.getLastLocation().getLongitude();
//                Log.d("TAG", "displayLocation: "+lat+","+ longs);
////                        displayLocation();
//                LatLng latLng1 = new LatLng(lat,longs);
//                Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
//                targetLocation.setLatitude(lat);
//                targetLocation.setLongitude(longs);
//                locationList.add(latLng1);
////                showPath(locationList);
////                animateMarkerNew(targetLocation, mMarker);
//                updateCarLocation(targetLocation,latLng1,mMarker);
//
//            }
//        });

        sStopSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getSound(0);
            }
        });


        sStartTip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getAuthToken();
             /*   if (edit_otp.getText().toString().trim().isEmpty()) {
                    edit_otp.setError("Please Enter OTP");
                    edit_otp.requestFocus();
                } else if (edit_otp.getText().toString().trim().length() < 4) {
                    edit_otp.setError("OTP Minimum 4 Digit");
                    edit_otp.requestFocus();

                } else {
                    sendOTP(edit_otp.getText().toString().trim());
                    edit_otp.setText("");
                    ll_otp.setVisibility(View.GONE);
                    sEndTip.setVisibility(View.VISIBLE);
                    ll_kilo.setVisibility(View.VISIBLE);
                    //handlerMethod(1);

                }*/
            }
        });

        sEndTip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                DateFormat df = new SimpleDateFormat("h:mm a");
                String date = df.format(Calendar.getInstance().getTime());
                Log.d("TAG", "onCreate: TEST = " + date);


                getAuthToken1();

                ll_otp.setVisibility(View.VISIBLE);
                sEndTip.setVisibility(View.GONE);
                ll_kilo.setVisibility(View.GONE);
            }
        });



        /*sStartTip1 = findViewById(R.id.sStartTip1);
        sStartTip1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startPoints();
                //startPoints1();
            }
        });*/


    }

    private void getAuthToken1() {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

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
//                                if(value == 0) {
//                                    value = 1;
//                                if (value == 0) {
                                getEnd();
//                                }
//                                getData1();
//                                }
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

    private void getEnd() {
        progressDialog = new ProgressDialog(PickupStudentActivity.this);
        progressDialog.setMessage("Please Wait...");
        progressDialog.show();
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        String end_date_time = "" + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + " " + new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Tracking_Api_getvehicledatahistory,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        JSONObject obj = null;
                        Log.d("TAG", "onResponse: Milind = " + response.toString());
                        try {
                            obj = new JSONObject(response);
                            Log.d("TAG", "onResponse: Milind = " + obj.toString());
//                            dialog.dismiss();
//                            JSONObject obj = new JSONObject(response);
//                            Log.d("TAG", "onResponse: Milind = "+response.toString());
                            if (obj.getBoolean("status") == true) {


                                JSONObject jsonObject = obj.optJSONObject("entity");
                                JSONArray jsonArray1 = jsonObject.getJSONArray("details");

                                for (int i = 0; i < jsonArray1.length(); i++) {
                                    JSONObject jsonObject1 = jsonArray1.getJSONObject(i);
                                    SaveLatLongsModel saveLatLongsModel = new SaveLatLongsModel();
                                    saveLatLongsModel.setLat(jsonObject1.getString("param6"));
                                    saveLatLongsModel.setLongs(jsonObject1.getString("param7"));

                                    saveLatLongsModels.add(saveLatLongsModel);
                                    JSONObject jsonObject2 = new JSONObject();
                                    jsonObject2.put("lat", jsonObject1.getString("param6"));
                                    jsonObject2.put("longs", jsonObject1.getString("param7"));

                                    details.put(jsonObject2);

                                }
                                SaveInstrattionData();
                            } else {
                                progressDialog.dismiss();
                                Toast.makeText(getApplicationContext(), "Not Data Save", Toast.LENGTH_SHORT).show();
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
//                progressDialog.dismiss();

                getEnd();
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
                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> map = new HashMap<>();
                map.put("deviceid", Preferance.getStringValue(getApplicationContext(), "device_id"));
                map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(), "authenticationkey"));
                map.put("tocken", Preferance.getStringValue(getApplicationContext(), "token"));
//                map.put("fromdatetime", Start_Date_time);
//                map.put("todatetime",end_date_time);
                map.put("fromdatetime", Start_Date_time);
                map.put("todatetime", "" + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + " " + new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date()));

                Log.d("TAG", "getHeaders: " + map);
                return map;
            }
        };
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(5000,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        queue.add(stringRequest);
    }

    private void sendOTP(String otpno) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", user_id);
        hashMap.put("driverOtp", otpno);
        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.BASE_URL + Contract.OTP_Instrautor,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("FFFF", "onResponse: " + response);
                        try {
                            if (response.getString("status").contains("1")) {

                                edit_otp.setText("");
                                ll_otp.setVisibility(View.GONE);
                                sEndTip.setVisibility(View.VISIBLE);
                                ll_kilo.setVisibility(View.VISIBLE);
//                                status = true;
                                DateFormat df = new SimpleDateFormat("h:mm a");
                                String date = df.format(Calendar.getInstance().getTime());
                                Log.d("TAG", "onCreate: TEST = " + date);
                                Start_Date_time = "" + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + " " + new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
                                Start_time = "" + date;
                                Log.d("TAG", "onCreate: Start Date = " + Start_Date_time);
//                                JSONObject object = response.getJSONObject("Data");

                                status = true;
//                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
//                                        .thumbnail(0.5f)
//                                        .into(iv);
                            } else {
                                status = false;
                                ll_otp.setVisibility(View.VISIBLE);
                                sEndTip.setVisibility(View.GONE);
                                ll_kilo.setVisibility(View.GONE);
                                Toast.makeText(getApplicationContext(), "" + response.getString("message").toString().toUpperCase(), Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            status = false;
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.i("TAG", "onErrorResponse: " + error);
            }
        });
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
    }

    private void setUpMapIfNeeded() {
        if (mapFragment == null) {
            mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);

            if (mapFragment != null) {
                mapFragment.getMapAsync(new OnMapReadyCallback() {
                    @Override
                    public void onMapReady(GoogleMap googleMap) {
                        loadMap(googleMap);
                    }
                });
            }
        }
    }

    private void showDefaultLocationOnMap(LatLng latLng) {
        moveCamera(latLng);
        animateCamera(latLng);
        mMarker = addCarMarkerAndGet(latLng);
    }

    private void moveCamera(LatLng latLng) {
        googleMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
    }

    private void loadMap(GoogleMap map) {
        googleMap = map;

//        mMarker = googleMap.addMarker(new MarkerOptions().position(new LatLng(30.701623, 76.684220)).icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_car)));


//        LatLng latLng = new LatLng(30.701623, 76.684220);
        LatLng latLng = new LatLng(lat, longs);
        showDefaultLocationOnMap(latLng);

        handler = new Handler();
        //Code to move car along static latitude and longitude
        runnable = new Runnable() {
            @Override
            public void run() {
                getData1();
                handler.postDelayed(this, 1000);
            }
        };
        handler.postDelayed(runnable, 1000);


    }


    private void updateCarLocation(final Location destination, LatLng latLng, Marker marker) {
        LatLng currentLatLng = marker.getPosition();
        LatLng previousLatLng = new LatLng(destination.getLatitude(), destination.getLongitude());
        if (mMarker == null) {
            Log.d("TAG", "updateCarLocation: 1   " + latLng);
            mMarker = addCarMarkerAndGet(latLng);
        }
        if (previousLatLng == null) {
            currentLatLng = latLng;
            previousLatLng = currentLatLng;
            Log.d("TAG", "updateCarLocation: 2   " + latLng);
            mMarker.setPosition(currentLatLng);
            mMarker.setAnchor(0.5f, 0.5f);
            animateCamera(currentLatLng);
//            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 18.0f));

        } else {

            final LatLng endPosition = marker.getPosition();
            final LatLng startPosition = new LatLng(destination.getLatitude(), destination.getLongitude());

            ValueAnimator valueAnimator = AnimationUtils.carAnimator();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (startPosition != null && endPosition != null) {
                        int multiplier = (int) valueAnimator.getAnimatedFraction();
                        LatLng nextLocation = new LatLng(multiplier * startPosition.latitude + (1 - multiplier) * endPosition.latitude,
                                multiplier * startPosition.longitude + (1 - multiplier) * endPosition.longitude);
                        mMarker.setPosition(nextLocation);
                        float rotation = MapUtils.getRotation(endPosition, startPosition);
                        if (!(rotation == 0.0)) {
                            mMarker.setRotation(rotation);
                        }
                        mMarker.setAnchor(0.5f, 0.5f);
                        animateCamera(nextLocation);
//                        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(startPosition, 17.0f));

//                        addCarMarkerAndGet(nextLocation);
                    }
                }
            });

//            valueAnimator.addListener(new AnimatorListenerAdapter() {
//                @Override
//                public void onAnimationEnd(Animator animation) {
//                    super.onAnimationEnd(animation);
//
//                    if (mMarker != null) {
////                     mMarker.remove();
//                    }
////                     mMarker = googleMap.addMarker(new MarkerOptions().position(endPosition).icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_car)));
//
//                }
//            });
            valueAnimator.start();
//            }else{
//                Log.d("TAG", "updateCarLocation: 4   "+latLng);
//                currentLatLng = latLng;
//                previousLatLng = currentLatLng;
////                Log.d("TAG", "updateCarLocation: 2   "+latLng);
//                movingCabMarker.setPosition(currentLatLng);
//                movingCabMarker.setAnchor(0.5f, 0.5f);
//                animateCamera(currentLatLng);
//                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16.0f));
//            }
        }

//        if (movingCabMarker == null) {
//            movingCabMarker = addCarMarkerAndGet(latLng);
//        }
//        if (previousLatLng == null) {
//            currentLatLng = latLng;
//            previousLatLng = currentLatLng;
//
//            movingCabMarker.setPosition(currentLatLng);
//            movingCabMarker.setAnchor(0.5f, 0.5f);
//            animateCamera(currentLatLng);
//            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16.0f));
////            addCarMarkerAndGet(currentLatLng);
//        } else {
//            previousLatLng = currentLatLng;
//            currentLatLng = latLng;
//
//            ValueAnimator valueAnimator = AnimationUtils.carAnimator();
//            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
//                @Override
//                public void onAnimationUpdate(ValueAnimator valueAnimator) {
//                    if (currentLatLng != null && previousLatLng != null) {
//                        int multiplier = (int) valueAnimator.getAnimatedFraction();
//                        LatLng nextLocation = new LatLng(multiplier * currentLatLng.latitude + (1 - multiplier) * previousLatLng.latitude,
//                                multiplier * currentLatLng.longitude + (1 - multiplier) * previousLatLng.longitude);
//                        movingCabMarker.setPosition(nextLocation);
//                        float rotation = MapUtils.getRotation(previousLatLng, currentLatLng);
//                        if (!(rotation == 0.0)) {
//                            movingCabMarker.setRotation(rotation);
//                        }
//                        movingCabMarker.setAnchor(0.5f, 0.5f);
//                        animateCamera(nextLocation);
//                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16.0f));
//
////                        addCarMarkerAndGet(nextLocation);
//                    }
//                }
//            });
//            valueAnimator.start();
//
//        }
    }

    private Marker addCarMarkerAndGet(LatLng latLng) {
        BitmapDescriptor descriptorFactory = BitmapDescriptorFactory.fromBitmap(MapUtils.getCarBitmap(getApplicationContext()));
        return googleMap.addMarker(new MarkerOptions().position(latLng).flat(true).icon(descriptorFactory));
    }

    private void showPath(ArrayList<LatLng> latLngList) {
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        for (LatLng latLng : latLngList) {
            builder.include(latLng);
        }
        LatLngBounds bounds = builder.build();
        googleMap.animateCamera(CameraUpdateFactory.newLatLngBounds(bounds, 2));

        polylineOptions = new PolylineOptions();
//        polylineOptions.color(Color.GRAY);
//        polylineOptions.width(5f);
        polylineOptions.addAll(latLngList);
        grayPolyline = googleMap.addPolyline(polylineOptions);

        blackPolylineOptions = new PolylineOptions();
//        blackPolylineOptions.color(Color.BLACK);
//        blackPolylineOptions.width(5f);
        blackPolyline = googleMap.addPolyline(blackPolylineOptions);

        originMarker = addOriginDestinationMarkerAndGet(latLngList.get(0));
        originMarker.setAnchor(0.5f, 0.5f);
        destinationMarker = addOriginDestinationMarkerAndGet(latLngList.get(latLngList.size() - 1));
        destinationMarker.setAnchor(0.5f, 0.5f);

        ValueAnimator polylineAnimator = AnimationUtils.polylineAnimator();
        polylineAnimator.addUpdateListener(valueAnimator ->
                {
                    int percentValue = (int) (valueAnimator.getAnimatedValue());
                    int index = (int) (grayPolyline.getPoints().size()) * (int) (percentValue / 100.0f);
                    blackPolyline.setPoints(grayPolyline.getPoints().subList(0, index));
                }
        );
//        polylineAnimator.addUpdateListener { valueAnimator ->
//                val percentValue = (valueAnimator.animatedValue as Int)
//            val index = (grayPolyline?.points!!.size) * (percentValue / 100.0f).toInt()
//            blackPolyline?.points = grayPolyline?.points!!.subList(0, index)
//        }
        polylineAnimator.start();
    }

    private Marker addOriginDestinationMarkerAndGet(LatLng latLng) {
        BitmapDescriptor bitmapDescriptor =
                BitmapDescriptorFactory.fromBitmap(MapUtils.getOriginDestinationMarkerBitmap());
        return googleMap.addMarker(
                new MarkerOptions().position(latLng).flat(true).icon(bitmapDescriptor)
        );
    }

    private void animateCamera(LatLng latLng) {
        CameraPosition cameraPosition = new CameraPosition.Builder().target(latLng).zoom(16.0f).build();
        googleMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
    }

    private interface LatLngInterpolatorNew {
        LatLng interpolate(float fraction, LatLng a, LatLng b);

        class LinearFixed implements LatLngInterpolatorNew {
            @Override
            public LatLng interpolate(float fraction, LatLng a, LatLng b) {
                double lat = (b.latitude - a.latitude) * fraction + a.latitude;
                double lngDelta = b.longitude - a.longitude;
                // Take the shortest path across the 180th meridian.
                if (Math.abs(lngDelta) > 180) {
                    lngDelta -= Math.signum(lngDelta) * 360;
                }
                double lng = lngDelta * fraction + a.longitude;
                return new LatLng(lat, lng);
            }
        }
    }


    //Method for finding bearing between two points
    private double getBearing(LatLng begin, LatLng end) {
        double PI = 3.14159;
        double lat1 = begin.latitude * PI / 180;
        double long1 = begin.longitude * PI / 180;
        double lat2 = end.latitude * PI / 180;
        double long2 = end.longitude * PI / 180;

        double dLon = (long2 - long1);

        double y = Math.sin(dLon) * Math.cos(lat2);
        double x = Math.cos(lat1) * Math.sin(lat2) - Math.sin(lat1)
                * Math.cos(lat2) * Math.cos(dLon);

        double brng = Math.atan2(y, x);

        brng = Math.toDegrees(brng);
        brng = (brng + 360) % 360;

        return brng;

//        double lat = Math.abs(begin.latitude - end.latitude);
//        double lng = Math.abs(begin.longitude - end.longitude);
//
//        if (begin.latitude < end.latitude && begin.longitude < end.longitude)
//            return (float) (Math.toDegrees(Math.atan(lng / lat)));
//        else if (begin.latitude >= end.latitude && begin.longitude < end.longitude)
//            return (float) ((90 - Math.toDegrees(Math.atan(lng / lat))) + 90);
//        else if (begin.latitude >= end.latitude && begin.longitude >= end.longitude)
//            return (float) (Math.toDegrees(Math.atan(lng / lat)) + 180);
//        else if (begin.latitude < end.latitude && begin.longitude >= end.longitude)
//            return (float) ((90 - Math.toDegrees(Math.atan(lng / lat))) + 270);
//        return -1;
    }

    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        location.onRequestPermissionResult(requestCode, permissions, grantResults);
    }

    protected void onResume() {
        super.onResume();
//        location.initializeLocation();
    }

    protected void onStop() {
        super.onStop();
//        location.stopUpdateLocation();
    }


    public void onConnected(@Nullable Bundle bundle) {

    }

    public void onConnectionSuspended(int i) {

    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }

    /* public void getData1() {
         RequestQueue queue = Volley.newRequestQueue(getApplicationContext());


 //        Map<String, String> params = new HashMap<>();
 //        params.put("username",username);
 //        params.put("password", password);
 //        final String mRequestBody = new JSONObject(params).toString();

         StringRequest stringRequest = new StringRequest(Request.Method.POST, Tracking_Api_getvehicledatawithdeviceid_new,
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
                                 Log.d("TAG", "onResponse: " + response);
                                 String stringLatitude = jsonObject1.getString("param6");
                                 String stringLongitude = jsonObject1.getString("param7");

                                 text_id.setText("Status = " + jsonObject1.getString("param5"));


                                 double lat = Double.parseDouble(stringLatitude);
                                 double longs = Double.parseDouble(stringLongitude);
                                 Log.d("TAG", "displayLocation: " + lat + "," + longs);
 //                        displayLocation();
                                 LatLng latLng1 = new LatLng(lat, longs);
                                 Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
                                 targetLocation.setLatitude(lat);
                                 targetLocation.setLongitude(longs);
                                 locationList.add(latLng1);
 //                        showPath(locationList);
 //                        animateMarkerNew(targetLocation, mMarker);
                                 if (lat != end_lat) {
                                     end_lat = lat;
                                     if (jsonObject1.getString("param5") != "OFF") {
                                         updateCarLocation(targetLocation, latLng1, mMarker);
                                         if (status == true) {

                                             LatlngCalc(latLng1);
                                         }
                                     }
                                 }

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

                 getAuthToken();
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
                 map.put("deviceid", Preferance.getStringValue(getApplicationContext(), "device_id"));
                 map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(), "authenticationkey"));
                 map.put("tocken", Preferance.getStringValue(getApplicationContext(), "token"));
                 Log.d("TAG", "getHeaders: " + map);
                 return map;
             }
         };
         queue.add(stringRequest);
     }*/
    public void getData1() {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Tracking_Api_getvehicledatawithdeviceid_new,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            Log.d("TAG", "onResponse: " + response);
                            JSONObject obj = new JSONObject(response);
                            if (obj.getBoolean("status") == true) {
                                Log.d("TAG", "onResponse: " + response);
                                JSONObject jsonObject = obj.getJSONObject("entity");
                                JSONArray jsonArray = jsonObject.getJSONArray("details");
                                JSONObject jsonObject1 = jsonArray.getJSONObject(0);

                                // Log and extract the necessary parameters
                                Log.d("TAG", "onResponse: lat = " + jsonObject1.getString("param6"));
                                Log.d("TAG", "onResponse: long = " + jsonObject1.getString("param7"));

                                String param1 = jsonObject1.getString("param1");
                                String param2 = jsonObject1.getString("param2");
                                String param3 = jsonObject1.getString("param3");
                                String param4 = jsonObject1.getString("param4");
                                String param5 = jsonObject1.getString("param5");
                                String param6 = jsonObject1.getString("param6");
                                String param7 = jsonObject1.getString("param7");
                                String param8 = jsonObject1.getString("param8");
                                String param9 = jsonObject1.getString("param9");
                                String param10 = jsonObject1.getString("param10");
                                int rowno = jsonObject1.getInt("rowno");

                                // Store the parameters using shared preferences
                                MyApplication.getInstance().addToSharedPreference("param1", param1);
                                MyApplication.getInstance().addToSharedPreference("param2", param2);
                                MyApplication.getInstance().addToSharedPreference("param3", param3);
                                MyApplication.getInstance().addToSharedPreference("param4", param4);
                                MyApplication.getInstance().addToSharedPreference("param5", param5);
                                MyApplication.getInstance().addToSharedPreference("param6", param6);
                                MyApplication.getInstance().addToSharedPreference("param7", param7);
                                MyApplication.getInstance().addToSharedPreference("param8", param8);
                                MyApplication.getInstance().addToSharedPreference("param9", param9);
                                MyApplication.getInstance().addToSharedPreference("param10", param10);
                                MyApplication.getInstance().addToSharedPreference("rowno", String.valueOf(rowno));

                                // Update UI elements
                                text_id.setText("Status = " + param5);

                                double lat = Double.parseDouble(param6);
                                double longs = Double.parseDouble(param7);
                                Log.d("TAG", "displayLocation: " + lat + "," + longs);

                                LatLng latLng1 = new LatLng(lat, longs);
                                Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
                                targetLocation.setLatitude(lat);
                                targetLocation.setLongitude(longs);
                                locationList.add(latLng1);

                                if (lat != end_lat) {
                                    end_lat = lat;
                                    if (!param5.equalsIgnoreCase("OFF")) {
                                        updateCarLocation(targetLocation, latLng1, mMarker);
                                        if (status == true) {
                                            LatlngCalc(latLng1);
                                        }
                                    }
                                }
                                saveVehicleGpsData();
                            } else {
                                // Handle the case where status is false
                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                getAuthToken();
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
                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> map = new HashMap<>();
                map.put("deviceid", Preferance.getStringValue(getApplicationContext(), "device_id"));
                map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(), "authenticationkey"));
                map.put("tocken", Preferance.getStringValue(getApplicationContext(), "token"));
                Log.d("TAG", "getHeaders: " + map);
                return map;
            }
        };
        queue.add(stringRequest);
    }


    public void getAuthToken() {
//        String Tracking_Api_token_auth = "https://track.indtrack.com/indshareddata/getauthentication";
//        String Tracking_Api_getvehicledatawithdeviceid = "https://track.indtrack.com/indshareddata/getvehicledatawithdeviceid";

        String username = "Adarshds";
        String password = "adarsh@ds68";
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());


//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Tracking_Api_token_auth_new,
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
//                                Preferance.setStringValue(getContext(),"token",jsonObject.getString("tocken"));
//                                Preferance.setStringValue(getContext(),"authenticationkey",jsonObject.getString("authenticationkey"));
                                Log.d("TAG", "onResponse: Token = " + jsonObject.getString("tocken"));
                                Log.d("TAG", "onResponse: Auth = " + jsonObject.getString("authenticationkey"));
                                token = "" + jsonObject.getString("tocken").toString();
                                auth = "" + jsonObject.getString("authenticationkey").toString();
//                                Toast.makeText(getApplicationContext(), "Login Successfully", Toast.LENGTH_SHORT).show();
//                                getData1();
//                                Intent intent = new Intent(getApplicationContext(),SecondActivity.class)
//                                        .putExtra("auth",""+jsonObject.getString("authenticationkey"))
//                                        .putExtra("token",""+jsonObject.getString("tocken"));
//                                startActivity(intent);
//                                if (value == 0) {
//                                    getEnd();
//                                }
                                getData1();
                            } else {
                                String msg = obj.getString("responsemessage");
                                if (msg.equals("Session Expired!")) {
                                    getAuthToken();
                                }
                                Toast.makeText(getApplicationContext(), "Invalid Username  or Password", Toast.LENGTH_SHORT).show();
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
                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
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

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        handler.removeCallbacks(runnable);
        finish();
    }

    private void StudentDetails() {
        ProgressDialog progressDialog = new ProgressDialog(PickupStudentActivity.this);
        progressDialog.setMessage("Loading...");
        progressDialog.show();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", user_id);

        Log.d("TAG", "StudentDetails: " + user_id + "    " + Contract.STUDENT_DETAILS);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST, Contract.STUDENT_DETAILS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("FFFF", "onResponse: " + response);
                        try {
                            progressDialog.dismiss();
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
                                sName.setText(object.getString("full_name"));
                                smobile.setText("" + object.getString("mobile"));
                                sAddress.setText(object.getString("address"));
                                sBalance.setText("" + object.getString("bal_amt"));
                                sClass.setText("" + object.getString("attended_classes"));
//                                showMovingCab(1);
//                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
//                                        .thumbnail(0.5f)
//                                        .into(iv);
                            } else {
                                Toast.makeText(getApplicationContext(), "" + response.getString("Data").toString(), Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                progressDialog.dismiss();
                Log.i("TAG", "onErrorResponse: " + error);
            }
        });
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
    }

    private void SaveInstrattionData() {
        DateFormat df = new SimpleDateFormat("h:mm a");
        String date = df.format(Calendar.getInstance().getTime());
        Log.d("TAG", "onCreate: TEST = " + date);
        String end_date_time = "" + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + " " + new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
//        Map<String, String> params = new HashMap<>();
//        params.put("instructor_id", userId);
//        params.put("purpose_id", vehical_id);
//        params.put("student_id", studentId);
//        params.put("start_time", Start_time);
//        params.put("end_time", date);
//        params.put("vehical_id", vehical_id);
//        params.put("details", ""+saveLatLongsModels.toString());
//
//        Log.d("TAG", "SaveInstrattionData: "+params.toString());

        try {
//    ArrayList< HashMap < String,String> > list =  new ArrayList<>();
//    list.add(saveLatLongsModels);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("instructor_id", userId);
            jsonObject.put("purpose_id", Preferance.getStringValue(getApplicationContext(), "purpose"));
            jsonObject.put("student_id", user_id);
            jsonObject.put("start_time", Start_time);
            jsonObject.put("end_time", date);
            jsonObject.put("vehical_id", vehical_id);

//    JSONArray jsonArray = new JSONArray(saveLatLongsModels);
            jsonObject.put("details", details);


            Log.d("TAG", "SaveInstrattionData: " + jsonObject.toString());

            JsonObjectRequest jsonRequest = new JsonObjectRequest(
                    Request.Method.POST, Contract.SaveData,
                    jsonObject,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
//                        ManageData(response);
                            Log.d("TAG", "Response = " + response.toString());
                            progressDialog.dismiss();
//                            String value = ""+response["success"];
//                            if (value.equal("1")) {
                            Toast.makeText(getApplicationContext(), "Data Save", Toast.LENGTH_SHORT).show();
                            status = false;
//                            }else{
//                                Toast.makeText(getApplicationContext(),""+ response["message"],Toast.LENGTH_SHORT).show();
//                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            progressDialog.dismiss();
                            Log.d("TAG", "onErrorResponse: Save Inst = " + error.getMessage());
                        }
                    }
            );
            jsonRequest.setRetryPolicy(new DefaultRetryPolicy(5000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);

        } catch (JSONException e) {
            e.printStackTrace();
        }

//
//        JSONObject parameters = new JSONObject(params);

    }


    private void LatlngCalc(LatLng latLng) throws JSONException {

        Log.d("TAG", "LatlngCalc: " + latLng.latitude + " , " + latLng.longitude);

        if (end_longs == 0.0) {
            start_lat = latLng.latitude;
            start_long = latLng.longitude;
            skilometer.setText("0 KM");
        }
//        else{

        end_lat = latLng.latitude;
        end_longs = latLng.longitude;


        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        String url = "https://maps.googleapis.com/maps/api/distancematrix/json?origins=" + start_lat + "," + start_long + "&destinations=" + end_lat + "," + end_longs + "&mode=driving&" +
                "language=en-EN&sensor=false&key=AIzaSyCa_pdM3D1rHhsMtnyhtRA5UCziJ_NFGaU";

        Log.d("TAG", "LatlngCalc: url == " + url);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                // Log.d("res","reponse = "+response);
                try {
                    JSONObject object = new JSONObject(response);
                    JSONArray row = object.getJSONArray("rows");
                    Log.d("Row", " Rows = " + row);
                    JSONObject element = row.getJSONObject(0);
                    Log.d("Elemtnts ", " Elements = " + element);
                    JSONArray ele = element.getJSONArray("elements");
                    Log.d("Elemtnts ", " Elements  jkfjskjf = " + ele);
                    JSONObject dist = ele.getJSONObject(0);
                    JSONObject dur = ele.getJSONObject(0);
                    Log.d("Distance ", " Distance = " + dist);

//                           JSONArray distArray = dist.getJSONArray("distance");
//                            Log.d("Distance "," Distance Array = "+dur);
                    JSONObject ditObject = dist.getJSONObject("distance");
                    JSONObject durObject = dur.getJSONObject("duration");

                    Log.d("TAG", "DISTANCE  : " + ditObject.getString("text").split(" ")[0]);
                    if (ditObject.getString("text").split(" ")[1].equals("m")) {
                        double value = Double.parseDouble(ditObject.getString("text").toString().split(" ")[0]) / 1000;
                        dist_value[0] = dist_value[0] + value;
                        Log.d("TAG", "value meter " + value);
                    } else {
                        Log.d("TAG", "value meter " + Double.parseDouble(ditObject.getString("text").toString().split(" ")[0]));
                        dist_value[0] = dist_value[0] + Double.parseDouble(ditObject.getString("text").toString().split(" ")[0]);
                    }
                    NumberFormat formatter = new DecimalFormat("#0.000");
                    skilometer.setText("" + formatter.format(dist_value[0]) + " KM");

                    Log.d("TAG ", " Distance Array = " + dist_value[0]);

                    if (dist_value[0] >= 5) {

                        getSound(1);

                    } else {
                        getSound(0);
                    }

//                    Log.d("dur "," dur Array = "+durObject);
//                            tv_distance.setText("Distance :: "+ditObject.getString("text"));
//                            tv_time.setText("Time :: "+durObject.getString("text"));
                    //  Log.d("TAG","Dts = "+distArray);

//                            JSONObject row =object.getJSONObject("rows");
//                            JSONArray elem = row.getJSONArray("elements");
//                            Log.d("TAG","Elements = "+elem);
//                            JSONObject element = row.getJSONObject("");
//                            JSONObject distance = element.getJSONObject("distance");
//                            String distances = distance.getString("text");
//                            Log.d("TAG"," Distance = "+distances);
                    start_lat = end_lat;
                    start_long = end_longs;
                } catch (JSONException e) {
                    e.printStackTrace();
                } catch (NullPointerException e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        });
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(5000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
        requestQueue.add(stringRequest);

//        }

    }

    private void getSound(int i) {

        try {
            Uri notification = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM);
            Ringtone r = RingtoneManager.getRingtone(getApplicationContext(), notification);
            if (i == 1) {
                r.play();
                sStopSound.setVisibility(View.VISIBLE);
            } else {
                r.stop();
                sStopSound.setVisibility(View.GONE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public static double distance(double lat1, double lat2, double lon1,
                                  double lon2, double el1, double el2) {

        final int R = 6371; // Radius of the earth

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distance = R * c * 1000; // convert to meters

        double height = el1 - el2;

        distance = Math.pow(distance, 2) + Math.pow(height, 2);

        return Math.sqrt(distance);
    }

    /* Done for testing purpose*/


    private void saveVehicleGpsData() {
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("instructor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID1));
            requestJson.put("student_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            requestJson.put("param1", MyApplication.getInstance().getFromSharedPreference("param1"));
            requestJson.put("param2", MyApplication.getInstance().getFromSharedPreference("param2"));
            requestJson.put("param3", MyApplication.getInstance().getFromSharedPreference("param3"));
            requestJson.put("param4", MyApplication.getInstance().getFromSharedPreference("param4"));
            requestJson.put("param5", MyApplication.getInstance().getFromSharedPreference("param5"));
            requestJson.put("param6", MyApplication.getInstance().getFromSharedPreference("param6"));
            requestJson.put("param7", MyApplication.getInstance().getFromSharedPreference("param7"));
            requestJson.put("param8", MyApplication.getInstance().getFromSharedPreference("param8"));
            requestJson.put("param9", MyApplication.getInstance().getFromSharedPreference("param9"));
            requestJson.put("param10", MyApplication.getInstance().getFromSharedPreference("param10"));
            requestJson.put("rowno", MyApplication.getInstance().getFromSharedPreference("rowno"));
           /* requestJson.put("param1", "220712977");
            requestJson.put("param2","MH32AH1068");
            requestJson.put("param3", "07-Aug-2024 10:37:02 AM");
            requestJson.put("param4", "Adarsh Driving school");
            requestJson.put("param5", "OFF");
            requestJson.put("param6", "21.09689");
            requestJson.put("param7", "78.97884");
            requestJson.put("param8","0");
            requestJson.put("param9", "valid");
            requestJson.put("param10", "North Eas");
            requestJson.put("rowno", "1");*/
            new NetworkRequestUtil(this).postData(Contract.SaveVehicleGpsData, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    GpsModel getList = new Gson().fromJson(response.toString(), GpsModel.class);
                    if (getList.getSuccess() == 1) {
                        if (getList != null) {
                            Toast.makeText(PickupStudentActivity.this, "Data Saved", Toast.LENGTH_SHORT).show();
                            //gotoHome();
                            //MyApplication.getInstance().addToSharedPreference(IDD, getList.getResult());

                        } else if (getList == null) {
                            Toast.makeText(PickupStudentActivity.this, "Data not Saved", Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onError(VolleyError error) {

                }

            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}