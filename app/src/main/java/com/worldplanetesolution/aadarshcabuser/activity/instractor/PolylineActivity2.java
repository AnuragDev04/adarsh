package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.worldplanetesolution.aadarshcabuser.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class PolylineActivity2 extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    private ArrayList<LatLng> locationArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_polyline);

        // Initialize the locationArrayList
        locationArrayList = new ArrayList<>();

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Fetch points data
        getPoints();
    }

    private void getPoints() {
        SimpleDateFormat timeStampFormat = new SimpleDateFormat("dd-M-yyyy");
        Date myDate = new Date();
        String date = timeStampFormat.format(myDate);

        try {
            JSONObject requestJson = new JSONObject();
            requestJson.put("instructor_id", "66");
            requestJson.put("student_id", "7624");
            requestJson.put("date", date);

            String url = "https://drivingseva.com/AndroidApis/index.php/Polyline/get_polyline";

            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest
                    (Request.Method.POST, url, requestJson, new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            try {
                                if (response.getBoolean("status") && response.getInt("success") == 1) {
                                    JSONObject data = response.getJSONObject("Data");

                                    // Parse data and update locationArrayList
                                    double var1 = data.getDouble("Var1");
                                    double var2 = data.getDouble("Var2");
                                    double var3 = data.getDouble("Var3");
                                    double var4 = data.getDouble("Var4");

                                    locationArrayList.clear();
                                    locationArrayList.add(new LatLng(var1, var2));
                                    locationArrayList.add(new LatLng(var3, var4));

                                    // Move map camera to the first location and draw polyline
                                    if (mMap != null && !locationArrayList.isEmpty()) {
                                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(locationArrayList.get(0), 14));
                                        drawPolyline();
                                    }
                                } else {
                                    Toast.makeText(PolylineActivity2.this, "No Data", Toast.LENGTH_SHORT).show();
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            error.printStackTrace();
                        }
                    });

            RequestQueue requestQueue = Volley.newRequestQueue(this);
            requestQueue.add(jsonObjectRequest);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void drawPolyline() {
        PolylineOptions polylineOptions = new PolylineOptions().addAll(locationArrayList).width(10).color(Color.RED).geodesic(true);
        mMap.addPolyline(polylineOptions);

        // Add markers to the map
        for (LatLng location : locationArrayList) {
            mMap.addMarker(new MarkerOptions().position(location));
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        if (!locationArrayList.isEmpty()) {
            drawPolyline();
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(locationArrayList.get(0), 14));
        }
    }
}
