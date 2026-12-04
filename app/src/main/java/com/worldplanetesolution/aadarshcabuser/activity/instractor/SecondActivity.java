package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.widget.AppCompatImageView;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.location.Location;
import android.location.LocationManager;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import android.widget.Toast;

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
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.worldplanetesolution.aadarshcabuser.AnimationUtils;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.MapUtils;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.LocationUtil;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SecondActivity extends AppCompatActivity {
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
    FusedLocationProviderClient fusedLocationClient = null;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_second);
        Bundle bundle = getIntent().getExtras();
//        token = bundle.getString("token");
//        auth = bundle.getString("auth");
        setUpMapIfNeeded();
        text_id = findViewById(R.id.text_id);
        //new location details
        listOfPoints.add(new LatLng(30.701623, 76.684220));
        listOfPoints.add(new LatLng(30.702486, 76.685487));
        listOfPoints.add(new LatLng(30.703135, 76.684891));
        listOfPoints.add(new LatLng(30.703256, 76.685000));
        listOfPoints.add(new LatLng(30.703883, 76.685941));
        listOfPoints.add(new LatLng(30.703413, 76.685190));
        getAuthToken();
//        getData1();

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
        if (lat == 0.0 && longs == 0.0) {
            latLng = new LatLng(30.701623, 76.684220);
        }
        showDefaultLocationOnMap(latLng);

        // Fetch and show the device's current location on the map.
        if (fusedLocationClient == null) {
            fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        }
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
                if (location != null && googleMap != null) {
                    LatLng current = new LatLng(location.getLatitude(), location.getLongitude());
                    lat = location.getLatitude();
                    longs = location.getLongitude();
                    googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(current, 16f));
                    if (mMarker != null) {
                        mMarker.setPosition(current);
                    } else {
                        mMarker = addCarMarkerAndGet(current);
                    }
                }
            });
        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, 3001);
        }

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
        if (location != null) {
            location.onRequestPermissionResult(requestCode, permissions, grantResults);
        }
        if (requestCode == 3001 && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            if (googleMap != null) loadMap(googleMap);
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


    public void onConnected(@Nullable Bundle bundle) {

    }

    public void onConnectionSuspended(int i) {

    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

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

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        handler.removeCallbacks(runnable);
        finish();
    }
}