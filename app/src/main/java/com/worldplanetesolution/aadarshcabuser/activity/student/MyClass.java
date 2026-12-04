package com.worldplanetesolution.aadarshcabuser.activity.student;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.pm.PackageManager;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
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
import com.bumptech.glide.Glide;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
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
import com.google.android.gms.maps.model.PolylineOptions;
import com.worldplanetesolution.DeleteActivity;
import com.worldplanetesolution.aadarshcabuser.AnimationUtils;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.fragment.student.FeesPaymentFragment;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.TrackingModel;
import com.worldplanetesolution.aadarshcabuser.tracking.GPSTracker;
import com.worldplanetesolution.aadarshcabuser.tracking.IGoogleAPI;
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
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;

public class MyClass extends AppCompatActivity implements OnMapReadyCallback {

    private double safeParseDouble(@Nullable String value) {
        if (value == null) return 0.0;
        String v = value.trim();
        if (v.isEmpty()) return 0.0;
        try {
            return Double.parseDouble(v);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    public static final String URL = "http://drivingseva.com/AndroidApis/index.php/Login/getVehicleRoute";
    public static final String TAG = MyClass.class.getCanonicalName();
    private GoogleMap mMap;
    private ArrayList<TrackingModel> trackingModels = new ArrayList<>();
    private IGoogleAPI mService;
    private PolylineOptions options;
    private LatLngBounds.Builder builder;
    private LatLngBounds bounds;
    private LatLng origin, dest;
    private LatLng point;
    private Marker mMarker;
    private MarkerOptions markerOptions;
    private LatLng[] latLngs;
    TextView iName, iCar, iNum, total_class, class_attend, pickup_locn, batch_timing;
    CircleImageView instImage;
    SQLiteDataHelpers db;
    String userId = "";
    String vehicle_no = "";

    String instructor_id = "";

    Button generateOTP, btnshow, buttonPay;
    ImageView iv_call;
    String instructorMobile;

    private Handler handler11;
    private Runnable myRunnable11;

    String stringLatitude = "", stringLongitude = "", vehical_id = "";

    double start_lat = 0.0;
    double start_long = 0.0;

    final double[] dist_value = {0.0};

    private LatLng previousLatLng = null;
    private LatLng currentLatLng = null;

    private Marker movingCabMarker = null;

    LocationUtil locationUtil = null;
    FusedLocationProviderClient fusedLocationClient = null;

    double lat = 0.0, longs = 0.0;

    double end_lat = 0.0;
    double end_longs = 0.0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_class);
        getAuthToken();
        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        generateOTP = (Button) findViewById(R.id.gernerate_otp);

        iName = (TextView) findViewById(R.id.iName);
        iCar = (TextView) findViewById(R.id.iCar);
        iNum = (TextView) findViewById(R.id.iNum);
        iCar = (TextView) findViewById(R.id.iCar);
        total_class = (TextView) findViewById(R.id.total_class);
        class_attend = (TextView) findViewById(R.id.class_attend);
        pickup_locn = (TextView) findViewById(R.id.pickup_locn);
        batch_timing = (TextView) findViewById(R.id.batchtiming);
        instImage = (CircleImageView) findViewById(R.id.instImage);
        iv_call = (ImageView) findViewById(R.id.iv_call);
//        getData(vehicle_no);

//        locationUtil = new LocationUtil(this, new locationListener() {
//            @Override
//            public void locationResponse(LocationResult response) {
//                 lat=response.getLastLocation().getLatitude();
//                 longs=response.getLastLocation().getLongitude();
//                Log.d("TAG", "displayLocation: 33333 "+lat+","+ longs);
//            }
//        });

        todayclass();

        Toolbar toolbar = findViewById(R.id.tool_bar2);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Today`s Class");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handlerMethod(0);
                finish();
            }
        });

        iv_call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                toolbar.setTitle("CALL");
                Intent intent2 = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", instructorMobile, null));
                startActivity(intent2);
            }
        });


        generateOTP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                final Dialog dialog = new Dialog(MyClass.this);
//                dialog.setContentView(R.layout.mobile_otp_alert);
//
//                dialog.setTitle("OTP VERIFICATION");
//                TextView text = (TextView) dialog.findViewById(R.id.text);
//                text.setText("2000");
//                Button dialogButton = (Button) dialog.findViewById(R.id.dialogButtonOK);
//                // if button is clicked, close the custom dialog
//                dialogButton.setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View v) {
//                        dialog.dismiss();
//                    }
//                });
//
//
//                dialog.show();
                createStudentClassOTP();
            }

        });

        buttonPay = findViewById(R.id.pay);
        buttonPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MyClass.this, PaymentMiliActivity.class));
            }
        });
      /*  btnshow = findViewById(R.id.show);
        btnshow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MyClass.this, DeleteActivity.class));
            }
        });*/
    }

    private void createStudentClassOTP() {
        ProgressDialog progress = new ProgressDialog(this);
        progress.setMessage("Loading");
        progress.show();
        Map<String, String> params = new HashMap<>();
        params.put("user_id", userId);
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST,
                Contract.OTP_Student,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        progress.dismiss();

                        try {
                            String results = response.getString("status");

                            if (results.equals("1")) {

//                                JSONObject object = response.getJSONObject("Data");

                                String today_otp = response.getString("otp");

                                final Dialog dialog = new Dialog(MyClass.this);
                                dialog.setContentView(R.layout.mobile_otp_alert);

                                dialog.setTitle("OTP VERIFICATION");
                                TextView text = (TextView) dialog.findViewById(R.id.text);
                                text.setText(today_otp);
                                Button dialogButton = (Button) dialog.findViewById(R.id.dialogButtonOK);
                                // if button is clicked, close the custom dialog
                                dialogButton.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        dialog.dismiss();
                                    }
                                });

                                dialog.show();
                            } else {

                                String message = response.getString("message");
                                Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();

                                if (message.equals("Amount pending")) {
                                    buttonPay.setVisibility(View.VISIBLE);
                                }else {
                                    buttonPay.setVisibility(View.GONE);
                                }
//                                Toast.makeText(MyClass.this, "Sorry you are not eligible for todays class please pay your balance amount to continue.", Toast.LENGTH_LONG).show();
                            }


                        } catch (
                                JSONException e) {
                            e.printStackTrace();
                        }


                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        progress.dismiss();
                        Log.i(TAG, "onErrorResponse: " + error);

                    }
                });

        AppController.getInstance(

                        getApplicationContext()).

                addToRequest(jsonObjectRequest);

    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        //defaultLocation = new LatLng(28.435350000000003, 77.11368);
        //Log.d(TAG, "onMapReady: "+new LatLng(Double.parseDouble(Preferance.getStringValue(getApplicationContext(),"lat1")), Double.parseDouble(Preferance.getStringValue(getApplicationContext(),"longs"))));
        showDefaultLocationOnMap(new LatLng(
                safeParseDouble(Preferance.getStringValue(getApplicationContext(), "lat_1")),
                safeParseDouble(Preferance.getStringValue(getApplicationContext(), "long_1"))
        ));

        // Fetch and show the device's current location on the map.
        if (fusedLocationClient == null) {
            fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        }
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
                if (location != null && mMap != null) {
                    LatLng current = new LatLng(location.getLatitude(), location.getLongitude());
                    Preferance.setStringValue(getApplicationContext(), "lat_1",
                            String.valueOf(location.getLatitude()));
                    Preferance.setStringValue(getApplicationContext(), "long_1",
                            String.valueOf(location.getLongitude()));
                    mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(current, 16f));
                    if (movingCabMarker != null) {
                        movingCabMarker.setPosition(current);
                    } else {
                        movingCabMarker = addCarMarkerAndGet(current);
                    }
                }
            });
        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, 2001);
        }

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

//                showDefaultLocationOnMap(defaultLocation);
//                updateCarLocation(defaultLocation);
//                handlerMethod(1);

            }
        }, 5000);
        // inside on map ready method
        // we will be displaying polygon on Google Maps.
        // on below line we will be adding polyline on Google Maps.


    }

    public void getData1() {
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
                                Log.d("TAG", "onResponse: lat = " + jsonObject1.getString("param6"));
                                Log.d("TAG", "onResponse: long = " + jsonObject1.getString("param7"));
//
                                Log.d("TAG", "onResponse: milind 111 " + response);
                                String stringLatitude = jsonObject1.getString("param6");
                                String stringLongitude = jsonObject1.getString("param7");

                                lat = Double.parseDouble(jsonObject1.getString("param6"));
                                longs = Double.parseDouble(jsonObject1.getString("param7"));   //8788874168
                                LatLng latLng1 = new LatLng(lat, longs);
                                Preferance.setStringValue(getApplicationContext(), "lat_1", stringLatitude);
                                Preferance.setStringValue(getApplicationContext(), "long_1", stringLongitude);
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
//                                        if (status != false){
//                                            LatlngCalc(latLng1);
//                                        }
                                        updateCarLocation_new123(targetLocation1, latLng1, movingCabMarker);
//                                    updateCarLocation(latLng1);
                                    }
//                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();

                                } else {
                                    String msg = obj.getString("responsemessage");
                                    if (msg.equals("Session Expired!")) {
                                        getAuthToken();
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
                // dialog.dismiss();
                if (lat == 0.0) {
                    lat = Double.parseDouble(Preferance.getStringValue(getApplicationContext(), "lat_1"));
                    longs = Double.parseDouble(Preferance.getStringValue(getApplicationContext(), "long_1"));   //8788874168
                    LatLng latLng1 = new LatLng(lat, longs);
                    Location targetLocation1 = new Location(LocationManager.GPS_PROVIDER);
                    targetLocation1.setLatitude(lat);
                    targetLocation1.setLongitude(longs);
                    updateCarLocation_new123(targetLocation1, latLng1, movingCabMarker);
                } else {
                    LatLng latLng1 = new LatLng(lat, longs);
                    Location targetLocation1 = new Location(LocationManager.GPS_PROVIDER);
                    targetLocation1.setLatitude(lat);
                    targetLocation1.setLongitude(longs);
                    updateCarLocation_new123(targetLocation1, latLng1, movingCabMarker);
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
                map.put("deviceid", "220712977");
                map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(), "authenticationkey"));
                map.put("tocken", Preferance.getStringValue(getApplicationContext(), "token"));
                return map;
            }
        };
        queue.add(stringRequest);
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
//                                if(value == 0) {
//                                    value = 1;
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

    private void updateCarLocation_new123(final Location destination, LatLng latLng, Marker marker) {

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
                        float rotation = com.worldplanetesolution.aadarshcabuser.activity.MapUtils.getRotation(endPosition, startPosition);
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

    private void getData(String instructor_id) {
        Log.d("VehicleNo", "VehicleNo=====" + instructor_id);
        Map<String, String> params = new HashMap<>();
        params.put("instructor_id", instructor_id);

        JSONObject paramter = new JSONObject(params);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.getStudentInstLat_Long,
                paramter, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                try {
                    Log.d(TAG, "onResponse: 1212 " + jsonObject);
                    int status = jsonObject.getInt("success");

                    if (status == 1) {

                        JSONArray jsonArray = jsonObject.getJSONArray("Data");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject jsonObject1 = jsonArray.getJSONObject(i);
                            String latitude = jsonObject1.getString("latitude");
                            String longitude = jsonObject1.getString("longitude");
                            LatLng latLng = new LatLng(Double.parseDouble(latitude), Double.parseDouble(longitude));
//                          SaveInstrattionData();
                            Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
                            targetLocation.setLatitude(Double.parseDouble(latitude));
                            targetLocation.setLongitude(Double.parseDouble(longitude));
                            updateCarLocation1(targetLocation, latLng, movingCabMarker);
//                            try {
//                                LatlngCalc(latLng);
//                            } catch (JSONException e) {
//                                e.printStackTrace();
//                            }
                        }

                    } else {
                        LatLng latLng = new LatLng(lat, longs);
                        Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
                        targetLocation.setLatitude(lat);
                        targetLocation.setLongitude(longs);
                        updateCarLocation1(targetLocation, latLng, movingCabMarker);
//                        SaveInstrattionData();
//                        updateCarLocation1(targetLocation,latLng,movingCabMarker);
//                        Toast.makeText(getApplicationContext(),)
                    }

                } catch (JSONException e) {

                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        }
        );
        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);

    }

    private void moveCamera(LatLng latLng) {
        float zoomLevel = 16.0f; //This goes up to 21
//        mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
        mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
    }

    private void animateCamera(LatLng latLng) {
        CameraPosition cameraPosition = new CameraPosition.Builder().target(latLng).zoom(16.0f).build();
        mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
    }


    private Marker addCarMarkerAndGet(LatLng latLng) {
//        BitmapDescriptor descriptorFactory = BitmapDescriptorFactory.fromBitmap(MapUtils.getCarBitmap(getApplicationContext()));
//        return mMap.addMarker(new MarkerOptions().position(latLng).flat(true).icon(descriptorFactory));
        BitmapDescriptor descriptorFactory = BitmapDescriptorFactory.fromBitmap(MapUtils.getCarBitmap(getApplicationContext()));
        return mMap.addMarker(new MarkerOptions().position(latLng).flat(true).icon(descriptorFactory));
    }

    private Marker addOriginDestinationMarkerAndGet(LatLng latLng) {
//        BitmapDescriptor bitmapDescriptor =
//                BitmapDescriptorFactory.fromBitmap(MapUtils.getOriginDestinationMarkerBitmap());
//        return mMap.addMarker(
//                new MarkerOptions().position(latLng).flat(true).icon(bitmapDescriptor)
//        );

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
                    handler11.postDelayed(myRunnable11, 1000);


//                        getData(instructor_id);
                    getData1();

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
                    Toast.makeText(getApplicationContext(), "Trip Ends", Toast.LENGTH_SHORT).show();
                }
            }
        };

        handler11.postDelayed(myRunnable11, 1000);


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
            //googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 18.0f));

        } else {
            Log.d("TAG", "updateCarLocation: 2   " + latLng);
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


            valueAnimator.start();

        }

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


        double end_lat = latLng.latitude;
        double end_long = latLng.longitude;


        RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
        String url = "https://maps.googleapis.com/maps/api/distancematrix/json?origins=" + start_lat + "," + start_long + "&destinations=" + stringLatitude + "," + stringLongitude + "&mode=driving&" +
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

                        String[] parts = ditObject.getString("text").split(" ");
                        double kmValue;
                        // Expected formats like "1234 m" or "1 km"; guard empty/malformed strings.
                        if (parts.length >= 2 && "m".equalsIgnoreCase(parts[1])) {
                            kmValue = safeParseDouble(parts[0]) / 1000.0;
                            dist_value[0] = dist_value[0] + kmValue;
                        } else {
                            kmValue = safeParseDouble(parts[0]);
                            dist_value[0] = dist_value[0] + kmValue;
                        }
                        Log.d("TAG", "Distance text=" + ditObject.getString("text") + " dist_value=" + dist_value[0]);
                    // legacy parsing removed (guarded above)
                    NumberFormat formatter = new DecimalFormat("#0.000");
//                    skilometer.setText(""+formatter.format(dist_value[0])+ " KM");

                    Log.d("TAG ", " Distance Array = " + dist_value[0]);

                    if (dist_value[0] >= 5) {

//                        getSound(1);

                    } else {
//                        getSound(0);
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

    }

//    private void getData(String vehicle_no) {
//        Log.d("VehicleNo","VehicleNo====="+vehicle_no);
//        Map<String, String> params = new HashMap<>();
//        params.put("veh_no", vehicle_no);
//
//
////        point = new LatLng(21.173830, 79.078018);
////        options.add(point);
//
//        //Sumit 18/2/2022////
//        options = new PolylineOptions().width(5).color(Color.BLUE).geodesic(true);
//        point = new LatLng(21.173830, 79.078018);
//        options.add(point);
//
//        origin = new LatLng(
//                21.173830,
//                79.078018);
//        dest = new LatLng(
//                21.135569
//                , 79.078126);
//
//        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(21.173830,
//                        79.078018),
//                12.0f));
//
//        mMap.addMarker(new MarkerOptions()
//                .position(new LatLng(21.173830, 79.078018))
//                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
//        mMap.addMarker(new MarkerOptions()
//                .position(new LatLng(21.135569, 79.078126))
//                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));
//
//        //----End------///
//
//        JSONObject parameters = new JSONObject(params);
//        JsonObjectRequest jsonRequest = new JsonObjectRequest(
//                Request.Method.POST,
//                URL,
//                parameters,
//                new com.android.volley.Response.Listener<JSONObject>() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        try {
//
//                            Log.i(TAG, "onResponseSumit: " + response);
//
//                            String success = response.getString("success");
//
//                            if (success.equals("1")) {
//                                Log.i(TAG, "onResponseSumitAfter: " + response);
//
//                                builder = new LatLngBounds.Builder();
//                                LatLng newLatLng[] = new LatLng[response.length()];
//                                JSONArray array = response.getJSONArray("Data");
//                                Log.i(TAG, "onResponseSumitAfter: " + response);
//                                options = new PolylineOptions().width(5).color(Color.BLUE).geodesic(true);
//                                for (int i = 0; i < array.length(); i++) {
//                                    JSONObject jsonObject = array.getJSONObject(i);
//
//                                    TrackingModel model = new TrackingModel(
//                                            jsonObject.getDouble("lat"),
//                                            jsonObject.getDouble("lng")
//                                    );
//
//                                    trackingModels.add(model);
//                                    point = new LatLng(jsonObject.getDouble("lat"), jsonObject.getDouble("lng"));
//                                    options.add(point);
//
//                                    origin = new LatLng(
//                                            array.getJSONObject(0).getDouble("lat"),
//                                            array.getJSONObject(0).getDouble("lng"));
//                                    dest = new LatLng(
//                                            array.getJSONObject(array.length() - 1).getDouble("lat")
//                                            , array.getJSONObject(array.length() - 1).getDouble("lng"));
//
//                                }
//                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(trackingModels.get(0).getLat(),
//                                                trackingModels.get(0).getLng()),
//                                        12.0f));
//
//                                mMap.addMarker(new MarkerOptions()
//                                        .position(new LatLng(trackingModels.get(0).getLat(), trackingModels.get(0).getLng()))
//                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
//                                mMap.addMarker(new MarkerOptions()
//                                        .position(new LatLng(trackingModels.get(trackingModels.size() - 1).getLat(), trackingModels.get(trackingModels.size() - 1).getLng()))
//                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));
//
//
//                            } else {
//
//                                String data = response.getString("Data");
//                                Toast.makeText(MyClass.this, "Sumit" + data, Toast.LENGTH_SHORT).show();
//                            }
//
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//                        //  mMap.addPolyline(options);
//
//
//                          /*  // Getting URL to the Google Directions API
//                            String url = getDirectionsUrl(origin, dest);
//
//                            ScheduleDetailsFragment.DownloadTask downloadTask = new ScheduleDetailsFragment.DownloadTask();
//                            // Start downloading json data from Google Directions API
//                            downloadTask.execute(url);*/
//
//                    }
//                },
//                new com.android.volley.Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//
//                    }
//                }
//        );
//
//        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
//
//    }

    private void todayclass() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        Log.d(TAG, "todayclass: user id " + userId);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                 Contract.TODAYCLASS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        try {
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
                                Log.d("TAGGGG", "onResponse: " + response);

                                iName.setText(object.getString("instructor_name"));
                                iNum.setText(object.getString("instructor_mobile"));
                                vehicle_no = object.getString("vehicle_no");
                                instructorMobile = object.getString("instructor_mobile");
                                iCar.setText(vehicle_no);
//                                getData(vehicle_no);
                                Log.d("VehicleNoOnResponse", "VehicleNoOnResponse" + vehicle_no);
                                total_class.setText(object.getString("total_classes"));
                                class_attend.setText(object.getString("attended_classes"));
                                pickup_locn.setText(object.getString("pickup_point"));
                                batch_timing.setText(object.getString("batch_time"));

                                instructor_id = object.getString("instructor_id");

                                handlerMethod(1);
                                Glide.with(getApplicationContext()).load(object.getString("instructor_image"))
                                        .thumbnail(0.5f)
                                        .into(instImage);

                                //  getData(vehicle_no);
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
        AppController.getInstance(getApplication()).addToRequest(jsonRequest);
    }

    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (locationUtil != null) {
            locationUtil.onRequestPermissionResult(requestCode, permissions, grantResults);
        }
        if (requestCode == 2001 && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            if (mMap != null) onMapReady(mMap);
        }
    }

    protected void onResume() {
        super.onResume();
//        locationUtil.initializeLocation();
    }

    protected void onStop() {
        super.onStop();
//        locationUtil.initializeLocation();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handlerMethod(0);
    }

    public void onConnected(@Nullable Bundle bundle) {

    }

    public void onConnectionSuspended(int i) {

    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {


    }


}
