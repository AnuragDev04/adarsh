package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;

import android.animation.ValueAnimator;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.location.Location;
import android.location.LocationManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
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
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapFragment;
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
import com.worldplanetesolution.aadarshcabuser.AnimationUtils;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.SaveLatLongsModel;
import com.worldplanetesolution.aadarshcabuser.tracking.MapUtils;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.LocationUtil;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DriverInstActivity extends AppCompatActivity implements OnMapReadyCallback {
    GoogleMap googleMap;
    LatLng defaultLocation;
    Marker originMarker = null;
    Marker destinationMarker = null;
    Marker movingCabMarker = null;
    LatLng previousLatLng = null;
    LatLng currentLatLng = null;
    Handler handler = null;
    Runnable runnable;
    MapFragment mapFragment = null;

    Polyline grayPolyline = null;
    Polyline blackPolyline = null;
    PolylineOptions polylineOptions;
    PolylineOptions blackPolylineOptions;

    double lat = 0.0;
    double longs = 0.0;
    double end_lat = 0.0;
    double end_longs = 0.0;

    ArrayList<LatLng> lngArrayList = null;

    String studentId = "", vehical_id = "";
    String userId = "";
    SQLiteDataHelpers db;

    boolean status = false;

    String Start_Date_time = "";
    String Start_time = "";
    ArrayList<SaveLatLongsModel> saveLatLongsModels = new ArrayList<>();

//    final double dist_value = {0.0};

    private TextView otp_text, otp_1, otp_2, otp_3, otp_4, otp_5, otp_6, skilometer, sName, smobile, sAddress, sBalance, sClass;

    Button sSendOTP, sStartTip, sEndTip, sStopSound;
    EditText edit_otp;

    LinearLayoutCompat ll_otp, ll_kilo;
    AppCompatImageView images;

    JSONArray details = new JSONArray();
    ProgressDialog progressDialog = null;
    double end_lat1 = 0.0;
    double end_longs1 = 0.0;
    double start_lat = 0.0;
    double start_long = 0.0;
//    private Object dist_value;

    double dist_value = 0.0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_inst);
        getAuthToken(1);
        lngArrayList = new ArrayList<>();
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(DriverInstActivity.this);

        Intent intent = getIntent();
        studentId = intent.getStringExtra("user_id");
        vehical_id = intent.getStringExtra("vehical_id");
        //   Toast.makeText(getApplicationContext(), "Id:" + studentId, Toast.LENGTH_SHORT).show();

//        Start_Date_time = ""+new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date())+" "+new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
//        Log.d("TAG", "onCreate: Start Date = "+Start_Date_time);

        db = new SQLiteDataHelpers(this);
        final HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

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

//        DateFormat df = new SimpleDateFormat("h:mm a");
//        String date = df.format(Calendar.getInstance().getTime());
//        Log.d("TAG", "onCreate: TEST = "+date);

        sStopSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getSound(0);
            }
        });

        sStartTip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edit_otp.getText().toString().trim().isEmpty()) {
//                    Toast.makeText(DriverInstrationActivity.this, "Please Enter Otp", Toast.LENGTH_SHORT).show();
                    edit_otp.setError("Please Enter OTP");
                    edit_otp.requestFocus();
                } else if (edit_otp.getText().toString().trim().length() < 4) {
                    edit_otp.setError("OTP Minimum 4 Digit");
                    edit_otp.requestFocus();
//                    Toast.makeText(DriverInstrationActivity.this, "Otp Minimum 4 Digit", Toast.LENGTH_SHORT).show();
                } else {
                    sendOTP(edit_otp.getText().toString().trim());

//                    edit_otp.setText("");
//                    ll_otp.setVisibility(View.GONE);
//                    sEndTip.setVisibility(View.VISIBLE);
//                    ll_kilo.setVisibility(View.VISIBLE);
//                    handlerMethod(1);

                }
            }
        });

        sEndTip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showMovingCab(0);
                DateFormat df = new SimpleDateFormat("h:mm a");
                String date = df.format(Calendar.getInstance().getTime());
                Log.d("TAG", "onCreate: TEST = " + date);

                getAuthToken(0);
//                getAuthToken(0);
                ll_otp.setVisibility(View.VISIBLE);
                sEndTip.setVisibility(View.GONE);
                ll_kilo.setVisibility(View.GONE);
            }
        });


        images = findViewById(R.id.images);



        images.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    handler.removeCallbacks(runnable);
                    showMovingCab(0);
                    getSound(0);
                }catch(NullPointerException e){
                    e.printStackTrace();
                    finish();
                }
                finish();
            }
        });

        edit_otp.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 4) {
                    sStartTip.setEnabled(true);
                    sStartTip.setClickable(true);
                } else {
                    sStartTip.setEnabled(false);
                    sStartTip.setClickable(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

    }

    public void sendOTP(String otpno) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", studentId);
        hashMap.put("driverOtp", otpno);
        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.OTP_Instrautor,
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
                                status = true;
                                DateFormat df = new SimpleDateFormat("h:mm a");
                                String date = df.format(Calendar.getInstance().getTime());
                                Log.d("TAG", "onCreate: TEST = " + date);
                                Start_Date_time = "" + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + " " + new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
                                Start_time = "" + date;
                                Log.d("TAG", "onCreate: Start Date = " + Start_Date_time);
//                                JSONObject object = response.getJSONObject("Data");


//                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
//                                        .thumbnail(0.5f)
//                                        .into(iv);
                            } else {
                                ll_otp.setVisibility(View.VISIBLE);
                                sEndTip.setVisibility(View.GONE);
                                ll_kilo.setVisibility(View.GONE);
                                Toast.makeText(getApplicationContext(), "" + response.getString("message").toString().toUpperCase(), Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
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

    private void StudentDetails() {
        ProgressDialog progressDialog = new ProgressDialog(DriverInstActivity.this);
        progressDialog.setMessage("Loading...");
        progressDialog.show();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", studentId);

        Log.d("TAG", "StudentDetails: " + studentId + "    " + Contract.STUDENT_DETAILS);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.STUDENT_DETAILS,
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
                                showMovingCab(1);
//                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
//                                        .thumbnail(0.5f)
//                                        .into(iv);
                            }else{
                                Toast.makeText(getApplicationContext(),""+response.getString("Data").toString(),Toast.LENGTH_SHORT).show();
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

    public void moveCamera(LatLng latLng) {
        googleMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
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

    public void animateCamera(LatLng latLng) {
//        CameraPosition cameraPosition = CameraPosition.Builder().target(latLng).zoom(15.5f).build();
        CameraPosition cameraPosition = CameraPosition.builder().target(latLng).zoom(16.0f).build();
        googleMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
    }

//    public Marker addCarMarkerAndGet(LatLng latLng) {
//        BitmapDescriptor bitmapDescriptor = BitmapDescriptorFactory.fromBitmap(MapUtils.getCarBitmap(this));
//        return googleMap.addMarker(new MarkerOptions().position(latLng).flat(true).icon(bitmapDescriptor));
//
//    }


    private Marker addOriginDestinationMarkerAndGet(LatLng latLng) {
        BitmapDescriptor bitmapDescriptor =
                BitmapDescriptorFactory.fromBitmap(MapUtils.getOriginDestinationMarkerBitmap());
        return googleMap.addMarker(
                new MarkerOptions().position(latLng).flat(true).icon(bitmapDescriptor)

        );
    }

    private void showDefaultLocationOnMap(LatLng latLng) {
        moveCamera(latLng);
        animateCamera(latLng);
        movingCabMarker = addCarMarkerAndGet(latLng);
    }


    /**
     * This function is used to draw the path between the Origin and Destination.
     */
    private void showPath(ArrayList<LatLng> latLngList) {
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        for (LatLng latLng : latLngList) {
            builder.include(latLng);
        }
        LatLngBounds bounds = builder.build();
        googleMap.animateCamera(CameraUpdateFactory.newLatLngBounds(bounds, 2));

        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.color(Color.GRAY);
        polylineOptions.width(5f);
        polylineOptions.addAll(latLngList);
        grayPolyline = googleMap.addPolyline(polylineOptions);

        blackPolylineOptions = new PolylineOptions();
        blackPolylineOptions.color(Color.BLACK);
        blackPolylineOptions.width(5f);
        blackPolyline = googleMap.addPolyline(blackPolylineOptions);

        originMarker = addOriginDestinationMarkerAndGet(latLngList.get(0));
        originMarker.setAnchor(0.5f, 0.5f);
        destinationMarker = addOriginDestinationMarkerAndGet(latLngList.get(latLngList.size() - 1));
        destinationMarker.setAnchor(0.5f, 0.5f);

        ValueAnimator polylineAnimator = AnimationUtils.polylineAnimator();
//        polylineAnimator.addUpdateListener { valueAnimator ->;\
//                val percentValue = (valueAnimator.animatedValue as Int)
//            val index = (grayPolyline?.points!!.size) * (percentValue / 100.0f).toInt()
//            blackPolyline?.points = grayPolyline?.points!!.subList(0, index)
//        }
        polylineAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                int percentValue = (int) (animation.getAnimatedValue());
                int index = (int) (grayPolyline.getPoints().size()) * (int) (percentValue / 100.0f);
                blackPolyline.setPoints(grayPolyline.getPoints().subList(0, index));
            }
        });
        polylineAnimator.start();
    }

    /**
     * This function is used to update the location of the Cab while moving from Origin to Destination
     */
    private void updateCarLocation(LatLng latLng) {
//        currentLatLng = movingCabMarker.getPosition();
        if (movingCabMarker == null) {
            movingCabMarker = addCarMarkerAndGet(latLng);
        }
        if (previousLatLng == null) {
            currentLatLng = latLng;
            previousLatLng = currentLatLng;
            movingCabMarker.setPosition(currentLatLng);
            movingCabMarker.setAnchor(0.5f, 0.5f);
            animateCamera(currentLatLng);

        } else {
            previousLatLng = currentLatLng;
            currentLatLng = latLng;
            ValueAnimator valueAnimator = AnimationUtils.carAnimator();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    if (currentLatLng != null && previousLatLng != null) {
                        int multiplier = (int) animation.getAnimatedFraction();
                        LatLng nextLocation = new LatLng(
                                multiplier * currentLatLng.latitude + (1 - multiplier) * previousLatLng.latitude,
                                multiplier * currentLatLng.longitude + (1 - multiplier) * previousLatLng.longitude
                        );
                        movingCabMarker.setPosition(nextLocation);
                        float rotation = MapUtils.getRotation(previousLatLng, currentLatLng);
                        if (!(rotation == 0.0)) {
                            movingCabMarker.setRotation(rotation);
                        }
                        movingCabMarker.setAnchor(0.5f, 0.5f);
                        animateCamera(nextLocation);
                        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16.0f));

                    }
                }
            });
            valueAnimator.start();
        }
    }

    private void showMovingCab(int value) {
        handler = new Handler();

        runnable = new Runnable() {
            @Override
            public void run() {
//                if (index[0] < 1000000){
//                updateCarLocation(cabLatLngList.get(index[0]));
//                handler.postDelayed(runnable, 3000);
                if (value != 0) {
                    try {
                        Log.d("TAG", "run: milind ");
                        getData1();
                    } catch (OutOfMemoryError e) {
                        e.printStackTrace();
                    }
//                   getData1();
                    handler.postDelayed(runnable, 1000);
//                    index[0]++;
//                }else{
//                    handler.removeCallbacks(runnable);
//                    Toast.makeText(getApplicationContext(),"Trip End",Toast.LENGTH_SHORT).show();
//                }
                } else {
                    handler.removeCallbacks(runnable);
                    Toast.makeText(getApplicationContext(), "Trip End", Toast.LENGTH_SHORT).show();
                }
            }
        };
        handler.postDelayed(runnable, 1000);

    }


    @Override
    public void onMapReady(GoogleMap googleMap) {
        this.googleMap = googleMap;
        lngArrayList.add(new LatLng(Double.parseDouble(Preferance.getStringValue(getApplicationContext(), "lat_1")),
                Double.parseDouble(Preferance.getStringValue(getApplicationContext(), "long_1"))));
        defaultLocation = new LatLng(Double.parseDouble(Preferance.getStringValue(getApplicationContext(), "lat_1")), Double.parseDouble(Preferance.getStringValue(getApplicationContext(), "long_1")));
        showDefaultLocationOnMap(defaultLocation);

//        new Handler().postDelayed(Runnable {
//            showPath(MapUtils.getListOfLocations())
//            showMovingCab(MapUtils.getListOfLocations())
//        }, 3000);
//    }
//        showMovingCab(1);

//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                getData1();
//            }
//        },3000);
    }

    public void getData1() {

        try {
            RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

            Log.d("TAG", "getData1: milind Api ");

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
                                JSONObject obj = new JSONObject(response);
                                Log.d("TAG", "onResponse: milind "+response);
                                if (obj.getBoolean("status") == true) {
                                    JSONObject jsonObject = obj.getJSONObject("entity");
                                    JSONArray jsonArray = jsonObject.getJSONArray("details");
                                    JSONObject jsonObject1 = jsonArray.getJSONObject(0);
                                    Log.d("TAG", "onResponse: lat = " + jsonObject1.getString("param6"));
                                    Log.d("TAG", "onResponse: long = " + jsonObject1.getString("param7"));
//
                                    Log.d("TAG", "onResponse: milind 111 " + response);
                                    String stringLatitude = jsonObject1.getString("param6");
                                    String stringLongitude = jsonObject1.getString("param7");


                                    lat = Double.parseDouble(jsonObject1.getString("param6"));
                                    longs = Double.parseDouble(jsonObject1.getString("param7"));   //8788874168
                                    LatLng latLng1 = new LatLng(lat, longs);
                                    Location targetLocation1 = new Location(LocationManager.GPS_PROVIDER);
                                    targetLocation1.setLatitude(lat);
                                    targetLocation1.setLongitude(longs);

//                                Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
//                                targetLocation.setLatitude(lat);
//                                targetLocation.setLongitude(longs);
//
//                                double lat=Double.parseDouble(stringLatitude);
//                                double longs=Double.parseDouble(stringLongitude);
//                                Log.d("TAG", "displayLocation: "+lat+","+ longs);
////                        displayLocation();
////                                LatLng latLng1 = new LatLng(lat,longs);
//                                Location targetLocation1 = new Location(LocationManager.GPS_PROVIDER);
//                                targetLocation1.setLatitude(lat);
//                                targetLocation1.setLongitude(longs);
////                                locationList.add(latLng1);
////                        showPath(locationList);
////                        animateMarkerNew(targetLocation, mMarker);
//                                if(lat!=end_lat) {
//                                    end_lat = lat;
//                                    if(jsonObject1.getString("param5") != "OFF") {
//                                        Log.d("TAG", "onResponse: milind 111 "+jsonObject1.getString("param5"));
//                                        updateCarLocation_new(targetLocation1, latLng1, movingCabMarker);
//                                    }
//                                }


//                locationList.add(latLng1);
//                showPath(locationList);
//                animateMarkerNew(targetLocation, mMarker);

                                    if (end_lat != 0.0 || end_lat != lat) {
                                        end_lat = lat;
                                        end_longs = longs;
                                        if (jsonObject1.getString("param5") != "OFF") {
//                                    lngArrayList.add(new LatLng(lat,longs));
//                                    showPath(lngArrayList);
                                            if (status != false) {
                                                LatlngCalc(latLng1);
                                            }
                                            updateCarLocation_new(targetLocation1, latLng1, movingCabMarker);
//                                    updateCarLocation(latLng1);
                                        }
//                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();

                                    } else {
                                        String msg = obj.getString("responsemessage");
                                        if (msg.equals("Session Expired!")) {
                                            getAuthToken(1);
                                        }
//                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();
                                    }


                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
//                dialog.dismiss();
                    if (lat == 0.0) {
                        lat = Double.parseDouble(Preferance.getStringValue(getApplicationContext(), "lat_1"));
                        longs = Double.parseDouble(Preferance.getStringValue(getApplicationContext(), "long_1"));   //8788874168
                        LatLng latLng1 = new LatLng(lat, longs);
                        Location targetLocation1 = new Location(LocationManager.GPS_PROVIDER);
                        targetLocation1.setLatitude(lat);
                        targetLocation1.setLongitude(longs);
                        updateCarLocation_new(targetLocation1, latLng1, movingCabMarker);
                    } else {
                        LatLng latLng1 = new LatLng(lat, longs);
                        Location targetLocation1 = new Location(LocationManager.GPS_PROVIDER);
                        targetLocation1.setLatitude(lat);
                        targetLocation1.setLongitude(longs);
                        updateCarLocation_new(targetLocation1, latLng1, movingCabMarker);
                    }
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
                    map.put("deviceid", Preferance.getStringValue(getApplicationContext(),"device_id"));
                    map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(), "authenticationkey"));
                    map.put("tocken", Preferance.getStringValue(getApplicationContext(), "token"));
                    return map;
                }
            };
            queue.add(stringRequest);
        }catch (OutOfMemoryError e){
            e.printStackTrace();
        }
    }

    public void getAuthToken(int value) {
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
//                                if(value == 0) {
//                                    value = 1;
                                if (value == 0) {
                                    getEnd();
                                }
                                getData1();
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

    private void updateCarLocation_new(final Location destination, LatLng latLng, Marker marker) {

        LatLng currentLatLng1 = marker.getPosition();
        LatLng previousLatLng1 = new LatLng(destination.getLatitude(), destination.getLongitude());
        if (movingCabMarker == null) {
            Log.d("TAG", "updateCarLocation: 1   " + latLng);
            movingCabMarker = addCarMarkerAndGet(latLng);
        }
        if (previousLatLng == null) {
            currentLatLng1 = latLng;
            previousLatLng1 = currentLatLng1;
            Log.d("TAG", "updateCarLocation: 2   " + latLng);
            movingCabMarker.setPosition(currentLatLng1);
            movingCabMarker.setAnchor(0.5f, 0.5f);
            animateCamera(currentLatLng1);
//            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 18.0f));

        } else {

//            final LatLng endPosition = marker.getPosition();
//            final LatLng startPosition = new LatLng(destination.getLatitude(), destination.getLongitude());

            final LatLng endPosition = new LatLng(destination.getLatitude(), destination.getLongitude());
            final LatLng startPosition = marker.getPosition();

            ValueAnimator valueAnimator = AnimationUtils.carAnimator();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (startPosition != null && endPosition != null) {
                        int multiplier = (int) valueAnimator.getAnimatedFraction();
                        LatLng nextLocation = new LatLng(multiplier * startPosition.latitude + (1 - multiplier) * endPosition.latitude,
                                multiplier * startPosition.longitude + (1 - multiplier) * endPosition.longitude);
                        movingCabMarker.setPosition(nextLocation);
                        float rotation = MapUtils.getRotation(endPosition, startPosition);
                        if (!(rotation == 0.0)) {
                            movingCabMarker.setRotation(rotation);
                        }
                        movingCabMarker.setAnchor(0.5f, 0.5f);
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

    private void updateCarLocation(final Location destination,LatLng latLng,Marker marker) {

        LatLng currentLatLng = marker.getPosition();
        LatLng previousLatLng = new LatLng(destination.getLatitude(), destination.getLongitude());
        if (movingCabMarker == null) {
            Log.d("TAG", "updateCarLocation: 1   "+latLng);
            movingCabMarker = addCarMarkerAndGet(latLng);
        }
        if (previousLatLng == null) {
            currentLatLng = latLng;
            previousLatLng = currentLatLng;
            Log.d("TAG", "updateCarLocation: 2   "+latLng);
            movingCabMarker.setPosition(currentLatLng);
            movingCabMarker.setAnchor(0.5f, 0.5f);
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
                        movingCabMarker.setPosition(nextLocation);
                        float rotation = com.worldplanetesolution.aadarshcabuser.activity.MapUtils.getRotation(endPosition, startPosition);
                        if (!(rotation == 0.0)) {
                            movingCabMarker.setRotation(rotation);
                        }
                        movingCabMarker.setAnchor(0.5f, 0.5f);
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

    private Marker addCarMarkerAndGet(LatLng latLng){
        BitmapDescriptor descriptorFactory =BitmapDescriptorFactory.fromBitmap(com.worldplanetesolution.aadarshcabuser.activity.MapUtils.getCarBitmap(getApplicationContext()));
        return googleMap.addMarker(new MarkerOptions().position(latLng).flat(true).icon(descriptorFactory));
    }

    private void LatlngCalc(LatLng latLng) throws JSONException {

        Log.d("TAG", "LatlngCalc: " + latLng.latitude + " , " + latLng.longitude);


        if (start_lat != end_lat1 || end_lat1 == 0.0) {

            end_lat1 = latLng.latitude;
            end_longs1 = latLng.longitude;


            RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
            String url = "https://maps.googleapis.com/maps/api/distancematrix/json?origins=" + start_lat + "," + start_long + "&destinations=" + end_lat1 + "," + end_longs1 + "&mode=driving&" +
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
                            dist_value = dist_value + value;
                            Log.d("TAG", "value meter " + value);
                        } else {
                            Log.d("TAG", "value meter " + Double.parseDouble(ditObject.getString("text").toString().split(" ")[0]));
                            dist_value = dist_value + Double.parseDouble(ditObject.getString("text").toString().split(" ")[0]);
                        }
                        NumberFormat formatter = new DecimalFormat("#0.000");
                        skilometer.setText("" + formatter.format(dist_value) + " KM");

                        Log.d("TAG ", " Distance Array = " + dist_value);

                        if (dist_value >= 5) {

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
                        start_lat = end_lat1;
                        start_long = end_longs1;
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

//        RequestQueue queue = Volley.newRequestQueue(MapsActivity.this);
//        String url = "https://maps.googleapis.com/maps/api/distancematrix/" +
//                "json?origins=" + locationJsonObject.getString("origin") + "&destinations=" + locationJsonObject.getString("destination") + "&mode=driving&" +
//                "language=en-EN&sensor=false&key=AIzaSyCPxsMbWlNJvbssD_24Q0NBgt47LdgJwRQ";
//
//        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
//                new Response.Listener<String>() {
//                    @Override
//                    public void onResponse(String response) {
//                        // Log.d("res","reponse = "+response);
//                        try {
//                            JSONObject object = new JSONObject(response);
//                            JSONArray row = object.getJSONArray("rows");
//                            Log.d("Row"," Rows = "+row);
//                            JSONObject element = row.getJSONObject(0);
//                            Log.d("Elemtnts "," Elements = "+element);
//                            JSONArray ele = element.getJSONArray("elements");
//                            Log.d("Elemtnts "," Elements  jkfjskjf = "+ele);
//                            JSONObject dist = ele.getJSONObject(0);
//                            JSONObject dur = ele.getJSONObject(0);
//                            Log.d("Distance "," Distance = "+dist);
//
////                           JSONArray distArray = dist.getJSONArray("distance");
////                            Log.d("Distance "," Distance Array = "+dur);
//                            JSONObject ditObject = dist.getJSONObject("distance");
//                            JSONObject durObject = dur.getJSONObject("duration");
//                            Log.d("Distance "," Distance Array = "+ditObject);
//                            Log.d("dur "," dur Array = "+durObject);
////                            tv_distance.setText("Distance :: "+ditObject.getString("text"));
////                            tv_time.setText("Time :: "+durObject.getString("text"));
//                            //  Log.d("TAG","Dts = "+distArray);
//
////                            JSONObject row =object.getJSONObject("rows");
////                            JSONArray elem = row.getJSONArray("elements");
////                            Log.d("TAG","Elements = "+elem);
////                            JSONObject element = row.getJSONObject("");
////                            JSONObject distance = element.getJSONObject("distance");
////                            String distances = distance.getString("text");
////                            Log.d("TAG"," Distance = "+distances);
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }catch (NullPointerException e){
//                            e.printStackTrace();
//                        }
//                        /* mTextView.setText("Response is: " + response.substring(0, 500));*/
//                    }
//                }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                // mTextView.setText("That didn't work!");
//            }
//        });
        } else {
            Log.d("TAG", "Same lat and Long ");
        }

    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        handler.removeCallbacks(runnable);
        showMovingCab(0);
        getSound(0);
        finish();
    }


    public void getEnd() {

        progressDialog = new ProgressDialog(DriverInstActivity.this);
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
                            }else{
                                progressDialog.dismiss();
                                Toast.makeText(getApplicationContext(),"Not Data Save",Toast.LENGTH_SHORT).show();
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
                map.put("deviceid", Preferance.getStringValue(getApplicationContext(),"device_id"));
                map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(), "authenticationkey"));
                map.put("tocken", Preferance.getStringValue(getApplicationContext(), "token"));
//                map.put("fromdatetime", Start_Date_time);
//                map.put("todatetime",end_date_time);
                map.put("fromdatetime",Start_Date_time);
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
            jsonObject.put("purpose_id", Preferance.getStringValue(getApplicationContext(),"purpose"));
            jsonObject.put("student_id", studentId);
            jsonObject.put("start_time", Start_time);
            jsonObject.put("end_time", date);
            jsonObject.put("vehical_id", vehical_id);

//    JSONArray jsonArray = new JSONArray(saveLatLongsModels);
            jsonObject.put("details", details);



            Log.d("TAG", "SaveInstrattionData: " + jsonObject.toString());

            JsonObjectRequest jsonRequest = new JsonObjectRequest(
                    Request.Method.POST,Contract.SaveData,
                    jsonObject,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
//                        ManageData(response);
                            Log.d("TAG", "Response = " + response.toString());
                            progressDialog.dismiss();
//                            String value = ""+response["success"];
//                            if (value.equal("1")) {
                                Toast.makeText(getApplicationContext(),"Data Save",Toast.LENGTH_SHORT).show();

//                            }else{
//                                Toast.makeText(getApplicationContext(),""+ response["message"],Toast.LENGTH_SHORT).show();
//                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            progressDialog.dismiss();
                            Log.d("TAG", "onErrorResponse: Save Inst = "+error.getMessage());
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
}