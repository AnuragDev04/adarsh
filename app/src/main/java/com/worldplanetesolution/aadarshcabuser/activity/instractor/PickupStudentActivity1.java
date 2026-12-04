package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.BATCH_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID1;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.PURPOSE_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.VEHICLE_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.VEHICLE_ID1;

import android.Manifest;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.location.Location;
import android.location.LocationManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;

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
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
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
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.gson.Gson;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import com.worldplanetesolution.aadarshcabuser.AnimationUtils;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.MapUtils;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.model.SaveLatLongsModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.LocationUtil;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;

public class PickupStudentActivity1 extends AppCompatActivity {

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

    String user_id, vehical_id, device_id;

    private TextView otp_text, otp_1, otp_2, otp_3, otp_4, otp_5, otp_6, skilometer, sName, smobile, sAddress, sBalance, sClass;

    Button sSendOTP, sStartTip, sStartTip1, sEndTip, sStopSound;
    EditText edit_otp;

    LinearLayoutCompat ll_otp, ll_kilo;

    // Meter reading + camera
    EditText edit_meter_reading;   // maps to R.id.startmr
    //EditText edit_start_time;
    EditText edit_start_km;
    Button btn_capture_photo;      // maps to R.id.btn_start_photo
    AppCompatImageView img_captured_photo; // maps to R.id.img_start_photo
    LinearLayoutCompat ll_meter_camera;
    private static final int REQUEST_IMAGE_CAPTURE      = 101;
    private static final int REQUEST_STOP_IMAGE_CAPTURE = 102;
    private static final int REQUEST_CAMERA_PERMISSION  = 103;
    private static final int REQUEST_STOP_CAMERA_PERM   = 104;
    private Uri photoUri;
    private File photoFile;
    private String capturedImageBase64 = ""; // stores Base64 after photo captured
    private TextRecognizer textRecognizer;    // ML Kit on-device OCR for meter photos

    // Stop trip views
    EditText edit_end_reading;     // maps to R.id.endmr
    EditText edit_end_km;
    Button btn_stop_photo;
    AppCompatImageView img_stop_photo;
    android.widget.LinearLayout endLinear;
    private Uri stopPhotoUri;
    private File stopPhotoFile;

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
    private FusedLocationProviderClient fusedLocationClient;

    final static int REQUEST_LOCATION = 199;
    EditText tvlat, tvlong;

    // ── Live trip tracking (device GPS, one fix every minute) ────────────────
    private static final long TRIP_TRACK_INTERVAL_MS = 60 * 1000L; // 1 minute
    private static final double MIN_SEGMENT_METERS = 3.0;          // ignore GPS jitter
    /** Assumed mileage of the training vehicle in km per litre. Adjust if needed. */
    private static final double VEHICLE_MILEAGE_KM_PER_LITRE = 15.0;

    private final ArrayList<LatLng> tripPathPoints = new ArrayList<>();
    private Polyline tripPathPolyline;
    private Marker tripStartMarker;
    private Location lastTripLocation;
    private LocationCallback tripLocationCallback;
    private ValueAnimator carPathAnimator;
    private double tripDistanceKm = 0.0;
    private double tripFuelLitres = 0.0;
    private boolean isTripTracking = false;
    private boolean pendingTripTracking = false;
    private boolean fiveKmAlertShown = false;

    private TextView tvSpeed, tvDistance, tvFuel;
    private LinearLayoutCompat llTripStats;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pickup_student);

        Bundle bundle = getIntent().getExtras();
        user_id = bundle.getString("user_id");
        vehical_id = bundle.getString("vehical_id");
        //Toast.makeText(this,vehical_id+"vehicle", Toast.LENGTH_SHORT).show();
        //Toast.makeText(this,device_id+"device_id", Toast.LENGTH_SHORT).show();

        // Read device_id from Intent and persist it for tracking API calls
        device_id = bundle.getString("device_id", "");
        Preferance.setStringValue(getApplicationContext(), "device_id", device_id);

        Log.d("PickupActivity1", "vehical_id = " + vehical_id);

        db = new SQLiteDataHelpers(this);
        final HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        progressDialog = new ProgressDialog(this);

        // On-device OCR recognizer used to read the meter digits from the captured photo
        textRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);

        setUpMapIfNeeded();
        text_id = findViewById(R.id.text_id1);
        //new location details
        listOfPoints.add(new LatLng(30.701623, 76.684220));
        listOfPoints.add(new LatLng(30.702486, 76.685487));
        listOfPoints.add(new LatLng(30.703135, 76.684891));
        listOfPoints.add(new LatLng(30.703256, 76.685000));
        listOfPoints.add(new LatLng(30.703883, 76.685941));
        listOfPoints.add(new LatLng(30.703413, 76.685190));
        //getAuthToken();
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

        // Meter reading + camera views
        edit_meter_reading = findViewById(R.id.startmr);
        btn_capture_photo  = findViewById(R.id.btn_start_photo);
        img_captured_photo = findViewById(R.id.img_start_photo);
        ll_meter_camera    = findViewById(R.id.ll_meter_camera);

        if (btn_capture_photo != null) {
            btn_capture_photo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Capture the meter photo first; the reading is auto-filled from the
                    // image. The field stays editable as a fallback if OCR fails.
                    openCamera();
                }
            });
        }

        // Stop trip views
        edit_end_reading = findViewById(R.id.endmr);
        btn_stop_photo   = findViewById(R.id.btn_stop_photo);
        img_stop_photo   = findViewById(R.id.img_stop_photo);
        endLinear        = findViewById(R.id.endLinear);

        if (btn_stop_photo != null) {
            btn_stop_photo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Capture the stop meter photo; the reading is auto-filled from the image.
                    openStopCamera();
                }
            });
        }

        StudentDetails();

        AppCompatImageView images = findViewById(R.id.images);
        images.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (handler != null && runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                finish();
            }
        });

        new Handler().postDelayed(new Runnable() {

// Using handler with postDelayed called runnable run method

            @Override

            public void run() {

                //getAuthToken();

            }

        }, 500);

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
                demoStartTrip();
            }
        });

        sEndTip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (stopPhotoFile == null || !stopPhotoFile.exists()) {
                    Toast.makeText(PickupStudentActivity1.this,
                            "Please capture the stop meter photo first", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (edit_end_reading.getText().toString().trim().isEmpty()) {
                    Toast.makeText(PickupStudentActivity1.this,
                            "Stop meter reading not detected. Please retake the photo.", Toast.LENGTH_SHORT).show();
                    return;
                }
                demoStopTrip();
            }
        });

        tvlat = findViewById(R.id.latTextView);
        tvlong = findViewById(R.id.lonTextView);

        // Live trip stats shown on the map while the trip is running
        tvSpeed = findViewById(R.id.tv_speed);
        tvDistance = findViewById(R.id.tv_distance);
        tvFuel = findViewById(R.id.tv_fuel);
        llTripStats = findViewById(R.id.ll_trip_stats);

        getLatLong();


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
        progressDialog = new ProgressDialog(PickupStudentActivity1.this);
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
                if (progressDialog != null && progressDialog.isShowing()) progressDialog.dismiss();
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
        //hashMap.put("driverOtp", otpno);
        //hashMap.put("driverOtp", otpno);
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
                                ll_meter_camera.setVisibility(View.VISIBLE);
                                if (endLinear != null) endLinear.setVisibility(View.VISIBLE);
//                                status = true;
                                DateFormat df = new SimpleDateFormat("h:mm a");
                                String date = df.format(Calendar.getInstance().getTime());
                                Log.d("TAG", "onCreate: TEST = " + date);
                                Start_Date_time = "" + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + " " + new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
                                Start_time = "" + date;
                                Log.d("TAG", "onCreate: Start Date = " + Start_Date_time);
//                                JSONObject object = response.getJSONObject("Data");

                                status = true;
                                Toast.makeText(PickupStudentActivity1.this, "OTP Matched", Toast.LENGTH_SHORT).show();

//                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
//                                        .thumbnail(0.5f)
//                                        .into(iv);
                            } else {
                                status = false;
                                ll_otp.setVisibility(View.VISIBLE);
                                sEndTip.setVisibility(View.GONE);
                                ll_kilo.setVisibility(View.GONE);
                                ll_meter_camera.setVisibility(View.GONE);
                                Toast.makeText(getApplicationContext(), "" + response.getString("message").toString().toUpperCase(), Toast.LENGTH_SHORT).show();
                                Toast.makeText(PickupStudentActivity1.this, "OTP not Matched", Toast.LENGTH_SHORT).show();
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

        // Show current location marker as soon as the map is ready
        if (lat != 0.0 && longs != 0.0) {
            showCurrentLocationOnMap();
        } else {
            // Location not yet available — request it again now that the map is ready
            getLatLong();
        }

        handler = new Handler();
        //Code to move car along static latitude and longitude
        runnable = new Runnable() {
            @Override
            public void run() {
                // While the trip is running the car follows the instructor's own
                // GPS fix (see onTripLocation), so pause the tracker feed.
                if (!isTripTracking) {
                    getData1();
                }
                handler.postDelayed(this, 5000);
            }
        };
        handler.postDelayed(runnable, 5000);
    }


    private void updateCarLocation(final Location destination, LatLng latLng, Marker marker) {

        // While a trip is running, the instructor's own GPS fix owns the car
        // marker. Ignore any late response from the vehicle tracker feed.
        if (isTripTracking) return;

        LatLng currentLatLng = marker != null ? marker.getPosition() : null;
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

            final LatLng endPosition = mMarker.getPosition();
            final LatLng startPosition = new LatLng(destination.getLatitude(), destination.getLongitude());

            ValueAnimator valueAnimator = AnimationUtils.carAnimator();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (startPosition != null && endPosition != null) {
                        // Use the interpolated fraction (0..1). Casting it to int
                        // always produced 0 and made the car jump to the end.
                        float fraction = valueAnimator.getAnimatedFraction();
                        LatLng nextLocation = new LatLng(
                                endPosition.latitude + (startPosition.latitude - endPosition.latitude) * fraction,
                                endPosition.longitude + (startPosition.longitude - endPosition.longitude) * fraction);
                        mMarker.setPosition(nextLocation);
                        float rotation = MapUtils.getRotation(endPosition, startPosition);
                        if (!(rotation == 0.0)) {
                            mMarker.setRotation(rotation);
                        }
                        mMarker.setAnchor(0.5f, 0.5f);
                        // Move the camera with the car so the marker appears to
                        // drive along the polyline instead of jumping.
                        googleMap.moveCamera(CameraUpdateFactory.newLatLng(nextLocation));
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

        class LinearFixed implements PickupStudentActivity1.LatLngInterpolatorNew {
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

        boolean granted = grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED;

        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (granted) {
                launchStartCamera();
            } else {
                Toast.makeText(this, "Camera permission is required to capture meter photo",
                        Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == REQUEST_STOP_CAMERA_PERM) {
            if (granted) {
                launchStopCamera();
            } else {
                Toast.makeText(this, "Camera permission is required to capture meter photo",
                        Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == REQUEST_LOCATION) {
            if (granted) {
                getLatLong();
                if (pendingTripTracking) {
                    startTripTracking();
                }
            } else {
                pendingTripTracking = false;
                Toast.makeText(this, "Location permission is required to show current position",
                        Toast.LENGTH_SHORT).show();
            }
        } else {
            // existing location permission handling
            location.onRequestPermissionResult(requestCode, permissions, grantResults);
        }
    }

    protected void onResume() {
        super.onResume();
//        location.initializeLocation();
    }

    protected void onStop() {
        super.onStop();
//        location.stopUpdateLocation();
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
                                        if (status == true && !isTripTracking) {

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
                                //Toast.makeText(getApplicationContext(), "Invalid Username  or Password", Toast.LENGTH_SHORT).show();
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

    // ── Camera ────────────────────────────────────────────────────────────────

    private void openCamera() {
        // Check CAMERA permission at runtime first
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    REQUEST_CAMERA_PERMISSION);
            return;
        }
        launchStartCamera();
    }

    private void launchStartCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (cameraIntent.resolveActivity(getPackageManager()) == null) {
            Toast.makeText(this, "No camera app found", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create a temp file to save the full-resolution photo
        try {
            photoFile = createImageFile();
        } catch (IOException e) {
            Toast.makeText(this, "Error creating image file", Toast.LENGTH_SHORT).show();
            return;
        }

        photoUri = FileProvider.getUriForFile(
                this,
                getApplicationContext().getPackageName() + ".provider",
                photoFile
        );

        cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
        startActivityForResult(cameraIntent, REQUEST_IMAGE_CAPTURE);
    }

    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "METER_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return File.createTempFile(imageFileName, ".jpg", storageDir);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            // Photo is already saved to photoFile by the camera via EXTRA_OUTPUT.
            img_captured_photo.setVisibility(View.VISIBLE);
            img_captured_photo.setImageURI(photoUri);
            Log.d("CAMERA", "Start photo saved at: " + photoFile.getAbsolutePath()
                    + " (" + photoFile.length() + " bytes)");

            // Read the digits straight off the meter photo and fill the reading field.
            recognizeMeterReading(photoFile, edit_meter_reading, "Start meter");

        } else if (requestCode == REQUEST_STOP_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            // Stop meter photo captured
            Log.d("CAMERA", "Stop capture result OK; stopPhotoFile=" + stopPhotoFile
                    + " exists=" + (stopPhotoFile != null && stopPhotoFile.exists()));
            if (img_stop_photo != null) {
                img_stop_photo.setVisibility(View.VISIBLE);
                img_stop_photo.setImageURI(stopPhotoUri);
            }
            if (stopPhotoFile != null && stopPhotoFile.exists()) {
                Log.d("CAMERA", "Stop photo saved at: " + stopPhotoFile.getAbsolutePath());
                if (edit_end_reading != null) {
                    // Read the digits straight off the stop meter photo and fill the stop reading field.
                    recognizeMeterReading(stopPhotoFile, edit_end_reading, "Stop meter");
                } else {
                    Toast.makeText(this, "Stop meter field not found in layout", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Stop photo not saved. Please retake.", Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == REQUEST_STOP_IMAGE_CAPTURE) {
            Log.d("CAMERA", "Stop capture cancelled/failed; resultCode=" + resultCode);
        }
    }

    // ── OCR: read the meter digits from the captured photo ───────────────────

    private void recognizeMeterReading(File imageFile, EditText targetEditText, String meterTypeLabel) {
        if (imageFile == null || !imageFile.exists()) {
            Toast.makeText(this, "Photo not found", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Reading " + meterTypeLabel + "...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        Bitmap bitmap = decodeSampledBitmap(imageFile.getAbsolutePath(), 1600, 1600);
        if (bitmap == null) {
            if (progressDialog != null && progressDialog.isShowing()) progressDialog.dismiss();
            Toast.makeText(this, "Could not open photo. Please retake the photo.",
                    Toast.LENGTH_LONG).show();
            return;
        }

        // Camera JPEGs often carry an EXIF orientation; apply it so OCR sees upright text.
        bitmap = applyExifRotation(imageFile.getAbsolutePath(), bitmap);

        InputImage inputImage = InputImage.fromBitmap(bitmap, 0);
        textRecognizer.process(inputImage)
                .addOnSuccessListener(result -> {
                    String reading = extractMeterReading(result.getText());
                    if (progressDialog != null && progressDialog.isShowing()) progressDialog.dismiss();
                    if (!reading.isEmpty()) {
                        targetEditText.setText(reading);
                        targetEditText.setSelection(reading.length());
                        Toast.makeText(this, meterTypeLabel + " reading detected: " + reading,
                                Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "No digits detected. Please retake the photo.",
                                Toast.LENGTH_LONG).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Log.e("METER_OCR", "Text recognition failed", e);
                    if (progressDialog != null && progressDialog.isShowing()) progressDialog.dismiss();
                    Toast.makeText(this, "Could not read the meter. Please retake the photo.",
                            Toast.LENGTH_LONG).show();
                });
    }

    /** Picks the most likely numeric reading from the raw OCR text. */
    private String extractMeterReading(String text) {
        if (text == null || text.isEmpty()) return "";

        // Common OCR confusions for digits.
        String fixed = text
                .replace('O', '0').replace('o', '0')
                .replace('I', '1').replace('l', '1').replace('|', '1')
                .replace('S', '5').replace('s', '5')
                .replace('B', '8')
                .replace('G', '6')
                .replace('Z', '2').replace('z', '2');

        // Treat commas as decimal separators, then drop all whitespace so that
        // digits split across OCR lines/blocks are still joined.
        String normalized = fixed.replace(',', '.').replaceAll("\\s+", "");

        java.util.regex.Matcher matcher =
                java.util.regex.Pattern.compile("\\d+(?:\\.\\d+)?").matcher(normalized);

        String best = "";
        while (matcher.find()) {
            String candidate = matcher.group();
            // Prefer the longest run of digits; on a tie prefer the value with a decimal point.
            if (candidate.length() > best.length()
                    || (candidate.length() == best.length()
                    && candidate.contains(".") && !best.contains("."))) {
                best = candidate;
            }
        }

        if (best.endsWith(".")) {
            best = best.substring(0, best.length() - 1);
        }
        return best;
    }

    /** Decodes a down-sampled bitmap so OCR stays within the memory budget on full-res photos. */
    private Bitmap decodeSampledBitmap(String path, int reqWidth, int reqHeight) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(path, options);

        options.inSampleSize = 1;
        while ((options.outWidth / options.inSampleSize) > reqWidth
                || (options.outHeight / options.inSampleSize) > reqHeight) {
            options.inSampleSize *= 2;
        }

        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(path, options);
    }

    /** Applies the EXIF orientation of a JPEG to its decoded bitmap. */
    private Bitmap applyExifRotation(String path, Bitmap bitmap) {
        if (bitmap == null) return null;
        try {
            ExifInterface exif = new ExifInterface(path);
            int orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL);
            Matrix matrix = new Matrix();
            boolean changed = false;
            switch (orientation) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    matrix.postRotate(90); changed = true; break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    matrix.postRotate(180); changed = true; break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    matrix.postRotate(270); changed = true; break;
                case ExifInterface.ORIENTATION_FLIP_HORIZONTAL:
                    matrix.postScale(-1, 1); changed = true; break;
                case ExifInterface.ORIENTATION_FLIP_VERTICAL:
                    matrix.postScale(1, -1); changed = true; break;
                default:
                    break;
            }
            if (!changed) return bitmap;
            Bitmap rotated = Bitmap.createBitmap(bitmap, 0, 0,
                    bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            if (rotated != bitmap) bitmap.recycle();
            return rotated;
        } catch (IOException e) {
            Log.e("METER_OCR", "EXIF read failed", e);
            return bitmap;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────

    private void fetchTokenThenStartTrip() {
        StringRequest tokenRequest = new StringRequest(Request.Method.POST,
                Contract.Tracking_Api_token_auth_new,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject obj = new JSONObject(response);
                            if (obj.getBoolean("status")) {
                                JSONObject entity = obj.getJSONObject("entity");
                                Preferance.setStringValue(getApplicationContext(), "token",
                                        entity.getString("tocken"));
                                Preferance.setStringValue(getApplicationContext(), "authenticationkey",
                                        entity.getString("authenticationkey"));
                                token = entity.getString("tocken");
                                auth  = entity.getString("authenticationkey");
                                Log.d("DEMO_START_TRIP", "Token refreshed, calling demoStartTrip");

                            } else {
                                Toast.makeText(PickupStudentActivity1.this,
                                        "Auth failed: " + obj.optString("responsemessage"),
                                        Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(PickupStudentActivity1.this,
                                "Token fetch failed. Please try again.", Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("username", Contract.username);
                params.put("password", Contract.password);
                return params;
            }
        };
        AppController.getInstance(getApplicationContext()).addToRequest(tokenRequest);
    }

    private void demoStartTrip() {
        // Validate all required fields before calling API
        String meterReading = edit_meter_reading.getText().toString().trim();
        //String startTime    = edit_start_time.getText().toString().trim();
        //String startKm      = edit_start_km.getText().toString().trim();
        String otpVal       = edit_otp.getText().toString().trim();

        String startTimec    = new SimpleDateFormat("h:mm a", Locale.getDefault())
                .format(Calendar.getInstance().getTime());

        String date = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
                .format(Calendar.getInstance().getTime());

        if (meterReading.isEmpty()) {
            edit_meter_reading.setError("Please Enter Meter Reading");
            edit_meter_reading.requestFocus();
            return;
        }

        if (photoFile == null || !photoFile.exists()) {
            Toast.makeText(this, "Please capture the meter photo first", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Starting trip...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        // Use OkHttp multipart upload — this is the only reliable way to send
        // a binary image file. Volley form-encoding corrupts Base64 strings.
        new Thread(() -> {
            try {
                OkHttpClient client = new OkHttpClient.Builder()
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .build();

                MediaType imageType = MediaType.parse("image/jpeg");
                RequestBody imageBody = RequestBody.create(imageType, photoFile);

                MultipartBody requestBody = new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart("vehical_id",    vehical_id)
                        .addFormDataPart("trainee_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID))
                        .addFormDataPart("user_id",    user_id)
                        .addFormDataPart("start_time",    startTimec)
                        .addFormDataPart("start_reading", meterReading)
                        .addFormDataPart("start_lat_log", tvlat.getText().toString() + "," + tvlong.getText().toString())
                        .addFormDataPart("otp",           otpVal)
                        .addFormDataPart("date",          date)
                        .addFormDataPart("batch_id",      MyApplication.getInstance().getFromSharedPreference(BATCH_ID))
                        .addFormDataPart("start_img", photoFile.getName(), imageBody)
                        .build();

                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url(Contract.DEMO_START_TRIP_API)
                        .post(requestBody)
                        .build();

                Log.d("DEMO_START_TRIP", "Sending multipart request to: " + Contract.DEMO_START_TRIP_API);
                Log.d("DEMO_START_TRIP", "Image file size: " + photoFile.length() + " bytes");

                okhttp3.Response response = client.newCall(request).execute();
                final String responseBody = response.body() != null ? response.body().string() : "";
                Log.d("DEMO_START_TRIP", "onResponse: " + responseBody);

                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    try {
                        JSONObject obj = new JSONObject(responseBody);
                        int success = obj.optInt("success", 0);
                        if (success == 1) {
                            String tripId = String.valueOf(obj.optInt("trip_id", 0));
                            Preferance.setStringValue(getApplicationContext(), "trip_id", tripId);
                            Log.d("DEMO_START_TRIP", "trip_id saved: " + tripId);
                            String msg = obj.optString("message", "Trip started successfully.");
                            Toast.makeText(PickupStudentActivity1.this, msg, Toast.LENGTH_SHORT).show();
                            // Hide start trip section, show stop trip section
                            ll_meter_camera.setVisibility(View.GONE);
                            if (endLinear != null) endLinear.setVisibility(View.VISIBLE);

                            // Begin continuous GPS tracking (lat/long every minute,
                            // speed + km + fuel and the travelled path on the map).
                            startTripTracking();
                            /*Toast.makeText(PickupStudentActivity1.this, msg, Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, vehical_id+"vehicle", Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID)+"instructor", Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, MyApplication.getInstance().getFromSharedPreference(PURPOSE_ID)+"purpose", Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, user_id+"user", Toast.LENGTH_SHORT).show();*/
                        } else {
                            String msg = obj.optString("message", "Failed to start trip");

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(PickupStudentActivity1.this,
                                "Response error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (Exception e) {
                Log.e("DEMO_START_TRIP", "Upload error: " + e.getMessage(), e);
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(PickupStudentActivity1.this,
                            "Network error. Please try again.", Toast.LENGTH_SHORT).show();

                           /* Toast.makeText(this, vehical_id+"vehicle", Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID)+"instructor", Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, MyApplication.getInstance().getFromSharedPreference(BATCH_ID)+"batch", Toast.LENGTH_SHORT).show();
                            Toast.makeText(this, user_id+"user", Toast.LENGTH_SHORT).show();
                    Toast.makeText(this, date+"date", Toast.LENGTH_SHORT).show();*/
                });
            }
        }).start();
    }

    // ── Stop Camera ───────────────────────────────────────────────────────────

    private void openStopCamera() {
        // Check CAMERA permission at runtime first
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    REQUEST_STOP_CAMERA_PERM);
            return;
        }
        launchStopCamera();
    }

    private void launchStopCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (cameraIntent.resolveActivity(getPackageManager()) == null) {
            Toast.makeText(this, "No camera app found", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
            File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            stopPhotoFile = File.createTempFile("STOP_" + timeStamp + "_", ".jpg", storageDir);
        } catch (IOException e) {
            Toast.makeText(this, "Error creating image file", Toast.LENGTH_SHORT).show();
            return;
        }
        stopPhotoUri = FileProvider.getUriForFile(
                this,
                getApplicationContext().getPackageName() + ".provider",
                stopPhotoFile
        );
        cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, stopPhotoUri);
        startActivityForResult(cameraIntent, REQUEST_STOP_IMAGE_CAPTURE);
    }

    // ── Stop Trip API ─────────────────────────────────────────────────────────

    private void demoStopTrip() {
        String tripId     = Preferance.getStringValue(getApplicationContext(), "trip_id");
        String endReading = edit_end_reading.getText().toString().trim();
        String endKm      = ""; // empty as per requirement
        String endTime    = new SimpleDateFormat("h:mm a", Locale.getDefault())
                .format(Calendar.getInstance().getTime());

        if (tripId.isEmpty()) {
            Toast.makeText(this, "Trip ID not found. Please start the trip first.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (stopPhotoFile == null || !stopPhotoFile.exists()) {
            Toast.makeText(this, "Please capture the stop meter photo first.", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Ending trip...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        // OkHttp multipart — same approach as demoStartTrip so the image is
        // never corrupted by Base64 / URL-encoding issues.
        new Thread(() -> {
            try {
                okhttp3.OkHttpClient client = new okhttp3.OkHttpClient.Builder()
                        .connectTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
                        .writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
                        .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
                        .build();

                okhttp3.MediaType imageType = okhttp3.MediaType.parse("image/jpeg");
                okhttp3.RequestBody imageBody = okhttp3.RequestBody.create(imageType, stopPhotoFile);

                okhttp3.MultipartBody requestBody = new okhttp3.MultipartBody.Builder()
                        .setType(okhttp3.MultipartBody.FORM)
                        .addFormDataPart("id",          tripId)
                        .addFormDataPart("end_time",    endTime)
                        .addFormDataPart("end_reading", endReading)
                        .addFormDataPart("end_lat_log", tvlat.getText().toString() + "," + tvlong.getText().toString())
                        .addFormDataPart("end_img", stopPhotoFile.getName(), imageBody)
                        .build();

                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url(Contract.DEMO_STOP_TRIP_API)
                        .post(requestBody)
                        .build();

                Log.d("DEMO_STOP_TRIP", "Sending multipart request to: " + Contract.DEMO_STOP_TRIP_API);
                Log.d("DEMO_STOP_TRIP", "Image file size: " + stopPhotoFile.length() + " bytes");

                okhttp3.Response response = client.newCall(request).execute();
                final String responseBody = response.body() != null ? response.body().string() : "";
                Log.d("DEMO_STOP_TRIP", "onResponse: " + responseBody);

                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    try {
                        JSONObject obj = new JSONObject(responseBody);
                        int success = obj.optInt("success", 0);
                        if (success == 1) {
                            // Clear saved trip_id after successful stop
                            Preferance.setStringValue(getApplicationContext(), "trip_id", "");

                            // Stop the 1-minute GPS tracking and keep the full
                            // travelled path visible on the map.
                            stopTripTracking();

                            String msg = obj.optString("message", "Trip ended successfully.");
                            Toast.makeText(PickupStudentActivity1.this, msg, Toast.LENGTH_SHORT).show();
                            // Reset UI back to OTP/start state
                            ll_otp.setVisibility(View.VISIBLE);
                            sEndTip.setVisibility(View.GONE);
                            ll_kilo.setVisibility(View.GONE);
                            ll_meter_camera.setVisibility(View.GONE);
                            if (endLinear != null) endLinear.setVisibility(View.GONE);
                        } else {
                            String msg = obj.optString("message", "Failed to end trip");
                            Toast.makeText(PickupStudentActivity1.this, msg, Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(PickupStudentActivity1.this,
                                "Response error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (Exception e) {
                Log.e("DEMO_STOP_TRIP", "Upload error: " + e.getMessage(), e);
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(PickupStudentActivity1.this,
                            "Network error. Please try again.", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
        }
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stop the location stream so no callback leaks past the activity.
        if (fusedLocationClient != null && tripLocationCallback != null) {
            fusedLocationClient.removeLocationUpdates(tripLocationCallback);
            tripLocationCallback = null;
        }
        if (carPathAnimator != null) {
            carPathAnimator.cancel();
            carPathAnimator = null;
        }
        if (textRecognizer != null) {
            textRecognizer.close();
            textRecognizer = null;
        }
    }

    private void StudentDetails() {
        ProgressDialog progressDialog = new ProgressDialog(PickupStudentActivity1.this);
        progressDialog.setMessage("Loading...");
        progressDialog.show();
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", user_id);

        Log.d("TAG", "StudentDetails: " + user_id + "    " + Contract.STUDENT_DETAILS);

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


    private void getLatLong() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION);
            return;
        }
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                lat1  = String.valueOf(location.getLatitude());
                long1 = String.valueOf(location.getLongitude());
                tvlat.setText(lat1);
                tvlong.setText(long1);

                // Feed into map fields and show marker
                lat   = location.getLatitude();
                longs = location.getLongitude();
                showCurrentLocationOnMap();
            }
        });
    }

    /** Places or moves the "current location" marker on the map. */
    private void showCurrentLocationOnMap() {
        if (googleMap == null) return;
        LatLng currentLatLng = new LatLng(lat, longs);
        googleMap.clear();
        googleMap.addMarker(new MarkerOptions()
                .position(currentLatLng)
                .title("Current Location"));
        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(currentLatLng, 16f));
    }

    // ── Live trip tracking ────────────────────────────────────────────────────

    /**
     * Starts continuous instructor tracking: a GPS fix is requested once every
     * minute from the moment the trip starts. Each fix updates the speed, the
     * travelled distance, the estimated fuel used and the path drawn on the map.
     */
    private void startTripTracking() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            pendingTripTracking = true;
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION);
            Toast.makeText(this, "Location permission is required to track the trip",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        resetTripTrackingState();
        isTripTracking = true;
        pendingTripTracking = false;

        // Draw the starting point and place the car immediately instead of
        // waiting a full minute for the first GPS fix.
        seedTripStartPoint();

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        LocationRequest locationRequest = new LocationRequest.Builder(TRIP_TRACK_INTERVAL_MS)
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY)
                .setMinUpdateIntervalMillis(TRIP_TRACK_INTERVAL_MS)
                .setMinUpdateDistanceMeters(0)
                .build();

        tripLocationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult locationResult) {
                if (locationResult == null) return;
                for (Location location : locationResult.getLocations()) {
                    onTripLocation(location);
                }
            }
        };

        fusedLocationClient.requestLocationUpdates(locationRequest, tripLocationCallback,
                Looper.getMainLooper());

        if (llTripStats != null) llTripStats.setVisibility(View.VISIBLE);
        updateTripStatsUi(0.0);

        Toast.makeText(this, "Trip tracking started (location every 1 minute)",
                Toast.LENGTH_SHORT).show();
    }

    /**
     * Stops the location updates. The polyline with the complete start-to-stop
     * path stays on the map so the instructor can review the driven route.
     */
    private void stopTripTracking() {
        if (fusedLocationClient != null && tripLocationCallback != null) {
            fusedLocationClient.removeLocationUpdates(tripLocationCallback);
        }
        tripLocationCallback = null;
        isTripTracking = false;
        pendingTripTracking = false;
        lastTripLocation = null;

        fitTripPathOnMap();

        DecimalFormat formatter = new DecimalFormat("#0.00");
        Toast.makeText(this, "Trip stopped. Distance: " + formatter.format(tripDistanceKm)
                        + " km, Fuel used: " + formatter.format(tripFuelLitres) + " L",
                Toast.LENGTH_LONG).show();
    }

    /** Handles a single GPS fix: speed, distance, fuel and map path. */
    private void onTripLocation(Location location) {
        if (location == null || !isTripTracking) return;

        // Speed in km/h (prefer the value reported by the GPS chip)
        double speedKmh = 0.0;
        if (location.hasSpeed()) {
            speedKmh = location.getSpeed() * 3.6;
        } else if (lastTripLocation != null) {
            long elapsedMs = location.getTime() - lastTripLocation.getTime();
            if (elapsedMs > 0) {
                speedKmh = (location.distanceTo(lastTripLocation) / (elapsedMs / 1000.0)) * 3.6;
            }
        }

        // Distance of this one-minute segment (ignoring tiny GPS jitter)
        if (lastTripLocation != null) {
            double segmentMeters = location.distanceTo(lastTripLocation);
            if (segmentMeters >= MIN_SEGMENT_METERS) {
                tripDistanceKm += segmentMeters / 1000.0;
            }
        }
        lastTripLocation = location;

        // Fuel used = distance covered / vehicle mileage
        tripFuelLitres = tripDistanceKm / VEHICLE_MILEAGE_KM_PER_LITRE;

        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        tvlat.setText(String.valueOf(location.getLatitude()));
        tvlong.setText(String.valueOf(location.getLongitude()));

        appendTripPathPoint(latLng);
        animateCarTo(latLng);
        updateTripStatsUi(speedKmh);

        skilometer.setText(new DecimalFormat("#0.00").format(tripDistanceKm) + " KM");

        // Keep the existing 5 km warning, but ring only once per trip.
        if (tripDistanceKm >= 5 && !fiveKmAlertShown) {
            fiveKmAlertShown = true;
            getSound(1);
        }

        Log.d("TRIP_TRACK", "lat=" + location.getLatitude()
                + " lng=" + location.getLongitude()
                + " speed=" + speedKmh + " km/h dist=" + tripDistanceKm
                + " km fuel=" + tripFuelLitres + " L");
    }

    /** Appends the fix to the travelled path and redraws the polyline. */
    private void appendTripPathPoint(LatLng latLng) {
        tripPathPoints.add(latLng);
        if (googleMap == null) return;

        if (tripPathPolyline == null) {
            tripPathPolyline = googleMap.addPolyline(new PolylineOptions()
                    .width(10f)
                    .color(Color.parseColor("#1E88E5"))
                    .geodesic(true)
                    .addAll(tripPathPoints));
        } else {
            tripPathPolyline.setPoints(tripPathPoints);
        }

        if (tripStartMarker == null && !tripPathPoints.isEmpty()) {
            tripStartMarker = addOriginDestinationMarkerAndGet(tripPathPoints.get(0));
            tripStartMarker.setTitle("Trip Start");
        }
    }

    /**
     * Drives the car marker smoothly from its current position to the latest fix,
     * so the car visibly moves along the polyline instead of jumping.
     */
    private void animateCarTo(LatLng destination) {
        if (googleMap == null || destination == null) return;

        if (mMarker == null) {
            mMarker = addCarMarkerAndGet(destination);
            mMarker.setAnchor(0.5f, 0.5f);
            return;
        }

        final LatLng start = mMarker.getPosition();
        if (start == null) {
            mMarker.setPosition(destination);
            return;
        }
        if (start.latitude == destination.latitude
                && start.longitude == destination.longitude) {
            return; // no movement
        }

        // Cancel a running animation so the car starts from where it is now.
        if (carPathAnimator != null) {
            carPathAnimator.cancel();
        }

        final LatLng end = destination;
        final float rotation = MapUtils.getRotation(start, end);

        // Scale the animation to the length of the segment so the car appears to
        // drive along the polyline at a natural pace (1.5 s to 12 s).
        float[] distanceMeters = new float[1];
        Location.distanceBetween(start.latitude, start.longitude,
                end.latitude, end.longitude, distanceMeters);
        long durationMs = (long) Math.max(1500, Math.min(12000, distanceMeters[0] * 12));

        carPathAnimator = ValueAnimator.ofFloat(0f, 1f);
        carPathAnimator.setDuration(durationMs);
        carPathAnimator.setInterpolator(new LinearInterpolator());
        carPathAnimator.addUpdateListener(animation -> {
            float fraction = (float) animation.getAnimatedValue();
            LatLng position = new LatLng(
                    start.latitude + (end.latitude - start.latitude) * fraction,
                    start.longitude + (end.longitude - start.longitude) * fraction);
            mMarker.setPosition(position);
            mMarker.setAnchor(0.5f, 0.5f);
            if (rotation != 0.0f) {
                mMarker.setRotation(rotation);
            }
            // Keep the camera centred on the moving car.
            googleMap.moveCamera(CameraUpdateFactory.newLatLng(position));
        });
        carPathAnimator.start();
    }

    /** Refreshes the speed / distance / fuel labels shown on the map. */
    private void updateTripStatsUi(double speedKmh) {
        DecimalFormat formatter = new DecimalFormat("#0.00");
        if (tvSpeed != null) {
            tvSpeed.setText(String.format(Locale.getDefault(), "Speed : %.0f km/h", speedKmh));
        }
        if (tvDistance != null) {
            tvDistance.setText("Distance : " + formatter.format(tripDistanceKm) + " km");
        }
        if (tvFuel != null) {
            tvFuel.setText("Fuel used : " + formatter.format(tripFuelLitres) + " L");
        }
    }

    /** Seeds the trip path with the last known location so it shows immediately. */
    private void seedTripStartPoint() {
        if (googleMap == null) return;
        try {
            double seedLat = Double.parseDouble(tvlat.getText().toString().trim());
            double seedLng = Double.parseDouble(tvlong.getText().toString().trim());
            if (seedLat == 0.0 && seedLng == 0.0) return;

            LatLng start = new LatLng(seedLat, seedLng);
            appendTripPathPoint(start);
            if (mMarker == null) {
                mMarker = addCarMarkerAndGet(start);
            } else {
                mMarker.setPosition(start);
            }
            mMarker.setAnchor(0.5f, 0.5f);
            animateCamera(start);
        } catch (NumberFormatException ignored) {
            // No last known position yet; the first GPS fix will seed the path.
        }
    }

    /** Clears every value from the previous trip before a new one starts. */
    private void resetTripTrackingState() {
        tripDistanceKm = 0.0;
        tripFuelLitres = 0.0;
        fiveKmAlertShown = false;
        lastTripLocation = null;
        tripPathPoints.clear();

        if (carPathAnimator != null) {
            carPathAnimator.cancel();
            carPathAnimator = null;
        }
        if (tripPathPolyline != null) {
            tripPathPolyline.remove();
            tripPathPolyline = null;
        }
        if (tripStartMarker != null) {
            tripStartMarker.remove();
            tripStartMarker = null;
        }
        updateTripStatsUi(0.0);
    }

    /** Zooms the map so the whole start-to-stop path is visible. */
    private void fitTripPathOnMap() {
        if (googleMap == null || tripPathPoints.size() < 2) return;
        try {
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            for (LatLng point : tripPathPoints) {
                builder.include(point);
            }
            googleMap.animateCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), 80));
        } catch (Exception e) {
            Log.e("TRIP_TRACK", "Could not fit path bounds", e);
        }
    }

 /*   private void startPoints() {
        SimpleDateFormat timeStampFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date myDate = new Date();
        String date = timeStampFormat.format(myDate);
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("start_lattitude", tvlat.getText().toString().trim());
            requestJson.put("start_longitude", tvlong.getText().toString().trim());
            requestJson.put("student_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            requestJson.put("instructor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID1));
            requestJson.put("date", date);
            new NetworkRequestUtil(this).postData(Contract.AddLatLong, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) throws JSONException {
                    LoginModel loginModel = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (loginModel != null) {
                        if (loginModel.getSuccess() == 1) {
                            Toast.makeText(PickupStudentActivity1.this, "Start", Toast.LENGTH_SHORT).show();
                            //MyApplication.getInstance().addToSharedPreference(IDD, loginModel.getData().getId());
                            //Toast.makeText(InstructorLoginActivity.this, loginModel.getData().getId() + "", Toast.LENGTH_SHORT).show();

                        } else {

                            //finish();
                        }
                    }


                }

                //@Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {

        }
    }
*/

}