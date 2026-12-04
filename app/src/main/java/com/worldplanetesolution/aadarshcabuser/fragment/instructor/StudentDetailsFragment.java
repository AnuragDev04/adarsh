package com.worldplanetesolution.aadarshcabuser.fragment.instructor;

import android.Manifest;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.bumptech.glide.Glide;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdate;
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
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.fragment.student.ScheduleDetailsFragment;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.TrackingModel;
import com.worldplanetesolution.aadarshcabuser.tracking.IGoogleAPI;
import com.worldplanetesolution.aadarshcabuser.tracking.LatLngInterpolator;
import com.worldplanetesolution.aadarshcabuser.tracking.MarkerAnimation;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.DirectionsJSONParser;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;


public class StudentDetailsFragment extends FragmentActivity implements OnMapReadyCallback, LocationListener {
    public static final String URL = "http://drivingseva.com/AndroidApis/index.php/Login/getVehicleRoute";

    private GoogleMap mMap;
    public static final String TAG = ScheduleDetailsFragment.class.getCanonicalName();
    private Dialog pick_up_dialog;
    private ArrayList<TrackingModel> trackingModels = new ArrayList<>();
    private IGoogleAPI mService;
    private PolylineOptions options;
    private LatLngBounds.Builder builder;
    private LatLngBounds bounds;
    private LatLng origin, dest;
    private LatLng point;

    private FusedLocationProviderClient fusedLocationProviderClient;
    private Marker currentLocationMarker;
    private Location currentLocation;
    private LocationManager locationManager;
    private static final long MIN_TIME = 400;
    private static final float MIN_DISTANCE = 1000;
    private boolean firstTimeFlag = true;
    private static final int MY_PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION = 5445;

    private MarkerOptions markerOptions;
    private LatLng[] latLngs;
    private Button btn,btnpickuplloc;
    private TextView otp_text, otp_1, otp_2, otp_3, otp_4, otp_5, otp_6, sName, number, studentAddress,txtbalamount,txtattendedclass;
    CircleImageView iv;

    String studentId = "";
    String userId = "";
    SQLiteDataHelpers db;
    FusedLocationProviderClient client;

    public StudentDetailsFragment() {
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.student_details_fragment);
        EnableRuntimePermission();
        Intent intent = getIntent();
        studentId = intent.getStringExtra("user_id");
        //   Toast.makeText(getApplicationContext(), "Id:" + studentId, Toast.LENGTH_SHORT).show();


        db = new SQLiteDataHelpers(this);
        final HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");


        btn = findViewById(R.id.btn);
        otp_text = findViewById(R.id.otp_text);
        otp_1 = findViewById(R.id.otp_1);
      /*  otp_2 = findViewById(R.id.otp_2);
        otp_3 = findViewById(R.id.otp_3);
        otp_4 = findViewById(R.id.otp_4);*/
       /* otp_5 = findViewById(R.id.otp_5);
        otp_6 = findViewById(R.id.otp_6);*/
        sName = findViewById(R.id.sName);
        number = findViewById(R.id.number);
        studentAddress = findViewById(R.id.student_address);
        txtbalamount = findViewById(R.id.txtbalamount);
        txtattendedclass = findViewById(R.id.txtattendedclass);
        btnpickuplloc = findViewById(R.id.btnpickuplloc);

        iv = (CircleImageView) findViewById(R.id.iv);


        SupportMapFragment mapFragment;
        mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map11);
        mapFragment.getMapAsync(this);

        client = LocationServices
                .getFusedLocationProviderClient(
                        getApplicationContext());

/*
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            // public void onRequestPermissionsResult(int requestCode, String[] permissions,int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, MIN_TIME, MIN_DISTANCE, (LocationListener) this); //You can also use LocationManager.GPS_PROVIDER and LocationManager.PASSIVE_PROVIDER
*/

        StudentDetails();
        InstructorProfile();



        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double latitude =21.1183944 ;
                double longitude = 79.0697698;
                LatLng latLng = new LatLng(latitude, longitude);
                showMarker(currentLocation);
                btn.setVisibility(View.GONE);
                otp_text.setVisibility(View.GONE);
                otp_1.setVisibility(View.GONE);

                                    mMap.addMarker(new MarkerOptions()
                                            .position(latLng)
                                            .icon(bitmapDescriptorFromVector(getApplicationContext(), R.drawable.ic_cab_vertical_top_view)));



                String verify_OTP = otp_1.getText().toString().trim();

                if (!TextUtils.isEmpty(verify_OTP) && verify_OTP.length() == 4) {

                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("user_id", studentId);
                    hashMap.put("instructor_id", userId);
                    hashMap.put("otp", verify_OTP);

                    JSONObject parameters = new JSONObject(hashMap);
                    JsonObjectRequest jsonRequest = new JsonObjectRequest(
                            Request.Method.POST,
                            Contract.IN_VERIFY_OTP,
                            parameters, new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {

                            try {
                                String result = response.getString("success");

                                if (result.equals("1")) {

                                    Toast.makeText(StudentDetailsFragment.this, "OTP Verified", Toast.LENGTH_SHORT).show();

                                    btn.setVisibility(View.GONE);
                                    otp_text.setVisibility(View.GONE);
                                    otp_1.setVisibility(View.GONE);

                                  /*  mMap.addMarker(new MarkerOptions()
                                            .position(origin)
                                            .icon(bitmapDescriptorFromVector(getApplicationContext(), R.drawable.ic_cab_vertical_top_view)));
*/
                                } else {
                                    String invalid = response.getString("Data");
                                    Toast.makeText(StudentDetailsFragment.this, invalid, Toast.LENGTH_SHORT).show();
                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Toast.makeText(StudentDetailsFragment.this, error.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });

                    AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);


                } else {
                    Toast.makeText(StudentDetailsFragment.this, "Invalid OTP", Toast.LENGTH_SHORT).show();
                }

             /*
                btn.setText("Start driving");
                btn.setVisibility(View.GONE);
                otp_text.setVisibility(View.GONE);
                otp_1.setVisibility(View.GONE);
                otp_2.setVisibility(View.GONE);
                otp_3.setVisibility(View.GONE);
                otp_4.setVisibility(View.GONE);
                otp_5.setVisibility(View.GONE);
                otp_6.setVisibility(View.GONE);

                mMap.addMarker(new MarkerOptions().position(origin).icon(bitmapDescriptorFromVector(getApplicationContext(), R.drawable.ic_cab_vertical_top_view)));
            */
            }
        });

        btnpickuplloc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });


    }




    private final LocationCallback mLocationCallback = new LocationCallback() {

        @Override
        public void onLocationResult(LocationResult locationResult) {
            super.onLocationResult(locationResult);
            if (locationResult.getLastLocation() == null)
                return;
            currentLocation = locationResult.getLastLocation();
            if (firstTimeFlag && markerOptions != null) {
                animateCamera(currentLocation);
                firstTimeFlag = false;
            }





            showMarker(currentLocation);
        }
    };


 /*   private void startCurrentLocationUpdates() {
        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(3000);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION);
                return;
            }
        }
        fusedLocationProviderClient.requestLocationUpdates(locationRequest, mLocationCallback, Looper.myLooper());
    }*/

    private boolean isGooglePlayServicesAvailable() {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int status = googleApiAvailability.isGooglePlayServicesAvailable(this);
        if (ConnectionResult.SUCCESS == status)
            return true;
        else {
            if (googleApiAvailability.isUserResolvableError(status))
                Toast.makeText(this, "Please Install google play services to use this application", Toast.LENGTH_LONG).show();
        }
        return false;
    }

   /* @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == MY_PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION) {
            if (grantResults[0] == PackageManager.PERMISSION_DENIED)
                Toast.makeText(this, "Permission denied by uses", Toast.LENGTH_SHORT).show();
            else if (grantResults[0] == PackageManager.PERMISSION_GRANTED)
              //  startCurrentLocationUpdates();
        }
    }
*/

    public void EnableRuntimePermission() {

        if (ActivityCompat.shouldShowRequestPermissionRationale(this,Manifest.permission.ACCESS_FINE_LOCATION)) {
            Toast.makeText(this, "ACCESS_FINE_LOCATION permission allows us to Access GPS in app", Toast.LENGTH_LONG).show();
        } else {
            ActivityCompat.requestPermissions(this, new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION}, MY_PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION);
        }
    }


    private void getData(String vehicle_no) {
        Map<String, String> params = new HashMap<>();
        params.put("veh_no", vehicle_no);
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,URL,parameters,
                new com.android.volley.Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {

                            String success =response.getString("success");
                            if (success.equals("1")){
                                builder = new LatLngBounds.Builder();
                                LatLng newLatLng[] = new LatLng[response.length()];
                                JSONArray array = response.getJSONArray("Data");
                                Log.i(TAG, "onResponse: " + response);

                                options = new PolylineOptions().width(5).color(Color.BLUE).geodesic(true);
                                for (int i = 0; i < array.length(); i++) {
                                    JSONObject jsonObject = array.getJSONObject(i);
                                    TrackingModel model = new TrackingModel(
                                            jsonObject.getDouble("lat"),
                                            jsonObject.getDouble("lng")
                                    );
                                    trackingModels.add(model);

                                    point = new LatLng(jsonObject.getDouble("lat"), jsonObject.getDouble("lng"));
                                    options.add(point);

                                    origin = new LatLng(
                                            array.getJSONObject(0).getDouble("lat"),
                                            array.getJSONObject(0).getDouble("lng"));
                                    dest = new LatLng(
                                            array.getJSONObject(array.length() - 1).getDouble("lat")
                                            , array.getJSONObject(array.length() - 1).getDouble("lng"));
                                }


                                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(trackingModels.get(0).getLat(),
                                                trackingModels.get(0).getLng()),
                                        12.5f));


                                mMap.addMarker(new MarkerOptions()
                                        .position(new LatLng(origin.latitude, origin.longitude))
                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
                                mMap.addMarker(new MarkerOptions()
                                        .position(new LatLng(dest.latitude, dest.longitude))
                                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));

                            }else {
                                String data =response.getString("Data");
                                Toast.makeText(StudentDetailsFragment.this, ""+data, Toast.LENGTH_SHORT).show();
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        //  mMap.addPolyline(options);



/*

                        mMap.addMarker(new MarkerOptions()
                                .position(new LatLng(trackingModels.get(0).getLat(), trackingModels.get(0).getLng()))
                                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
                        mMap.addMarker(new MarkerOptions()
                                .position(new LatLng(trackingModels.get(trackingModels.size() - 1).getLat(), trackingModels.get(trackingModels.size() - 1).getLng()))
                                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));
*/


                     /*   // Getting URL to the Google Directions API
                        String url = getDirectionsUrl(origin, dest);
                        DownloadTask downloadTask = new DownloadTask();
                        // Start downloading json data from Google Directions API
                        downloadTask.execute(url);*/

                    }
                },
                new com.android.volley.Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {

                    }
                }
        );

        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);

    }


    private void StudentDetails() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", studentId);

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
                                number.setText("Mobile Number:"+object.getString("mobile"));
                                studentAddress.setText(object.getString("address"));
                                txtbalamount.setText("Balance Amount:"+object.getString("bal_amt"));
                                txtattendedclass.setText("Attended Class:"+object.getString("attended_classes"));

                                Glide.with(getApplicationContext()).load(object.getString("profile_image"))
                                        .thumbnail(0.5f)
                                        .into(iv);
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


    @NonNull
    private CameraPosition getCameraPositionWithBearing(LatLng latLng) {
        return new CameraPosition.Builder().target(latLng).zoom(12.5f).build();
    }

    private void animateCamera(@NonNull Location location) {
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        mMap.animateCamera(CameraUpdateFactory.newCameraPosition(getCameraPositionWithBearing(latLng)));
    }
    private void showMarker(@NonNull Location currentLocation) {
        LatLng latLng = new LatLng(currentLocation.getLatitude(), currentLocation.getLongitude());
        if (currentLocationMarker == null)
            currentLocationMarker = mMap.addMarker(new MarkerOptions().icon(BitmapDescriptorFactory.defaultMarker()).position(latLng));
        else
            MarkerAnimation.animateMarkerToGB(currentLocationMarker, latLng, new LatLngInterpolator.Spherical());
    }


    @Override
    public void onMapReady(GoogleMap googleMap) {
        Log.i(TAG, "onMapReady: ");
        mMap = googleMap;
        /*ab*/
        //move map to a fixed initial location if required

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(21.3781,21.4360),7));
        if (checkPermission()) {
            //or move map to user location. - this is defined in next step
            //getLastLocation();
             mMap.setMyLocationEnabled(true);
             mMap.getUiSettings().setMyLocationButtonEnabled(true);


        } else {
            //requestPermission();
        }

        btnpickuplloc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(21.3781,21.4360),7));
                if (checkPermission()) {
                    //or move map to user location. - this is defined in next step
                    //fusedLocationProviderClient.getLastLocation();
                    mMap.setMyLocationEnabled(true);
                    mMap.getUiSettings().setMyLocationButtonEnabled(true);


                } else {
                    //requestPermission();
                }
            }
        });

    }

    @Override
    public void onLocationChanged(Location location) {
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        //CameraUpdate cameraUpdate = CameraUpdateFactory.newLatLngZoom(latLng, 10);

        //move map camera
        mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
        mMap.animateCamera(CameraUpdateFactory.zoomTo(11));

        //mMap.animateCamera(cameraUpdate);
        locationManager.removeUpdates(this);

    }

    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {

    }

    @Override
    public void onProviderEnabled(String provider) {

    }

    @Override
    public void onProviderDisabled(String provider) {

    }

    public boolean checkPermission() {
        int FirstPermissionResult = ContextCompat.checkSelfPermission(this.getApplicationContext(), Manifest.permission.ACCESS_FINE_LOCATION);
        int SecondPermissionResult = ContextCompat.checkSelfPermission(this.getApplicationContext(), Manifest.permission.ACCESS_COARSE_LOCATION);
        return FirstPermissionResult == PackageManager.PERMISSION_GRANTED && SecondPermissionResult == PackageManager.PERMISSION_GRANTED;
    }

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

    public void addZoomArea() {
        bounds = builder.build();
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        int padding = (int) (width * 0.50); // offset from edges of the map 10% of screen
        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, width, height, padding);
        CameraUpdate cameraUpdate = CameraUpdateFactory.newLatLngZoom(point, 15.0f);
        mMap.animateCamera(cameraUpdate);
    }

    private class ParserTask extends AsyncTask<String, Void, List<List<HashMap<String, String>>>> {
        @Override
        protected List<List<HashMap<String, String>>> doInBackground(String... jsonData) {
            JSONObject jObject = null;
            List<List<HashMap<String, String>>> routes = null;
            Log.i(TAG, "doInBackground: ");
            try {
                jObject = new JSONObject(jsonData[0]);
                DirectionsJSONParser parser = new DirectionsJSONParser();
                routes = parser.parse(jObject);

            } catch (Exception e) {
                e.printStackTrace();
            }
            return routes;
        }

        // Parsing the data in non-ui thread


        @Override
        protected void onPostExecute(List<List<HashMap<String, String>>> result) {
            ArrayList points = null;
            PolylineOptions lineOptions = null;

            for (int i = 0; i < result.size(); i++) {
                points = new ArrayList();
                lineOptions = new PolylineOptions();

                for (int j = 0; j < trackingModels.size(); j++) {
                    double lat = trackingModels.get(j).getLat();
                    double lng = trackingModels.get(j).getLng();
                    points.add(new LatLng(lat, lng));
                }

                lineOptions.addAll(points);
                lineOptions.width(12);
                lineOptions.color(Color.RED);
                lineOptions.geodesic(true);

            }

            if (lineOptions != null) {
                mMap.addPolyline(lineOptions);
            } else {
                Toast.makeText(getApplicationContext(), "Point not found", Toast.LENGTH_SHORT).show();
            }

// Drawing polyline in the Google Map for the i-th route
        }

    }


    private String getDirectionsUrl(LatLng origin, LatLng dest) {
        Log.i(TAG, "getDirectionsUrl: ");
        // Origin of route
        String str_origin = "origin=" + origin.latitude + "," + origin.longitude;

        // Destination of route
        String str_dest = "destination=" + dest.latitude + "," + dest.longitude;

        // Sensor enabled
        String sensor = "sensor=false";
        String mode = "mode=driving";

        // Building the parameters to the web service
        String parameters = str_origin + "&" + str_dest + "&" + sensor + "&" + mode;

        // Output format
        String output = "json";

        // Building the url to the web service
        String url = "https://maps.googleapis.com/maps/api/directions/" + output + "?" + parameters + "&key=AIzaSyAvHHoPKPwRFui0undeEUrz00-8w6qFtik";
        return url;
    }

    private class DownloadTask extends AsyncTask<String, String, String> {
        @Override
        protected String doInBackground(String... url) {
            Log.i("TAG", "getDirectionsUrl: ");

            String data = "";

            try {
                data = downloadUrl(url[0]);
            } catch (Exception e) {
                Log.d("Background Task", e.toString());
            }
            return data;
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            Log.i(TAG, "onPostExecute: ");
            ParserTask parserTask = new ParserTask();
            parserTask.execute(result);
        }
    }

    private String downloadUrl(String strUrl) throws IOException {
        Log.i(TAG, "downloadUrl: ");
        String data = "";
        InputStream iStream = null;
        HttpURLConnection urlConnection = null;
        try {
            java.net.URL url = new URL(strUrl);

            urlConnection = (HttpURLConnection) url.openConnection();

            urlConnection.connect();

            iStream = urlConnection.getInputStream();

            BufferedReader br = new BufferedReader(new InputStreamReader(iStream));

            StringBuffer sb = new StringBuffer();

            String line = "";
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            data = sb.toString();
            br.close();

        } catch (Exception e) {
            Log.d("Exception", e.toString());
        } finally {
            iStream.close();
            urlConnection.disconnect();
        }
        return data;
    }

    private BitmapDescriptor bitmapDescriptorFromVector(Context context, int vectorResId) {
        Drawable vectorDrawable = ContextCompat.getDrawable(context, vectorResId);
        vectorDrawable.setBounds(0, 0, vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight());
        Bitmap bitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        vectorDrawable.draw(canvas);
        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }


    private void InstructorProfile() {

        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("instructor_id", userId);

        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST, Contract.INSTRUCTOR_PROFILE,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        Log.d("TAGGGG", "driving: " + response);
                        try {
                            if (response.getString("success").contains("1")) {
                                JSONObject object = response.getJSONObject("Data");
                                String vehicle_no = object.getString("vehicle_no");
                                getData(vehicle_no);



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

/// Get Current Location
    @Override
    public void onRequestPermissionsResult(
            int requestCode, @NonNull String[] permissions,
            @NonNull int[] grantResults)
    {
        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults);
        // Check condition
        if (requestCode == 100 && (grantResults.length > 0)
                && (grantResults[0] + grantResults[1]
                == PackageManager.PERMISSION_GRANTED)) {
            // When permission are granted
            // Call  method
            getCurrentLocation();
        }
        else {
            // When permission are denied
            // Display toast
            Toast
                    .makeText(getApplicationContext(),
                            "Permission denied",
                            Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getCurrentLocation()
    {
        // Initialize Location manager
        LocationManager locationManager
                = (LocationManager)getApplicationContext()
                .getSystemService(
                        Context.LOCATION_SERVICE);
        // Check condition
        if (locationManager.isProviderEnabled(
                LocationManager.GPS_PROVIDER)
                || locationManager.isProviderEnabled(
                LocationManager.NETWORK_PROVIDER)) {
            // When location service is enabled
            // Get last location
            client.getLastLocation().addOnCompleteListener(
                    new OnCompleteListener<Location>() {
                        @Override
                        public void onComplete(
                                @NonNull Task<Location> task)
                        {

                            // Initialize location
                            Location location
                                    = task.getResult();
                            // Check condition
                            if (location != null) {
                                // When location result is not
                                // null set latitude
//                                tvLatitude.setText(
//                                        String.valueOf(
//                                                location
//                                                        .getLatitude()));

                                Log.d("latitudesumit","latitudesumit"+ String.valueOf(
                                        location
                                                .getLatitude()));


                                Log.d("longitudesumit","longitudesumit"+ String.valueOf(
                                        location
                                                .getLongitude()));
                                // set longitude
//                                tvLongitude.setText(
//                                        String.valueOf(
//                                                location
//                                                        .getLongitude()));
                            }
                            else {
                                // When location result is null
                                // initialize location request
                                LocationRequest locationRequest
                                        = new LocationRequest()
                                        .setPriority(
                                                LocationRequest
                                                        .PRIORITY_HIGH_ACCURACY)
                                        .setInterval(10000)
                                        .setFastestInterval(
                                                1000)
                                        .setNumUpdates(1);

                                // Initialize location call back
                                LocationCallback
                                        locationCallback
                                        = new LocationCallback() {
                                    @Override
                                    public void
                                    onLocationResult(
                                            LocationResult
                                                    locationResult)
                                    {
                                        // Initialize
                                        // location
                                        Location location1
                                                = locationResult
                                                .getLastLocation();
                                        // Set latitude
//                                        tvLatitude.setText(
//                                                String.valueOf(
//                                                        location1
//                                                                .getLatitude()));
                                        Log.d("longitude","longitude"+ String.valueOf(
                                                location1
                                                        .getLatitude()));
                                        // Set longitude

                                        Log.d("longitude","longitude"+String.valueOf(
                                                location1
                                                        .getLongitude()));
//                                        tvLongitude.setText(
//                                                String.valueOf(
//                                                        location1
//                                                                .getLongitude()));
                                    }
                                };

                                // Request location updates
                                client.requestLocationUpdates(
                                        locationRequest,
                                        locationCallback,
                                        Looper.myLooper());
                            }
                        }
                    });
        }
        else {
            // When location service is not enabled
            // open location setting
            startActivity(
                    new Intent(
                            Settings
                                    .ACTION_LOCATION_SOURCE_SETTINGS)
                            .setFlags(
                                    Intent.FLAG_ACTIVITY_NEW_TASK));
        }
    }

}
