package com.worldplanetesolution.aadarshcabuser.fragment.instructor;


import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID1;

import android.Manifest;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.JointType;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.SquareCap;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.gson.Gson;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.Inst_StudentActivity1;
import com.worldplanetesolution.aadarshcabuser.activity.instractor.SecondActivity;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.BatchesAdapter;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.BatchesModel;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.model.PurposeListModel;
import com.worldplanetesolution.aadarshcabuser.model.SaveLatLongsModel;
import com.worldplanetesolution.aadarshcabuser.tracking.Common;
import com.worldplanetesolution.aadarshcabuser.tracking.GPSTracker;
import com.worldplanetesolution.aadarshcabuser.tracking.IGoogleAPI;
import com.worldplanetesolution.aadarshcabuser.tracking.MapUtils;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;
import retrofit2.Call;
import retrofit2.Callback;

/**
 * A simple {@link Fragment} subclass.
 */
public class BatchesFragment1 extends Fragment implements OnMapReadyCallback {
    String lat1 = "";
    String long1 = "";
    private GoogleApiClient googleApiClient;

    LocationRequest locationRequest;
    TextView tvlat, tvlong;
    Location location1;
    private static final int REQUEST_LOCATION = 1;
    private ConstraintLayout batche_view;
    private Calendar calendar;
    private TextView iName, iAddress, iCar, iNum;
    EditText edReason;
    CircleImageView instImage;
    String userId = "";
    SQLiteDataHelpers db;
    private RecyclerView recycler4;
    private BatchesAdapter adapter;
    public ArrayList<BatchesModel> batchesModels = new ArrayList<>();
    public ArrayList<PurposeListModel> purposeListModels = new ArrayList<>();
    Spinner spinVehicle, spinPurpose;
    String[] values =
            {"pickup", "student", "rto"};


    List<String> vehiList = new ArrayList<>();
    List<String> purposenameList = new ArrayList<>();
    List<String> vehiNoList = new ArrayList<>();
    List<String> vehiNoId = new ArrayList<>();
    List<String> purposeList = new ArrayList<>();
    Button btnStartTrip, btnendtrip;
    TextView txtheading1;

    private GoogleMap mMap;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    SupportMapFragment mapFragment;
    // LocationRequest mLocationRequest;
    //int INTERVAL = 1000;
    // private static int FASTEST_INTERVAL = 3000;
    private LatLng startPosition, endPosition, currentPosition, finaldestination;
    private Marker pickupLocationMarker;
    ArrayList<LatLng> mLngArrayList = new ArrayList<>();
    private String nDestination = "", nSource = "";
    private GoogleApiClient nGoogleApiClient;
    public static final int REQUEST_CHECK_SETTINGS = 123;
    public static final int RequestPermissionCode = 1;
    LocationManager locationManager;
    Location location;
    private FusedLocationProviderClient mFusedLocationClient;
    Double currentLatitude, currentLongitude;
    private IGoogleAPI mService;
    private List<LatLng> polyLineList;
    private PolylineOptions polylineOptions, blackPolylineOptions;
    private Polyline blackPolyline, greyPolyline;
    private int index, next;
    private float v;
    private double lat, lng;
    private String destination = "21.115620,79.033542";
    Marker mCurrLocationMarker;
    LocationManager mgr;
    boolean GpsStatus;
    private static final int REQUEST_COARSE_LOCATION = 200;

    public BatchesFragment1() {

    }

    final int[] index1 = {0};

    private Handler handler11;
    private Runnable myRunnable11;

    LocationListener locationListener;

    //NEW TRACKING//
    private final int MY_LOCATION_REQUEST_CODE = 100;
    private Handler handler;
    private Marker m;

    public final static int SENDING = 1;
    public final static int CONNECTING = 2;
    public final static int ERROR = 3;
    public final static int SENT = 4;
    public final static int SHUTDOWN = 5;

    private static final String TAG = "LocationActivity";
    private static final long INTERVAL = 1000 * 10;
    private static final long FASTEST_INTERVAL = 1000 * 5;

    LocationRequest mLocationRequest;

    public int PERMISSION_ALL = 1;

    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;

    String vehical_id = "";

    String stringLatitude = "";
    String stringLongitude = "";

    String Start_Date_time = "";
    String Start_time = "";

    ArrayList<SaveLatLongsModel> saveLatLongsModels = new ArrayList<>();
    JSONArray details = new JSONArray();
    ProgressDialog progressDialog = null;

    String purposename = "";
//    ProgressDialog progressDialog = null;
//    LocationUtil location1 = null;


    public String[] PERMISSION = {Manifest.permission.INTERNET,
            Manifest.permission.CALL_PHONE,
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.ACCESS_NETWORK_STATE,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.CAMERA,
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE};


    protected void createLocationRequest() {
        mLocationRequest = new LocationRequest();
        mLocationRequest.setInterval(INTERVAL);
        mLocationRequest.setFastestInterval(FASTEST_INTERVAL);
        mLocationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

    }

    Runnable drawPathRunnable = new Runnable() {
        @Override
        public void run() {
            if (index < polyLineList.size() - 1) {
                index++;
                next = index + 1;
            }
            if (index < polyLineList.size() - 1) {
                startPosition = polyLineList.get(index);
                endPosition = polyLineList.get(next);
            }

            ValueAnimator valueAnimator = ValueAnimator.ofFloat(0, 1);
            valueAnimator.setDuration(3000);
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    v = valueAnimator.getAnimatedFraction();
                    lng = v * endPosition.longitude + (1 - v) * startPosition.longitude;
                    lat = v * endPosition.latitude + (1 - v) * startPosition.latitude;
                    LatLng newPos = new LatLng(lat, lng);
                    pickupLocationMarker.setPosition(newPos);
                    pickupLocationMarker.setAnchor(0.5f, 0.5f);
                    pickupLocationMarker.setRotation(getBearing(startPosition, newPos));
                    mMap.moveCamera(CameraUpdateFactory.newCameraPosition(
                            new CameraPosition.Builder()
                                    .target(newPos)
                                    .zoom(15.0f)
                                    .build()
                    ));
                }
            });

            valueAnimator.start();
            handler.postDelayed(this, 3000);
        }
    };

    private float getBearing(LatLng startPosition, LatLng endPosition) {
        double lat = Math.abs(startPosition.latitude - endPosition.latitude);
        double lng = Math.abs(startPosition.longitude - endPosition.longitude);

        if (startPosition.latitude < endPosition.latitude && startPosition.longitude < endPosition.longitude)
            return (float) (Math.toDegrees(Math.atan(lng / lat)));
        else if (startPosition.latitude >= endPosition.latitude && startPosition.longitude < endPosition.longitude)
            return (float) ((90 - Math.toDegrees(Math.atan(lng / lat))) + 90);
        else if (startPosition.latitude >= endPosition.latitude && startPosition.longitude >= endPosition.longitude)
            return (float) (Math.toDegrees(Math.atan(lng / lat)) + 180);
        else if (startPosition.latitude < endPosition.latitude && startPosition.longitude >= endPosition.longitude)
            return (float) ((90 - Math.toDegrees(Math.atan(lng / lat))) + 270);
        return -1;
    }


    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_instructor_dash_board, container, false);
        batche_view = view.findViewById(R.id.batches);
        recycler4 = view.findViewById(R.id.recycler4);
        iName = view.findViewById(R.id.iName);
        iAddress = view.findViewById(R.id.iAddress);
        iCar = view.findViewById(R.id.iCar);
        iNum = view.findViewById(R.id.iNum);
        instImage = view.findViewById(R.id.instImage);
        spinVehicle = view.findViewById(R.id.spinvehicle);
        spinPurpose = view.findViewById(R.id.spinpurpose);
        btnStartTrip = view.findViewById(R.id.btnstarttrip);
        btnendtrip = view.findViewById(R.id.btnendtrip);
        txtheading1 = view.findViewById(R.id.txtheading1);
        edReason = view.findViewById(R.id.reason);
        getDeviceId();



//        location1 = new LocationUtil(BatchesFragment.this.getActivity(), new locationListener() {
//            @Override
//            public void locationResponse(LocationResult response) {
//
//            }
//        });
        tvlat = view.findViewById(R.id.latTextView);
        tvlong = view.findViewById(R.id.lonTextView);
        getLatLong();

        polyLineList = new ArrayList<>();
        mService = Common.getIGoogleAPI();

        mLocationRequest = LocationRequest.create();
        mLocationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        mLocationRequest.setInterval(1000);
        mLocationRequest.setFastestInterval(1000);

        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder().addLocationRequest(mLocationRequest);
        builder.setAlwaysShow(true);
        Task<LocationSettingsResponse> result = LocationServices.getSettingsClient(getContext())
                .checkLocationSettings(builder.build());

        result.addOnCompleteListener(new OnCompleteListener<LocationSettingsResponse>() {
            @Override
            public void onComplete(@NonNull Task<LocationSettingsResponse> task) {

                try {
                    LocationSettingsResponse response = task.getResult(ApiException.class);
                    Toast.makeText(getActivity(), "GPS is already tured on", Toast.LENGTH_SHORT).show();

                } catch (ApiException e) {

                    switch (e.getStatusCode()) {
                        case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                            try {
                                ResolvableApiException resolvableApiException = (ResolvableApiException) e;
                                resolvableApiException.startResolutionForResult(getActivity(), REQUEST_CHECK_SETTINGS);
                            } catch (IntentSender.SendIntentException ex) {
                                ex.printStackTrace();
                            }
                            break;

                        case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                            //Device does not have location
                            break;
                    }
                }
            }
        });


        enableMyLocationIfPermitted();
//        mapFragment = (SupportMapFragment)
//                this.getChildFragmentManager().findFragmentById(R.id.map);


        Log.d("mapfrag", "mapfrag" + mapFragment);


        spinVehicle.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // your code here

//                String value = vehiList.get(position);
//                String gadiNo = vehiNoList.get(position);
//                vehical_id = vehiNoId.get(position);
//                Log.d("TAg","Vehical id response = "+vehical_id);
                // Toast.makeText(getActivity(), value, Toast.LENGTH_LONG).show();
//                Log.d("Vehicle Name", "Vehicle Name" + value + gadiNo);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here


            }
        });

        spinPurpose.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // your code here
                Preferance.setStringValue(getContext(), "purpose", purposeListModels.get(position).getId());
                purposename = purposeListModels.get(position).getPurepose().toLowerCase();
                // Toast.makeText(getActivity(), value, Toast.LENGTH_LONG).show();
                Log.d("Vehicle Name", "purpose name Name" + position + " " + purposeListModels.get(position).getId());

                if (purposename.equalsIgnoreCase("Office Work")) {
                    edReason.setVisibility(View.VISIBLE);
                    btnStartTrip.setText("Start Trip");
                    startPoints0();
                } else {
                    btnStartTrip.setText("Proceed");
                    edReason.setVisibility(View.GONE);

                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here


            }
        });


        //   locationManager = (LocationManager) getActivity().getSystemService(Context.LOCATION_SERVICE);


// Register the listener with the Location Manager to receive location updates


        btnStartTrip.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        DateFormat df = new SimpleDateFormat("h:mm a");
                        String date = df.format(Calendar.getInstance().getTime());
                        Log.d("TAG", "onCreate: TEST = " + date);
                        Start_Date_time = "" + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()) + " " + new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
                        Start_time = date;

                        spinPurpose.setEnabled(false);
                        spinPurpose.setClickable(false);

                        Log.d("TAg", "Vehical id response = " + vehical_id);
//                        mapFragment.getMapAsync((OnMapReadyCallback) BatchesFragment.this);
//                        mgr =
//                                (LocationManager) getActivity().getSystemService(Context.LOCATION_SERVICE);

                        if (!hasPremission(getContext(), PERMISSION)) {
                            Log.d("TAG GGG ", "GGGGGGGGGG  ");
                            ActivityCompat.requestPermissions(getActivity(), PERMISSION, PERMISSION_ALL);
                            btnendtrip.setVisibility(View.VISIBLE);
                            btnStartTrip.setVisibility(View.GONE);
                            index1[0] = 1;
//                            setHandlerNew(1);
//                            SaveInstrattionData();
//                            handlerMethod(1);
                            Preferance.setStringValue(getContext(), "start", "true");
                            if (purposename.equals("pickup") || purposename.equals("training")) {
                                Intent intent = new Intent(getContext(), Inst_StudentActivity1.class);
                                intent.putExtra("vehical_id", vehical_id);
                                getContext().startActivity(intent);
                            } else {
                                Intent intent1 = new Intent(getContext(), SecondActivity.class);
                                getContext().startActivity(intent1);
                            }
                        } else {
                            Preferance.setStringValue(getContext(), "start", "false");
                            if (purposename.equals("pickup") || purposename.equals("training")) {
                                Log.d("TAG GGG ", "jjjjjjjjjjj  ");
                                Intent intent = new Intent(getContext(), Inst_StudentActivity1.class);
                                getContext().startActivity(intent);
                            } else {
                                Intent intent1 = new Intent(getContext(), SecondActivity.class);
                                getContext().startActivity(intent1);
                            }
                        }


//                        btnendtrip.setVisibility(View.VISIBLE);
//                        btnStartTrip.setVisibility(View.GONE);
//                        txtheading1.setVisibility(View.GONE);
//
////
//
//
                        recycler4.setVisibility(View.GONE);


//                        Log.d("test", "test" + mgr);
//                        locationListener = new LocationListener() {
//                            @Override
//                            public void onLocationChanged(Location location) {
//                                Log.i("LOCATION", String.valueOf(location.getLongitude()));
//                                currentLatitude = location.getLatitude();
//                                currentLongitude = location.getLongitude();
//                                Log.i("LOCATIONLat", "LOCATIONLat" + currentLatitude);
//                                Log.i("LOCATIONLat2", "LOCATIONLat2" + currentLongitude);
//                                LatLng coordinate = new LatLng(currentLatitude, currentLongitude);
//                                mMap.addMarker(new MarkerOptions()
//                                        .position(coordinate)
//                                        .title("Current Location")
//                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));
//
//                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(coordinate, 18.0f));
//                                //Toast.makeText(getApplicationContext(),location.toString(),Toast.LENGTH_SHORT).show();
//
//
//                            }
//
//
//                            @Override
//                            public void onStatusChanged(String provider, int status, Bundle extras) {
//
//                            }
//
//                            @Override
//                            public void onProviderEnabled(String provider) {
//
//                            }
//
//                            @Override
//                            public void onProviderDisabled(String provider) {
//
//                            }
//
//                        };


//


//                        if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//                            ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
//                        } else {
//                            mgr.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 10, locationListener);
//
//
//                        }

                    }


//                    private FragmentManager getChildFragmentManager() {
//                        return null;
//                    }


                });


        btnendtrip.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        getAuthTokenEnd();
                        Preferance.setStringValue(getContext(), "start", "false");

                        spinPurpose.setEnabled(true);
                        spinPurpose.setClickable(true);


//                            mLngArrayList.clear();
//                            mMap.clear();
//
                        Toast.makeText(getContext(), "Trip End Successfully", Toast.LENGTH_SHORT).show();
                        startPoints();
                        index1[0] = 0;
                        handlerMethod(0);
                        btnendtrip.setVisibility(View.GONE);
                        btnStartTrip.setVisibility(View.VISIBLE);
////
//                        mapFragment.getMapAsync((OnMapReadyCallback) BatchesFragment.this);
//
//
//
//                        LocationManager mgr =
//                                (LocationManager) getActivity().getSystemService(Context.LOCATION_SERVICE);
//
//                        locationListener = new LocationListener() {
//                            @Override
//                            public void onLocationChanged(Location location) {
//                                Log.i("LOCATION", String.valueOf(location.getLongitude()));
//                                currentLatitude = location.getLatitude();
//                                currentLongitude = location.getLongitude();
//                                Log.i("LOCATIONLat", "LOCATIONLat" + currentLatitude);
//                                Log.i("LOCATIONLat2", "LOCATIONLat2" + currentLongitude);
//                                LatLng coordinate = new LatLng(currentLatitude, currentLongitude);
//                                mMap.addMarker(new MarkerOptions()
//                                        .position(coordinate)
//                                        .title("Current Location")
//                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));
//
//                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(coordinate, 18.0f));
//                                //Toast.makeText(getApplicationContext(),location.toString(),Toast.LENGTH_SHORT).show();
//
//
//                            }
//
//
//                            @Override
//                            public void onStatusChanged(String provider, int status, Bundle extras) {
//
//                            }
//
//                            @Override
//                            public void onProviderEnabled(String provider) {
//
//                            }
//
//                            @Override
//                            public void onProviderDisabled(String provider) {
//
//                            }
//
//                        };
//
//                        if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//                            ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
//                        } else {
//                            mgr.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 10, locationListener);
//                        }
//
//                        recycler4.setVisibility(View.VISIBLE);
//                        txtheading1.setVisibility(View.VISIBLE);


                    }


                    private FragmentManager getChildFragmentManager() {
                        return null;
                    }


                });


        db = new SQLiteDataHelpers(getContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");
        //Toast.makeText(getContext(), "ID:" + userId, Toast.LENGTH_SHORT).show();

        InstructorDetails();

        instructorDetails1();

//        getPurpose();
//        getDeviceId();
//        getAuthToken();
        recycler4.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getContext(),
                LinearLayoutManager.VERTICAL,
                false);
        recycler4.setLayoutManager(manager);

        Batches();
        Log.d("userid", "userid" + userId);
//        vehicleList();

        return view;


        //tvTime = view.findViewById(R.id.tvTime);
    }

    public void getDeviceId() {
        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setMessage("Loading...");
        progressDialog.setCancelable(false);
        progressDialog.show();
        try {
//    ArrayList< HashMap < String,String> > list =  new ArrayList<>();
//    list.add(saveLatLongsModels);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("student_id", "0");
//            jsonObject.put("instractor_id", userId);
            jsonObject.put("instractor_id", "75");
//            jsonObject.put("student_id", "0");
//            jsonObject.put("start_time", Start_time);
//            jsonObject.put("end_time", date);
//            jsonObject.put("vehical_id", vehical_id);

//    JSONArray jsonArray = new JSONArray(saveLatLongsModels);
            jsonObject.put("details", details);


            Log.d("TAG", "SaveInstrattionData: " + jsonObject.toString());

            JsonObjectRequest jsonRequest = new JsonObjectRequest(
                    Request.Method.POST, Contract.Device_ID,
                    jsonObject,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            try {
                                String status = "" + response.getInt("success");
//                        ManageData(response);
//                            progressDialog.dismiss();
                                Log.d("TAG", "Response = " + response.toString());
//                            progressDialog.dismiss();
//                            try {
                                if (status.equals("1")) {
                                    JSONArray vehicleArray = response.getJSONArray("vehicaleInfo");
                                    Log.d("TAG", "vehicleArray length: " + vehicleArray.length());
                                    
                                    // Handle nested array structure
                                    if (vehicleArray.length() > 0 && vehicleArray.getJSONArray(0).length() > 0) {
                                        JSONArray vehicles = vehicleArray.getJSONArray(0);
                                        Log.d("TAG", "vehicles length: " + vehicles.length());
                                        
                                        for (int i = 0; i < vehicles.length(); i++) {
                                            JSONObject jsonObject1 = vehicles.getJSONObject(i);
                                            String vehicleName = jsonObject1.getString("model_name") + " " + jsonObject1.getString("veh_reg_no");
                                            
                                            Log.d("TAG", "Vehicle " + i + ": " + vehicleName);
                                            Log.d("TAG", "  model_name: " + jsonObject1.getString("model_name"));
                                            Log.d("TAG", "  veh_reg_no: " + jsonObject1.getString("veh_reg_no"));
                                            Log.d("TAG", "  device_id: " + jsonObject1.getString("device_id"));
                                            
                                            // Store first vehicle's device_id as default
                                            if (i == 0) {
                                                Preferance.setStringValue(getContext(), "device_id", "");
                                            }
                                            
                                            vehiList.add(vehicleName);
                                            vehiNoList.add(jsonObject1.getString("veh_reg_no"));
                                            if (jsonObject1.has("id")) {
                                                vehiNoId.add(jsonObject1.getString("id"));
                                            }
                                        }
                                        
                                        // Set first vehicle as default selection
                                        if (vehiNoId.size() > 0) {
                                            vehical_id = vehiNoId.get(0);
                                        }
                                        
                                        Log.d("TAG", "Total vehicles in list: " + vehiList.size());
                                        ArrayAdapter<String> adapter = new ArrayAdapter<String>(getActivity(), android.R.layout.simple_spinner_item, vehiList);
                                        adapter.setDropDownViewResource(android.R.layout.simple_dropdown_item_1line);
                                        spinVehicle.setAdapter(adapter);
                                        
                                        getPurpose();
                                    } else {
                                        Log.d("TAG", "vehicles array is empty");
                                        Toast.makeText(getContext(), "Vehical Data Not Found", Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    Toast.makeText(getContext(), "Vehical Data Not Found", Toast.LENGTH_SHORT).show();
                                }
                                progressDialog.dismiss();
                            } catch (JSONException e) {
                                e.printStackTrace();
                                progressDialog.dismiss();
                            }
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
            jsonRequest.setRetryPolicy(new DefaultRetryPolicy(15000,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            AppController.getInstance(getContext()).addToRequest(jsonRequest);

        } catch (JSONException e) {
            e.printStackTrace();
        }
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
        Log.d("TAg", "Vehical id response = " + vehical_id);

        myRunnable11 = new Runnable() {
            @Override
            public void run() {

                Log.d("TAG", "RRRRRR = " + value);
                if (!(value == 0)) {
                    handler11.postDelayed(myRunnable11, 3000);
                    GPSTracker gpsTracker = new GPSTracker(getActivity());
                    try {
//                       stringLatitude = String.valueOf(gpsTracker.getLatitude());
                        Log.d("TAG", stringLatitude);

//                       stringLongitude = String.valueOf(gpsTracker.getLongitude());
                        Log.d("TAG", stringLongitude);

                        String country = gpsTracker.getCountryName(getActivity());
                        Log.d("TAG", country);

                        String city = gpsTracker.getLocality(getActivity());
                        Log.d("TAG", city);

                        String postalCode = gpsTracker.getPostalCode(getActivity());

                        Log.d("TAG", postalCode);
                        String addressLine = gpsTracker.getAddressLine(getActivity());
                        Log.d("TAG", addressLine);
                    } catch (NullPointerException e) {
                        e.printStackTrace();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (stringLatitude.trim().equals("0.0")) {

                    } else {
                        getData1();

                    }

                    Log.d("TAG", "RRRRRR 1212 = " + value);

//                   location1 = new LocationUtil(BatchesFragment.this.getActivity(), new locationListener() {
//                       @Override
//                       public void locationResponse(LocationResult response) {
//                           double lat=response.getLastLocation().getLatitude();
//                           double longs=response.getLastLocation().getLongitude();
//                           Log.d("TAG", "displayLocation: "+lat+","+ longs);
////                        displayLocation();
//                           LatLng latLng1 = new LatLng(lat,longs);
//                           Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
//                           targetLocation.setLatitude(lat);
//                           targetLocation.setLongitude(longs);
//                           SaveInstrattionData();
//                       }
//                   });
                } else {
                    handler11.removeCallbacks(myRunnable11);
                    Toast.makeText(getContext(), "Trip Ends", Toast.LENGTH_SHORT).show();
                }
            }
        };

        handler11.postDelayed(myRunnable11, 5000);


    }

//    public void setHandlerNew(int value) {
//        handler11 = new Handler();
//        myRunnable11 = new Runnable() {
//            @Override
//            public void run() {
//                Log.d("TAG", "RRRRRR = " + value);
//                if (!(value == 0)) {
//                    handler11.postDelayed(myRunnable11, 3000);
//
//                    StringRequest stringRequest = new StringRequest(Request.Method.GET, "http://207.180.241.76/api/v1/FetchCurrent/358735071459191", new Response.Listener<String>() {
//                        @Override
//                        public void onResponse(String s) {
//                            Log.d("TAG","Response "+s);
//                        }
//                    }, new Response.ErrorListener() {
//                        @Override
//                        public void onErrorResponse(VolleyError volleyError) {
//                            Log.d("TAG","Response "+volleyError.getMessage());
//                        }
//                    });
//
//                    stringRequest.setRetryPolicy(new DefaultRetryPolicy(5000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
//                    RequestQueue requestQueue = Volley.newRequestQueue(getActivity());
//                    requestQueue.add(stringRequest);
////
////                    location=new LocationUtil(DriverInstrationActivity.this, new locationListener() {
////                        @Override
////                        public void locationResponse(LocationResult response) {
////                            // refresh current location
////                            double lat=response.getLastLocation().getLatitude();
////                            double longs=response.getLastLocation().getLongitude();
////                            Log.d("TAG", "displayLocation: 11  "+lat+","+ longs);
//////                        displayLocation();
////
////                            stringLatitude = String.valueOf(lat);
////                            stringLongitude = String.valueOf(longs);
////                            LatLng latLng1 = new LatLng(lat,longs);
////                            Location targetLocation = new Location(LocationManager.GPS_PROVIDER);
////                            targetLocation.setLatitude(lat);
////                            targetLocation.setLongitude(longs);
//////                            locationList.add(latLng1);
//////                        showPath(locationList);
//////                        animateMarkerNew(targetLocation, mMarker);
////                            if (status == true) {
////                                SaveInstrattionData();
////                                try {
////                                    LatlngCalc(latLng1);
////                                } catch (JSONException e) {
////                                    e.printStackTrace();
////                                }
////                            }
////                            updateCarLocation1(targetLocation,latLng1,movingCabMarker);
////                        }
////                    });
//
//
//                } else {
//                    handler11.removeCallbacks(myRunnable11);
//                    Toast.makeText(getActivity(), "Trip Ends", Toast.LENGTH_SHORT).show();
//                }
//            }
//        };
//        handler11.postDelayed(myRunnable11, 3000);
//    }

//    private void SaveInstrattionData() {
//        Map<String, String> params = new HashMap<>();
//        params.put("instructor_id", userId);
//        params.put("vehicle_id",vehical_id);
//        params.put("purpose_id", userId);
//        params.put("latitude",stringLatitude);
//        params.put("longitude", stringLongitude);
//        params.put("reason","");
//        params.put("status","1");
//        params.put("student_id","0");
//
//        Preferance.setStringValue(getContext(),"instructor_id",userId);
//        Preferance.setStringValue(getContext(),"vehicle_id",vehical_id);
//        Preferance.setStringValue(getContext(),"purpose_id","10");
//
////        JSONObject parameters = new JSONObject(params);
////        JsonObjectRequest jsonRequest = new JsonObjectRequest(
////                Request.Method.POST,
////                Contract.BASE_URL + Contract.Instratuctor_Add_Loaction,
////                parameters,
////                new Response.Listener<JSONObject>() {
////                    @Override
////                    public void onResponse(JSONObject response) {
//////                        ManageData(response);
////
////                        Log.d("TAG","Response = "+response);
////
////                    }
////                },
////                new Response.ErrorListener() {
////                    @Override
////                    public void onErrorResponse(VolleyError error) {
////                    }
////                }
////        );
////        AppController.getInstance(getContext()).addToRequest(jsonRequest);
//    }

    private void callMyMethod() {
        Log.d("TAAG", "Handler");
    }

    private boolean hasPremission(Context context, String[] Permission) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && context != null && Permission != null) {
            for (String permission : Permission) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;

                }

            }

        }
        return true;
    }

    public String Batches() {

        Map<String, String> params = new HashMap<>();
        params.put("instrctor_id", userId);

        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST, Contract.BATCHES,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        ManageData(response);

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                    }
                }
        );
        AppController.getInstance(getContext()).addToRequest(jsonRequest);
        return "Done";
    }

    public void getPurpose() {

//        Log.d("TAG", "onResponse: purpose = ");
//        StringRequest stringRequest = new StringRequest(Request.Method.GET, Contract.Purpose_list, new Response.Listener<String>() {
//            @Override
//            public void onResponse(String s) {
//
//                JSONObject jsonObject = null;
//                try{
//                    purposeListModels.clear();
//                    Log.d("TAG", "onResponse: purpose = "+s);
//                    jsonObject = new JSONObject(s);
//                    JSONArray jsonArray = jsonObject.getJSONArray("Data");
//                    if(jsonArray.length() != 0){
//                        for(int i = 0;i<jsonArray.length();i++){
//                            JSONObject object = jsonArray.getJSONObject(i);
//                            PurposeListModel listModel = new PurposeListModel();
//                            listModel.setId(object.getString("id"));
//                            listModel.setPurepose(object.getString("purpose"));
//                            purposeListModels.add(listModel);
//                            purposenameList.add(object.getString("purpose"));
//                        }
//
//                        ArrayAdapter<String> adapter = new ArrayAdapter<String>(getActivity(), android.R.layout.simple_spinner_item, purposenameList);
//                        adapter.setDropDownViewResource(android.R.layout.simple_dropdown_item_1line);
//                        spinPurpose.setAdapter(adapter);
//                    }else{
//                        Toast.makeText(getContext(),"Purpose Not Available",Toast.LENGTH_SHORT).show();
//                    }
//                }catch (JSONException e){
//                    e.printStackTrace();
//                }
//            }
//        }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError volleyError) {
//                Toast.makeText(getContext(),"TEST "+volleyError.getMessage(),Toast.LENGTH_SHORT).show();
//            }
//        });
//
//        RequestQueue queue = Volley.newRequestQueue(getContext());
//        queue.add(stringRequest);

        RequestQueue queue = Volley.newRequestQueue(getContext());


//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Purpose_list,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
//                            dialog.dismiss();

                            Log.d("TAG", "onResponse: " + response);
                            JSONObject obj = new JSONObject(response);
                            if (obj.getJSONArray("Data").length() != 0) {

                                for (int i = 0; i < obj.getJSONArray("Data").length(); i++) {
                                    JSONObject object = obj.getJSONArray("Data").getJSONObject(i);
                                    PurposeListModel listModel = new PurposeListModel();
                                    listModel.setId(object.getString("id"));
                                    listModel.setPurepose(object.getString("purpose"));
                                    purposeListModels.add(listModel);
                                    purposenameList.add(object.getString("purpose"));
                                }
                                purposename = purposeListModels.get(0).getPurepose().toLowerCase();
                                Preferance.setStringValue(getContext(), "purpose", purposeListModels.get(0).getId());
                                ArrayAdapter<String> adapter = new ArrayAdapter<String>(getActivity(), android.R.layout.simple_spinner_item, purposenameList);
                                adapter.setDropDownViewResource(android.R.layout.simple_dropdown_item_1line);
                                spinPurpose.setAdapter(adapter);
//                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();
                                progressDialog.dismiss();

                            } else {
                                Toast.makeText(getContext(), "No Purpose", Toast.LENGTH_SHORT).show();
                            }
                            getAuthToken();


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
                Toast.makeText(getContext(), "purpose " + errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
        queue.add(stringRequest);

    }

    private void ManageData(JSONObject response) {
        batchesModels.clear();
        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                BatchesModel optionModel = new BatchesModel(
                        object.getString("batch_name"),
                        object.getString("batch_time_from"),
                        object.getString("batch_time_to"),
                        object.getString("id"),
                        vehical_id
                );
                batchesModels.add(optionModel);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        adapter = new BatchesAdapter(getContext(), batchesModels);
        recycler4.setAdapter(adapter);
    }


    public String vehicleList() {
        HashMap<String, String> map = new HashMap<>();
        // map.put("user_id","38");
        map.put("company_id", "1");
        map.put("branch_id", "10");

        JSONObject parameters = new JSONObject(map);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,  Contract.Vehicle,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        manageResponce(response);
                        Log.d("Responce", "Responce" + response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                    }
                }

        );
        AppController.getInstance(getContext()).addToRequest(jsonObjectRequest);
        return "Done";
    }

    public void manageResponce(JSONObject response) {

        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            Log.d("Responce", "Responce" + response);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                Log.d("ResonseVehi", "ResonseVehi" + jsonObject);
                vehiList.add(jsonObject.getString("model_name"));
                vehiNoList.add(jsonObject.getString("veh_reg_no"));
                vehiNoId.add(jsonObject.getString("id"));
            }
            vehical_id = "" + vehiNoId.get(0);
            Log.d("TAg", "Vehical id response = " + vehical_id);
            ArrayAdapter<String> adapter = new ArrayAdapter<String>(this.getActivity(), android.R.layout.simple_spinner_item, vehiList);
            adapter.setDropDownViewResource(android.R.layout.simple_dropdown_item_1line);
            spinVehicle.setAdapter(adapter);
        } catch (JSONException exception) {
            Log.i("TAG", "onErrorResponseSumit: " + exception);

        }

    }


    private void InstructorDetails() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("instructor_id", userId);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.INSTRUCTOR_PROFILE,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("PPPP", "onResponse: " + response);
                        try {
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
                                iName.setText(object.getString("name"));
                                iAddress.setText(object.getString("mobile"));
                                iCar.setText(object.getString("vehicle_no"));
                                iNum.setText(object.getString("address"));

                               /* Glide.with(getContext()).load(object.getString("profile_image"))
                                        .thumbnail(0.5f)
                                        .into(instImage);*/
                                Glide.with(getContext()).load(object.getString("profile_image"))
                                        .thumbnail(0.5f)
                                        .into(instImage);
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
        AppController.getInstance(getContext()).addToRequest(jsonRequest);
    }


//    @Override
//    public void onMapReady(GoogleMap googleMap) {
//        mMap = googleMap;
//
//        mMap.setOnMyLocationButtonClickListener(onMyLocationButtonClickListener);
//        mMap.setOnMyLocationClickListener(onMyLocationClickListener);
//        enableMyLocationIfPermitted();
//
//        mMap.getUiSettings().setZoomControlsEnabled(true);
//        mMap.setMinZoomPreference(11);
//    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
            return;
        } else {
            mapFragment.getMapAsync((OnMapReadyCallback) BatchesFragment1.this);
            mMap = googleMap;

            currentPosition = new LatLng(21.113029, 79.048592);
            showDefaultLocationOnMap(currentPosition);
            addCarMarkerAndGet(currentPosition);
        }
    }


//    public void onMapReady(GoogleMap googleMap) {
//
//        if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//            ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
//            return;
//        } else {
//            mMap = googleMap;
//            Log.i("LOCATIONLatOnMAP", "LOCATIONLatOnMAP" + currentLatitude);
//
//            Double lat = currentLatitude;
//            Double lan = currentLongitude;
//
//            if (currentLatitude == null || currentLongitude == null) {
////      currentPosition = new LatLng(21.113029, 79.048592);
////      mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(21.113029, 79.048592),
////              14.0f));
////      pickupLocationMarker = mMap.addMarker(new MarkerOptions()
////              .position(new LatLng(21.113029, 79.048592))
////              .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
////
//            } else {
//
//                    // Write you code here if permission already given.
//                    currentPosition = new LatLng(currentLatitude, currentLongitude);
//                    mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(currentLatitude, currentLongitude),
//                            14.0f));
////        pickupLocationMarker = mMap.addMarker(new MarkerOptions()
////                .position(new LatLng(currentLatitude, currentLongitude))
////                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
//                    //getDirection();
//
//
//            }
//
//
//        }
//        Log.i("LOCATIONLatOnMAP2", "LOCATIONLatOnMAP2" + lat);
//
//
//        if (ActivityCompat.checkSelfPermission(getActivity(), android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getActivity(), android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//            return;
//        }
//        mMap.setMyLocationEnabled(true);
//
//
//        mMap.setOnMapLongClickListener(new GoogleMap.OnMapLongClickListener() {
//            @Override
//            public void onMapLongClick(LatLng latLng) {
//
//                if (mLngArrayList.size() == 1) {
//                    mLngArrayList.clear();
//                    mMap.clear();
//                }
//                Log.i("LOCATIONLatdEFAULT", "LOCATIONLatdEFAULT" + currentLatitude);
//                mLngArrayList.add(latLng);
//                MarkerOptions markerOptions = new MarkerOptions();
//                markerOptions.position(latLng);
//
//
//                Log.i("LOCATIONList", "LOCATIONList" + mLngArrayList.size());
//         //       markerOptions.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
//
//
////                if (mLngArrayList.size() == 1) {
////                    markerOptions.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
////
////
////                } else {
////                    markerOptions.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
////                }
//                //mMap.addMarker(markerOptions);
//
//
//                if (mLngArrayList.size() == 1) {
//                    String url = getRequestUrl(mLngArrayList.get(0),mLngArrayList.get(0));
//                    Log.d("sumiturl", "sumiturl" + mLngArrayList.get(0));
//                }
//
//            }
//
//        });
//        if (checkPermission()) {
//            buildGoogleApiClient();
//            // Check the location settings of the user and create the callback to react to the different possibilities
//            LocationSettingsRequest.Builder locationSettingsRequestBuilder = new LocationSettingsRequest.Builder()
//                    .addLocationRequest(mLocationRequest);
//            PendingResult<LocationSettingsResult> result =
//                    LocationServices.SettingsApi.checkLocationSettings(nGoogleApiClient, locationSettingsRequestBuilder.build());
//            result.setResultCallback(mResultCallbackFromSettings);
//        } else {
//            requestPermission();
//        }
//
//    }


    private List decodePoly(String encoded) {

        List poly = new ArrayList();
        int index = 0, len = encoded.length();
        int lat = 0, lng = 0;

        while (index < len) {
            int b, shift = 0, result = 0;
            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlat = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lat += dlat;

            shift = 0;
            result = 0;
            do {
                b = encoded.charAt(index++) - 63;
                result |= (b & 0x1f) << shift;
                shift += 5;
            } while (b >= 0x20);
            int dlng = ((result & 1) != 0 ? ~(result >> 1) : (result >> 1));
            lng += dlng;

            LatLng p = new LatLng((((double) lat / 1E5)),
                    (((double) lng / 1E5)));
            poly.add(p);
        }
        return poly;
    }


    private void getDirection(LatLng destinationLatLng) {
        Log.d("getDirctiondesti", "getDirctiondesti" + destinationLatLng.longitude);
        //  currentPosition = new LatLng(nLastLocation.getLatitude(), nLastLocation.getLongitude());
        //  currentPosition = new LatLng(21.113608, 79.056658);
//21.113608, lng 79.056658
        String requestApi = null;
        try {

            requestApi = "https://maps.googleapis.com/maps/api/directions/json?" +
                    "mode=driving&" +
                    "transit_routing_preference=less_driving&" +
                    "origin=" + currentLatitude + "," + currentLongitude + "&" +
                    "destination=" + destinationLatLng.latitude + "," + destinationLatLng.longitude + "&key=AIzaSyAvHHoPKPwRFui0undeEUrz00-8w6qFtik";

            Log.d(TAG, "getDirection: " + requestApi);

            mService.getPath(requestApi)
                    .enqueue(new Callback<String>() {
                        @Override
                        public void onResponse(Call<String> call, retrofit2.Response<String> response) {

                            Log.d(TAG, "onResponse: " + response);
                            try {
                                JSONObject object = new JSONObject(response.body().toString());
                                JSONArray jsonArray = object.getJSONArray("routes");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject rout = jsonArray.getJSONObject(i);
                                    JSONObject poly = rout.getJSONObject("overview_polyline");
                                    String polyline = poly.getString("points");
                                    polyLineList = decodePoly(polyline);
                                }

                                //Adjusting bounds
                                LatLngBounds.Builder builder = new LatLngBounds.Builder();
                                for (LatLng latLng : polyLineList)
                                    builder.include(latLng);
                                LatLngBounds bounds = builder.build();
                                CameraUpdate mCameraUpdate = CameraUpdateFactory.newLatLngBounds(bounds, 2);
                                mMap.animateCamera(mCameraUpdate);

                                polylineOptions = new PolylineOptions();
                                polylineOptions.color(Color.GRAY);
                                polylineOptions.width(5);
                                polylineOptions.startCap(new SquareCap());
                                polylineOptions.endCap(new SquareCap());
                                polylineOptions.jointType(JointType.ROUND);
                                polylineOptions.addAll(polyLineList);
                                greyPolyline = mMap.addPolyline(polylineOptions);

                                blackPolylineOptions = new PolylineOptions();
                                blackPolylineOptions.color(Color.BLACK);
                                blackPolylineOptions.width(5);
                                blackPolylineOptions.startCap(new SquareCap());
                                blackPolylineOptions.endCap(new SquareCap());
                                blackPolylineOptions.jointType(JointType.ROUND);
                                blackPolyline = mMap.addPolyline(blackPolylineOptions);

                                mMap.addMarker(new MarkerOptions()
                                        .position(polyLineList.get(polyLineList.size() - 1))
                                        .title("pickup location")

                                );

                                ValueAnimator polylineAnimator = ValueAnimator.ofInt(0, 100);
                                polylineAnimator.setDuration(2000);
                                polylineAnimator.setInterpolator(new LinearInterpolator());
                                polylineAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                                    @Override
                                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        List<LatLng> points = greyPolyline.getPoints();
                                        int percentValue = (int) valueAnimator.getAnimatedValue();
                                        int size = points.size();
                                        int newPoints = (int) (size * (percentValue / 100.0f));
                                        List<LatLng> p = points.subList(0, newPoints);
                                        blackPolyline.setPoints(p);
                                    }
                                });

                                polylineAnimator.start();

                                pickupLocationMarker = mMap.addMarker(
                                        new MarkerOptions().position(currentPosition)
                                                .flat(true)
                                                .icon(bitmapDescriptorFromVector(getActivity(),
                                                        R.drawable.ic_cab_vertical_top_view)));

                                handler = new Handler();
                                index = -1;
                                next = 1;
                                handler.postDelayed(drawPathRunnable, 3000);

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        }

                        @Override
                        public void onFailure(Call<String> call, Throwable t) {

                        }
                    });

        } catch (Exception e) {

        }
    }

    private BitmapDescriptor bitmapDescriptorFromVector(Context context, int vectorResId) {
        Drawable vectorDrawable = ContextCompat.getDrawable(context, vectorResId);
        vectorDrawable.setBounds(0, 0, vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight());
        Bitmap bitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        vectorDrawable.draw(canvas);
        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }

    private void enableMyLocationIfPermitted() {
        if (ContextCompat.checkSelfPermission(getActivity(),
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(getActivity(),
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);


        } else if (mMap != null) {

            mMap.setMyLocationEnabled(true);
        }
    }

    private void showDefaultLocation() {
        Toast.makeText(getActivity(), "Location permission not granted, " +
                        "showing default location",
                Toast.LENGTH_SHORT).show();

        Log.i("LOCATIONLatdEFAULT", "LOCATIONLatdEFAULT" + currentLatitude);
        LatLng redmond = new LatLng(currentLatitude, currentLongitude);
        mMap.moveCamera(CameraUpdateFactory.newLatLng(redmond));
    }


//    @Override
//    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
//                                           @NonNull int[] grantResults) {
//        switch (requestCode) {
//            case LOCATION_PERMISSION_REQUEST_CODE: {
//                if (grantResults.length > 0
//                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    enableMyLocationIfPermitted();
//                } else {
//                    showDefaultLocation();
//                }
//                return;
//            }
//
//        }
//    }

    private GoogleMap.OnMyLocationButtonClickListener onMyLocationButtonClickListener =
            new GoogleMap.OnMyLocationButtonClickListener() {
                @Override
                public boolean onMyLocationButtonClick() {
                    mMap.setMinZoomPreference(15);
                    return false;
                }
            };

    private GoogleMap.OnMyLocationClickListener onMyLocationClickListener =
            new GoogleMap.OnMyLocationClickListener() {
                @Override
                public void onMyLocationClick(@NonNull Location location) {

                    mMap.setMinZoomPreference(12);

                    CircleOptions circleOptions = new CircleOptions();
                    circleOptions.center(new LatLng(location.getLatitude(),
                            location.getLongitude()));

                    circleOptions.radius(200);
                    circleOptions.fillColor(Color.RED);
                    circleOptions.strokeWidth(6);

                    mMap.addCircle(circleOptions);
                }
            };


    private String getRequestUrl(LatLng originLatLng, LatLng destinationLatLng) {

        Log.d("originlat", "originlan" + originLatLng);
        Log.d("destiLat", "destilan" + destinationLatLng);

        if (originLatLng != null) {
            currentPosition = originLatLng;

        }

        if (destinationLatLng != null) {
            finaldestination = destinationLatLng;
        }

//        String requestApi = "https://maps.googleapis.com/maps/api/directions/json?" +
//                "mode=driving&" +
//                "transit_routing_preference=less_driving&" +
//                "origin=" + nSource + "&" +
//                "destination=" + nDestination + "&key=AIzaSyAvHHoPKPwRFui0undeEUrz00-8w6qFtik";
//
//        //Log.d(TAG, "getRequestUrl: " + requestApi);

        getDirection(destinationLatLng);

        return null;
    }


    public boolean checkPermission() {

        int FirstPermissionResult = ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION);
        int SecondPermissionResult = ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION);

        return FirstPermissionResult == PackageManager.PERMISSION_GRANTED &&
                SecondPermissionResult == PackageManager.PERMISSION_GRANTED;

    }

    protected synchronized void buildGoogleApiClient() {
        nGoogleApiClient = new GoogleApiClient.Builder(getActivity())
                //.addConnectionCallbacks((GoogleApiClient.ConnectionCallbacks)getActivity())
                // .addOnConnectionFailedListener((GoogleApiClient.OnConnectionFailedListener) getActivity())
                .addApi(LocationServices.API)
                .build();
        nGoogleApiClient.connect();
    }

    // The callback for the management of the user settings regarding location
    private ResultCallback<LocationSettingsResult> mResultCallbackFromSettings = new ResultCallback<LocationSettingsResult>() {
        @Override
        public void onResult(LocationSettingsResult result) {
            final Status status = result.getStatus();
            //final LocationSettingsStates locationSettingsStates = result.getLocationSettingsStates();
            switch (status.getStatusCode()) {
                case LocationSettingsStatusCodes.SUCCESS:
                    // All location settings are satisfied. The client can initialize location
                    // requests here.
                    break;
                case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                    // Location settings are not satisfied. But could be fixed by showing the user
                    // a dialog.
                    try {
                        // Show the dialog by calling startResolutionForResult(),
                        // and check the result in onActivityResult().
                        status.startResolutionForResult(
                                getActivity(),
                                REQUEST_CHECK_SETTINGS);
                    } catch (IntentSender.SendIntentException e) {
                        // Ignore the error.
                    }
                    break;
                case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                    Log.e("ahha", "Settings change unavailable. We have no way to fix the settings so we won't show the dialog.");
                    break;
            }
        }
    };


    private void requestPermission() {

        ActivityCompat.requestPermissions(getActivity(), new String[]
                {
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                }, RequestPermissionCode);

    }

//    @Override
//    public void onRequestPermissionsResult(int requestCode, String[] permissions,
//                                           int[] grantResults) {
//        switch (requestCode) {
//            case 1: {
//                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    if (ContextCompat.checkSelfPermission(getActivity(),
//                            Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
//                        Toast.makeText(getActivity(), "Permission Granted", Toast.LENGTH_SHORT).show();
//                    }
//                } else {
//                    Toast.makeText(getActivity(), "Permission Denied", Toast.LENGTH_SHORT).show();
//                }
//                return;
//            }
//        }
//    }

    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(getActivity(),
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(getActivity(),
                    Manifest.permission.ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
                new AlertDialog.Builder(getActivity())
                        .setTitle("Location Permission")
                        .setMessage("Please On location")
                        .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                //Prompt the user once explanation has been shown
                                ActivityCompat.requestPermissions(getActivity(),
                                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                                        MY_PERMISSIONS_REQUEST_LOCATION);
                            }
                        })
                        .create()
                        .show();


            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(getActivity(),
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        location1.onRequestPermissionResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case MY_PERMISSIONS_REQUEST_LOCATION: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                    // permission was granted, yay! Do the
                    // location-related task you need to do.
                    if (ContextCompat.checkSelfPermission(getActivity(),
                            Manifest.permission.ACCESS_FINE_LOCATION)
                            == PackageManager.PERMISSION_GRANTED) {

                        //Request location updates:
                        String provider = null;
                        locationManager.requestLocationUpdates(provider, 400, 1, (LocationListener) this);
                    }

                } else {

                    // permission denied, boo! Disable the
                    // functionality that depends on this permission.

                }
                return;
            }

        }


    }

    private void moveCamera(LatLng latLng) {
        mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
    }

    private void animateCamera(LatLng latLng) {
        CameraPosition cameraPosition = new CameraPosition.Builder().target(latLng).zoom(15.5f).build();
        mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
    }


    private Marker addCarMarkerAndGet(LatLng latLng) {
        BitmapDescriptor descriptorFactory = BitmapDescriptorFactory.fromBitmap(MapUtils.getCarBitmap(getActivity()));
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
    }


    public void onResume() {
        super.onResume();
//        location1.initializeLocation();
    }

    public void onStop() {
        super.onStop();
//        location1.initializeLocation();
    }


    public void onConnected(@Nullable Bundle bundle) {

    }

    public void onConnectionSuspended(int i) {

    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {


    }


    public void getAuthToken() {
        RequestQueue queue = Volley.newRequestQueue(getContext());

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
                                Preferance.setStringValue(getContext(), "token", jsonObject.getString("tocken"));
                                Preferance.setStringValue(getContext(), "authenticationkey", jsonObject.getString("authenticationkey"));
                                Log.d("TAG", "onResponse: Token = " + jsonObject.getString("tocken"));
                                Log.d("TAG", "onResponse: Auth = " + jsonObject.getString("authenticationkey"));
                                Toast.makeText(getContext(), "Login Successfully", Toast.LENGTH_SHORT).show();
                                getData1();
                            } else {
                                Toast.makeText(getContext(), "Invalid Username  or Password", Toast.LENGTH_SHORT).show();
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
//                Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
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

        RequestQueue queue = Volley.newRequestQueue(getContext());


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
                                Log.d("TAG", "onResponse: " + response);
                                stringLatitude = jsonObject1.getString("param6");
                                stringLongitude = jsonObject1.getString("param7");
//                                SaveInstrattionData();
//                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();
//                                progressDialog.dismiss();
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
//                progressDialog.dismiss();
                getData1();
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
//                Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> map = new HashMap<>();
                map.put("deviceid", Preferance.getStringValue(getActivity(), "device_id"));
                map.put("authenticationkey", Preferance.getStringValue(getContext(), "authenticationkey"));
                map.put("tocken", Preferance.getStringValue(getContext(), "token"));
                return map;
            }
        };
        queue.add(stringRequest);
    }

    public void getAuthTokenEnd() {
        RequestQueue queue = Volley.newRequestQueue(getContext());

        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setMessage("Please Wait...");
        progressDialog.setCancelable(false);
        progressDialog.show();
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
                                Preferance.setStringValue(getContext(), "token1", jsonObject.getString("tocken"));
                                Preferance.setStringValue(getContext(), "authenticationkey1", jsonObject.getString("authenticationkey"));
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
                progressDialog.dismiss();
                getAuthTokenEnd();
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
                getAuthTokenEnd();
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

    public void getEnd() {


        RequestQueue queue = Volley.newRequestQueue(getActivity());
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
                                    jsonObject2.put("long", jsonObject1.getString("param7"));

                                    details.put(jsonObject2);
                                }
                                SaveInstrattionData();
                            } else {
                                progressDialog.dismiss();
                                Toast.makeText(getContext(), "Not Data Save", Toast.LENGTH_SHORT).show();
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                progressDialog.dismiss();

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
//                Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> map = new HashMap<>();
                map.put("deviceid", Preferance.getStringValue(getActivity(), "device_id"));
                map.put("authenticationkey", Preferance.getStringValue(getContext(), "authenticationkey1"));
                map.put("tocken", Preferance.getStringValue(getContext(), "token1"));
//                map.put("fromdatetime", Start_Date_time);
//                map.put("todatetime",end_date_time);
                map.put("fromdatetime", Start_Date_time);
                map.put("todatetime", end_date_time);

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
            jsonObject.put("purpose_id", Preferance.getStringValue(getActivity(), "purpose"));
            jsonObject.put("student_id", "0");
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
                            progressDialog.dismiss();
                            Log.d("TAG", "Response = " + response.toString());
                            progressDialog.dismiss();
//                            if (response["success"] == 1) {
                            Toast.makeText(getContext(), "Data Save", Toast.LENGTH_SHORT).show();

//                            }else{
//                                Toast.makeText(getApplicationContext(), response["message"].toString(),Toast.LENGTH_SHORT).show();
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
            jsonRequest.setRetryPolicy(new DefaultRetryPolicy(5000,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            AppController.getInstance(getContext()).addToRequest(jsonRequest);

        } catch (JSONException e) {
            e.printStackTrace();
        }

//
//        JSONObject parameters = new JSONObject(params);

    }

    private void instructorDetails1() {
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("instructor_id", userId);
            new NetworkRequestUtil().postData(Contract.INSTRUCTOR_PROFILE, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) throws JSONException {
                    LoginModel loginModel = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (loginModel != null) {
                        if (loginModel.getSuccess() == 1) {
                            MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID, loginModel.getData().getId());
                            //Toast.makeText(getContext(), loginModel.getData().getId() + "", Toast.LENGTH_SHORT).show();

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

    private void getLatLong() {
        googleApiClient = new GoogleApiClient.Builder(getContext())
                .addApi(LocationServices.API)
                .addConnectionCallbacks(new GoogleApiClient.ConnectionCallbacks() {
                    @Override
                    public void onConnected(Bundle bundle) {
                        Log.d("Location error", "addConnectionCallbacks");
                        if (ActivityCompat.checkSelfPermission(getContext(),
                                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getContext(),
                                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                                ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_NETWORK_STATE) != PackageManager.PERMISSION_GRANTED) {
                            return;
                        }
                        location1 = LocationServices.FusedLocationApi.getLastLocation(googleApiClient);
                    }

                    @Override
                    public void onConnectionSuspended(int i) {
                        Log.d("Location error", "onConnectionSuspended");
                        googleApiClient.connect();
                    }
                })
                .addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() {
                    @Override
                    public void onConnectionFailed(ConnectionResult connectionResult) {
                        Log.d("Location error", "Location error" + connectionResult.getErrorCode());
                    }
                }).build();
        googleApiClient.connect();

        locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(30 * 1000);
        locationRequest.setFastestInterval(5 * 1000);
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest);
        builder.setAlwaysShow(true);

        PendingResult<LocationSettingsResult> result = LocationServices.SettingsApi.checkLocationSettings(googleApiClient, builder.build());
        result.setResultCallback(new ResultCallback<LocationSettingsResult>() {
            @Override
            public void onResult(LocationSettingsResult result) {
                final Status status = result.getStatus();
                switch (status.getStatusCode()) {
                    case LocationSettingsStatusCodes.SUCCESS:
                        Log.e("success", "yes");
                        if (ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                            return;
                        }
                        location1 = LocationServices.FusedLocationApi.getLastLocation(googleApiClient);

                        if (location1 != null) {
                            lat1 = location1.getLatitude() + "";
                            long1 = location1.getLongitude() + "";

                            //Toast.makeText(PickupStudentActivity.this, lat1 + "", Toast.LENGTH_SHORT).show();
                            //Toast.makeText(PickupStudentActivity.this, long1 + "", Toast.LENGTH_SHORT).show();

                            tvlat.setText(lat1);
                            tvlong.setText(long1);
                        }
                        break;
                    case LocationSettingsStatusCodes.CANCELED:
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                        try {
                            status.startResolutionForResult(getActivity(), REQUEST_LOCATION);
                            //finish();
                        } catch (IntentSender.SendIntentException e) {
                            // Ignore the error.
                        }
                        break;
                }
            }
        });

    }


    private void startPoints0() {
        SimpleDateFormat timeStampFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date myDate = new Date();
        String date = timeStampFormat.format(myDate);
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("start_lattitude", tvlat.getText().toString().trim());
            requestJson.put("start_longitude", tvlong.getText().toString().trim());
            requestJson.put("student_id", "0");
            requestJson.put("instructor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID1));
            requestJson.put("date", date);
            new NetworkRequestUtil().postData(Contract.AddLatLong, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) throws JSONException {
                    LoginModel loginModel = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (loginModel != null) {
                        if (loginModel.getSuccess() == 1) {
                            //Toast.makeText(getContext(), "Start", Toast.LENGTH_SHORT).show();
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

    private void startPoints() {
        SimpleDateFormat timeStampFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date myDate = new Date();
        String date = timeStampFormat.format(myDate);
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("end_lattitude", tvlat.getText().toString().trim());
            requestJson.put("end_longitude", tvlong.getText().toString().trim());
            //requestJson.put("student_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            requestJson.put("instructor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID1));
            requestJson.put("date", date);
            new NetworkRequestUtil().postData(Contract.AddLatLong1, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) throws JSONException {
                    LoginModel loginModel = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (loginModel != null) {
                        if (loginModel.getSuccess() == 1) {
                            Toast.makeText(getContext(), "End", Toast.LENGTH_SHORT).show();
                            //MyApplication.getInstance().addToSharedPreference(INSTRUCTOR_ID, loginModel.getData().getId());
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

}







