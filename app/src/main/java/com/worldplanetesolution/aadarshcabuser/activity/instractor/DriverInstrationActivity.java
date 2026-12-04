package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.location.Location;
import android.location.LocationManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Handler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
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
import com.google.android.gms.location.LocationResult;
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
import com.worldplanetesolution.aadarshcabuser.AnimationUtils;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.tracking.GPSTracker;
import com.worldplanetesolution.aadarshcabuser.tracking.MapUtils;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.LocationUtil;
import com.worldplanetesolution.aadarshcabuser.utils.locationListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DriverInstrationActivity extends AppCompatActivity implements OnMapReadyCallback {

    AppCompatImageView images;

    String studentId = "";
    String userId = "";
    SQLiteDataHelpers db;
    private TextView otp_text, otp_1, otp_2, otp_3, otp_4, otp_5, otp_6, skilometer, sName, smobile, sAddress, sBalance, sClass;
    Button sSendOTP, sStartTip, sEndTip, sStopSound;
    EditText edit_otp;

    LinearLayoutCompat ll_otp, ll_kilo;

    private GoogleMap mMap;
    private LatLng defaultLocation = null;

    private PolylineOptions polylineOptions;
    private PolylineOptions blackPolylineOptions;
    private Marker originMarker = null;
    private Marker destinationMarker = null;
    List<LatLng> latLngList = new ArrayList<>();

    private Polyline grayPolyline = null;
    private Polyline blackPolyline = null;
    private Handler handler;
    private Runnable runnable;

    double start_lat = 0.0;
    double start_long = 0.0;

    final double[] dist_value = {0.0};

    private LatLng previousLatLng = null;
    private LatLng currentLatLng = null;

    private Marker movingCabMarker = null;

    private Handler handler11;
    private Runnable myRunnable11;
    boolean status = false;

    String stringLatitude = "", stringLongitude = "", vehical_id = "";

    LocationUtil location = null;

    double lat = 0.0;
    double longs = 0.0;

    double end_lat = 0.0;
    double end_long = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_instration);

        Intent intent = getIntent();
        studentId = intent.getStringExtra("user_id");
        vehical_id = intent.getStringExtra("vehical_id");
        //   Toast.makeText(getApplicationContext(), "Id:" + studentId, Toast.LENGTH_SHORT).show();


        db = new SQLiteDataHelpers(this);
        final HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");


//        location = new LocationUtil(DriverInstrationActivity.this, new locationListener() {
//            @Override
//            public void locationResponse(LocationResult response) {
//                lat = response.getLastLocation().getLatitude();
//                longs = response.getLastLocation().getLongitude();
//                Log.d("TAG", "displayLocation: " + lat + "," + longs);
////                        displayLocation();
//                LatLng latLng1 = new LatLng(lat, longs);
//                Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
//                targetLocation.setLatitude(lat);
//                targetLocation.setLongitude(longs);
////                locationList.add(latLng1);
////                showPath(locationList);
////                animateMarkerNew(targetLocation, mMarker);
//
//                updateCarLocation_new(targetLocation, latLng1, movingCabMarker);
//
//            }
//        });

        lat = Double.parseDouble(Preferance.getStringValue(getApplicationContext(),"lat_1"));
        longs = Double.parseDouble(Preferance.getStringValue(getApplicationContext(),"long_1"));
        Log.d("TAG", "displayLocation: " + lat + "," + longs);
//                        displayLocation();
        LatLng latLng1 = new LatLng(lat, longs);
        Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
        targetLocation.setLatitude(lat);
        targetLocation.setLongitude(longs);
//                locationList.add(latLng1);
//                showPath(locationList);
//                animateMarkerNew(targetLocation, mMarker);

//
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(DriverInstrationActivity.this);
        try {
            updateCarLocation_new(targetLocation, latLng1, movingCabMarker);

        }catch (NullPointerException e){
            e.printStackTrace();
        }
        getData1();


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

        sStopSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getSound(0);


            }
        });

        sSendOTP = findViewById(R.id.sSendOTP);
        sSendOTP.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                    }
                }
        );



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
                handlerMethod(0);
                ll_otp.setVisibility(View.VISIBLE);
                sEndTip.setVisibility(View.GONE);
                ll_kilo.setVisibility(View.GONE);
            }
        });


        images = findViewById(R.id.images);

        StudentDetails();

        images.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handlerMethod(0);
                getSound(0);
                finish();
            }
        });
    }

    private void updateCarLocation1(final Location destination, LatLng latLng, Marker marker) {

        LatLng currentLatLng = marker.getPosition();
        LatLng previousLatLng = new LatLng(destination.getLatitude(), destination.getLongitude());
        if (movingCabMarker == null) {
            Log.d("TAG", "updateCarLocation: 1   " + latLng);
            movingCabMarker = addCarMarkerAndGet(latLng);
        }
        if (previousLatLng == null) {
            currentLatLng = latLng;
            previousLatLng = currentLatLng;
            Log.d("TAG", "updateCarLocation: 2   " + latLng);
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

//                                JSONObject object = response.getJSONObject("Data");


//                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
//                                        .thumbnail(0.5f)
//                                        .into(iv);
                            } else {
                                ll_otp.setVisibility(View.VISIBLE);
                                sEndTip.setVisibility(View.GONE);
                                ll_kilo.setVisibility(View.GONE);
                                Toast.makeText(DriverInstrationActivity.this, "" + response.getString("message"), Toast.LENGTH_SHORT).show();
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
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", studentId);

        Log.d("TAG", "StudentDetails: "+studentId+"    "+ Contract.STUDENT_DETAILS);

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
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
                                sName.setText(object.getString("full_name"));
                                smobile.setText("" + object.getString("mobile"));
                                sAddress.setText(object.getString("address"));
                                sBalance.setText("" + object.getString("bal_amt"));
                                sClass.setText("" + object.getString("attended_classes"));
                                handlerMethod(1);
//                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
//                                        .thumbnail(0.5f)
//                                        .into(iv);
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

//    @Override
//    public void onMapReady(GoogleMap googleMap) {
//        this.mMap = googleMap;
//        defaultLocation = new LatLng(28.435350000000003, 77.11368);
//    }

    private void moveCamera(LatLng latLng) {
        float zoomLevel = 16.0f; //This goes up to 21
        mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
    }

    private void animateCamera(LatLng latLng) {
        CameraPosition cameraPosition = new CameraPosition.Builder().target(latLng).zoom(19.5f).build();
        mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
    }


    private Marker addCarMarkerAndGet(LatLng latLng) {
        BitmapDescriptor descriptorFactory = BitmapDescriptorFactory.fromBitmap(MapUtils.getCarBitmap(getApplicationContext()));
        return mMap.addMarker(new MarkerOptions().position(latLng).flat(true).icon(descriptorFactory));
    }

    private Marker addOriginDestinationMarkerAndGet(LatLng latLng) {
        BitmapDescriptor bitmapDescriptor =
                BitmapDescriptorFactory.fromBitmap(MapUtils.getOriginDestinationMarkerBitmap());
        return mMap.addMarker(
                new MarkerOptions().position(latLng).flat(true).icon(bitmapDescriptor)
        );
    }

    private void showDefaultLocationOnMap(LatLng latLng) {
        moveCamera(latLng);
        animateCamera(latLng);
        movingCabMarker = addCarMarkerAndGet(latLng);
    }

    private void showPath(ArrayList<LatLng> latLngList) {
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        for (LatLng latLng : latLngList) {
            builder.include(latLng);
        }
        LatLngBounds bounds = builder.build();
        mMap.animateCamera(CameraUpdateFactory.newLatLngBounds(bounds, 2));

        polylineOptions = new PolylineOptions();
        polylineOptions.color(Color.GRAY);
        polylineOptions.width(5f);
        polylineOptions.addAll(latLngList);
        grayPolyline = mMap.addPolyline(polylineOptions);

        blackPolylineOptions = new PolylineOptions();
        blackPolylineOptions.color(Color.BLACK);
        blackPolylineOptions.width(5f);
        blackPolyline = mMap.addPolyline(blackPolylineOptions);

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

    public void onMapReady(GoogleMap googleMap) {
        this.mMap = googleMap;


//        showDefaultLocationOnMap(defaultLocation);
//        updateCarLocation(defaultLocation);

//        location = new LocationUtil(DriverInstrationActivity.this, new locationListener() {
//            @Override
//            public void locationResponse(LocationResult response) {
//
//                Log.d("TAG", "locationResponse: " + response);
//            }
//        });
        defaultLocation = new LatLng(Double.parseDouble(Preferance.getStringValue(getApplicationContext(),"lat_1")), Double.parseDouble(Preferance.getStringValue(getApplicationContext(),"long_1")));
//        updateCarLocation_new(targetLocation, latLng1, movingCabMarker);

        showDefaultLocationOnMap(defaultLocation);

//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//
////                showDefaultLocationOnMap(defaultLocation);
////                updateCarLocation(defaultLocation);
//                handlerMethod(1);
//
//            }
//        },5000);

//       new Handler().postDelayed(new Runnable{
//            showPath(MapUtils.getListOfLocations());
//            showMovingCab(MapUtils.getListOfLocations());
//        }, 3000);
    }

    private void SaveInstrattionData() {
        Map<String, String> params = new HashMap<>();
        params.put("instructor_id", userId);
        params.put("vehicle_id", vehical_id);
        params.put("purpose_id", userId);
        params.put("latitude", stringLatitude);
        params.put("longitude", stringLongitude);
        params.put("reason", "");
        params.put("status", "1");
        params.put("student_id", "" + studentId);

        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.Instratuctor_Add_Loaction,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
//                        ManageData(response);

                        Log.d("TAG", "Response = " + response);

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

    private void showMovingCab(ArrayList<LatLng> cabLatLngList) {

        handler = new Handler();
        final int[] index = {0};

        start_lat = cabLatLngList.get(0).latitude;
        start_long = cabLatLngList.get(0).longitude;

        runnable = new Runnable() {
            @Override
            public void run() {
                if (index[0] < 10) {
//                    try {
//                        LatlngCalc(cabLatLngList.get(index[0]));
//                    } catch (JSONException e) {
//                        e.printStackTrace();
//                    }
                    updateCarLocation(cabLatLngList.get(index[0]));
                    handler.postDelayed(runnable, 3000);
                    index[0]++;
                } else {
                    index[0] = 0;
                    try {
                        LatlngCalc(cabLatLngList.get(index[0]));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    Log.d("TAG", "Distance : " + dist_value[0]);

                    handler.removeCallbacks(runnable);
                    Toast.makeText(getApplicationContext(), "Trip Ends", Toast.LENGTH_SHORT).show();
                }
            }
        };

        handler.postDelayed(runnable, 5000);

    }

    public void setHandlerNew(int value) {
        handler11 = new Handler();
        myRunnable11 = new Runnable() {
            @Override
            public void run() {
                Log.d("TAG", "RRRRRR = " + value);
                if (!(value == 0)) {
                    handler11.postDelayed(myRunnable11, 3000);

                    StringRequest stringRequest = new StringRequest(Request.Method.GET, "http://207.180.241.76/api/v1/FetchCurrent/358735071459191", new Response.Listener<String>() {
                        @Override
                        public void onResponse(String s) {
                            Log.d("TAG","Response "+s);
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError volleyError) {
                            Log.d("TAG","Response "+volleyError.getMessage());
                        }
                    });

                    stringRequest.setRetryPolicy(new DefaultRetryPolicy(5000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
                    RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
                    requestQueue.add(stringRequest);
//
//                    location=new LocationUtil(DriverInstrationActivity.this, new locationListener() {
//                        @Override
//                        public void locationResponse(LocationResult response) {
//                            // refresh current location
//                            double lat=response.getLastLocation().getLatitude();
//                            double longs=response.getLastLocation().getLongitude();
//                            Log.d("TAG", "displayLocation: 11  "+lat+","+ longs);
////                        displayLocation();
//
//                            stringLatitude = String.valueOf(lat);
//                            stringLongitude = String.valueOf(longs);
//                            LatLng latLng1 = new LatLng(lat,longs);
//                            Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
//                            targetLocation.setLatitude(lat);
//                            targetLocation.setLongitude(longs);
////                            locationList.add(latLng1);
////                        showPath(locationList);
////                        animateMarkerNew(targetLocation, mMarker);
//                            if (status == true) {
//                                SaveInstrattionData();
//                                try {
//                                    LatlngCalc(latLng1);
//                                } catch (JSONException e) {
//                                    e.printStackTrace();
//                                }
//                            }
//                            updateCarLocation1(targetLocation,latLng1,movingCabMarker);
//                        }
//                    });


                } else {
                    handler11.removeCallbacks(myRunnable11);
                    Toast.makeText(getApplicationContext(), "Trip Ends", Toast.LENGTH_SHORT).show();
                }
            }
        };
        handler11.postDelayed(myRunnable11, 3000);
    }

    public void handlerMethod(int value) {
        int delay = 5000;// in ms

//        Timer timer = new Timer();
//        System.out.println("Wait, what..:");
//        timer.schedule( new TimerTask(){
//            public void run() {
//                System.out.println("Wait, what..:");
//            }
//        }, delay);

        handler11 = new Handler();


//        start_lat = cabLatLngList.get(0).latitude;
//        start_long = cabLatLngList.get(0).longitude;
//        Log.d("TAg","Vehical id response = "+vehical_id);

        myRunnable11 = new Runnable() {
            @Override
            public void run() {

                Log.d("TAG", "RRRRRR = " + value);
                if (!(value == 0)) {
                    handler11.postDelayed(myRunnable11, 500);
                    getData1();
//                    GPSTracker gpsTracker = new GPSTracker(getApplicationContext());
//                    try {
//                        stringLatitude = String.valueOf(gpsTracker.getLatitude());
//                        Log.d("TAG", stringLatitude);
//
//                        stringLongitude = String.valueOf(gpsTracker.getLongitude());
//                        Log.d("TAG", stringLongitude);
//
//                        String country = gpsTracker.getCountryName(getApplicationContext());
//                        Log.d("TAG", country);
//
//                        String city = gpsTracker.getLocality(getApplicationContext());
//                        Log.d("TAG", city);
//
//                        String postalCode = gpsTracker.getPostalCode(getApplicationContext());
//
//                        Log.d("TAG", postalCode);
//                        String addressLine = gpsTracker.getAddressLine(getApplicationContext());
//                        Log.d("TAG", addressLine);
//                    } catch (NullPointerException e) {
//                        e.printStackTrace();
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                    location=new LocationUtil(DriverInstrationActivity.this, new locationListener() {
//                        @Override
//                        public void locationResponse(LocationResult response) {
//                            // refresh current location
//                            double lat=response.getLastLocation().getLatitude();
//                            double longs=response.getLastLocation().getLongitude();
//                            Log.d("TAG", "displayLocation: 11  "+lat+","+ longs);
////                        displayLocation();
//
//                            stringLatitude = String.valueOf(lat);
//                                    stringLongitude = String.valueOf(longs);
//                            LatLng latLng1 = new LatLng(lat,longs);
//                            Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
//                            targetLocation.setLatitude(lat);
//                            targetLocation.setLongitude(longs);
////                            locationList.add(latLng1);
////                        showPath(locationList);
////                        animateMarkerNew(targetLocation, mMarker);
//                            if (status == true) {
//                                SaveInstrattionData();
//                                try {
//                                    LatlngCalc(latLng1);
//                                } catch (JSONException e) {
//                                    e.printStackTrace();
//                                }
//                            }
//                            updateCarLocation1(targetLocation,latLng1,movingCabMarker);
//                        }
//                    });


//                    if (stringLatitude.trim().equals("0.0")) {
//
//                    } else {
//
//
//                        if (start_lat == 0.0) {
//                            start_lat = lat;
//                            start_long = longs;
//                        }
//                        LatLng latLng = new LatLng(Double.parseDouble(stringLatitude), Double.parseDouble(stringLongitude));
//                        if (status == true) {
//                            SaveInstrattionData();
//                            try {
//                                LatlngCalc(latLng);
//                            } catch (JSONException e) {
//                                e.printStackTrace();
//                            }
//                        }
//                        updateCarLocation(latLng);
//
//                    }
                } else {
                    handler11.removeCallbacks(myRunnable11);
                    Toast.makeText(getApplicationContext(), "Trip Ends", Toast.LENGTH_SHORT).show();
                }
            }
        };

        handler11.postDelayed(myRunnable11, 1000);


    }

    private void updateCarLocation(LatLng latLng) {
        Log.d("TAG", "updateCarLocation: " + latLng);
//        addCarMarkerAndGet(latLng);
        if (movingCabMarker == null) {
            movingCabMarker = addCarMarkerAndGet(latLng);
        }
        if (previousLatLng == null) {
            currentLatLng = latLng;
            previousLatLng = currentLatLng;

            movingCabMarker.setPosition(currentLatLng);
            movingCabMarker.setAnchor(0.5f, 0.5f);
            animateCamera(currentLatLng);
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16.0f));
//            addCarMarkerAndGet(currentLatLng);
        } else {
            previousLatLng = currentLatLng;
            currentLatLng = latLng;

            ValueAnimator valueAnimator = AnimationUtils.carAnimator();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (currentLatLng != null && previousLatLng != null) {
                        int multiplier = (int) valueAnimator.getAnimatedFraction();
                        LatLng nextLocation = new LatLng(multiplier * currentLatLng.latitude + (1 - multiplier) * previousLatLng.latitude,
                                multiplier * currentLatLng.longitude + (1 - multiplier) * previousLatLng.longitude);
                        movingCabMarker.setPosition(nextLocation);
                        float rotation = MapUtils.getRotation(previousLatLng, currentLatLng);
                        if (!(rotation == 0.0)) {
                            movingCabMarker.setRotation(rotation);
                        }
                        movingCabMarker.setAnchor(0.5f, 0.5f);
                        animateCamera(nextLocation);
                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16.0f));

//                        addCarMarkerAndGet(nextLocation);
                    }
                }
            });
            valueAnimator.start();

        }
    }

    private void LatlngCalc(LatLng latLng) throws JSONException {

        Log.d("TAG", "LatlngCalc: " + latLng.latitude + " , " + latLng.longitude);

        if (start_lat != 0.0){
            start_lat = latLng.latitude;
            start_long = latLng.longitude;
        }

        if(start_lat != end_lat || end_lat == 0.0 ) {

            end_lat = latLng.latitude;
            end_long = latLng.longitude;


            RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
            String url = "https://maps.googleapis.com/maps/api/distancematrix/json?origins=" + start_lat + "," + start_long + "&destinations=" + end_lat + "," + end_long + "&mode=driving&" +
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
                        start_long = end_long;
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

        }else{
            Log.d("TAG","Same lat and Long ");
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        handlerMethod(0);
        getSound(0);
        finish();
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
//        location.initializeLocation();
    }


    public void onConnected(@Nullable Bundle bundle) {

    }

    public void onConnectionSuspended(int i) {

    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {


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
                            JSONObject obj = new JSONObject(response);
                            if (obj.getBoolean("status") == true) {
                                JSONObject jsonObject = obj.getJSONObject("entity");
                                JSONArray jsonArray = jsonObject.getJSONArray("details");
                                JSONObject jsonObject1 = jsonArray.getJSONObject(0);
                                Log.d("TAG", "onResponse: lat = "+jsonObject1.getString("param6"));
                                Log.d("TAG", "onResponse: long = "+jsonObject1.getString("param7"));
//
                                Log.d("TAG", "onResponse: milind 111 "+response);
                                stringLatitude = jsonObject1.getString("param6");
                                stringLongitude =jsonObject1.getString("param7");
                                lat = Double.parseDouble(jsonObject1.getString("param6"));
                                longs = Double.parseDouble(jsonObject1.getString("param7"));   //8788874168
                                LatLng latLng1 = new LatLng(lat, longs);
                                Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
                                targetLocation.setLatitude(lat);
                                targetLocation.setLongitude(longs);

                                double lat=Double.parseDouble(stringLatitude);
                                double longs=Double.parseDouble(stringLongitude);
                                Log.d("TAG", "displayLocation: "+lat+","+ longs);
//                        displayLocation();
//                                LatLng latLng1 = new LatLng(lat,longs);
                                Location targetLocation1 = new Location(LocationManager.GPS_PROVIDER);
                                targetLocation1.setLatitude(lat);
                                targetLocation1.setLongitude(longs);
//                                locationList.add(latLng1);
//                        showPath(locationList);
//                        animateMarkerNew(targetLocation, mMarker);
                                if(lat!=end_lat) {
                                    end_lat = lat;
                                    if(jsonObject1.getString("param5") != "OFF") {
                                        Log.d("TAG", "onResponse: milind 111 "+jsonObject1.getString("param5"));
                                        updateCarLocation_new(targetLocation1, latLng1, movingCabMarker);
                                    }
                                }


//                locationList.add(latLng1);
//                showPath(locationList);
//                animateMarkerNew(targetLocation, mMarker);

//                                if(end_lat != 0.0 || end_lat != lat) {
//                                    end_lat = lat;
//                                if(jsonObject1.getString("param5") != "OFF") {
//                                    updateCarLocation1(targetLocation, latLng1, movingCabMarker);
//                                }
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
                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String,String> map = new HashMap<>();
                map.put("deviceid","220712977");
                map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(),"authenticationkey"));
                map.put("tocken",Preferance.getStringValue(getApplicationContext(),"token"));
                return map;
            }
        };
        queue.add(stringRequest);
    }

    private void updateCarLocation_new(final Location destination,LatLng latLng,Marker marker) {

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


}