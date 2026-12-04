package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID1;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class PolylineActivity extends AppCompatActivity implements OnMapReadyCallback {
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
        getPoints();
    }

    private void getPoints() {
        SimpleDateFormat timeStampFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date myDate = new Date();
        String date = timeStampFormat.format(myDate);

        try {
            JSONObject requestJson = new JSONObject();
            requestJson.put("instructor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID1));
            requestJson.put("student_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));

            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest
                    (Request.Method.POST, Contract.FetchPolyline, requestJson, new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            try {
                                if (response.getBoolean("status") && response.getInt("success") == 1) {
                                    JSONArray dataArray = response.getJSONArray("Data");

                                    locationArrayList.clear();

                                    // Get the first object
                                    if (dataArray.length() > 0) {
                                        JSONObject firstData = dataArray.getJSONObject(0);
                                        double firstLat = firstData.getDouble("lat");
                                        double firstLng = firstData.getDouble("lng");
                                        if (firstLat != 0 && firstLng != 0) {
                                            locationArrayList.add(new LatLng(firstLat, firstLng));
                                        }
                                    }

                                    // Get the last object
                                    if (dataArray.length() > 1) {
                                        JSONObject lastData = dataArray.getJSONObject(dataArray.length() - 1);
                                        double lastLat = lastData.getDouble("lat");
                                        double lastLng = lastData.getDouble("lng");
                                        if (lastLat != 0 && lastLng != 0) {
                                            locationArrayList.add(new LatLng(lastLat, lastLng));
                                        }
                                    }

                                    if (mMap != null && !locationArrayList.isEmpty()) {
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(locationArrayList.get(0), 14));
                                                drawPolyline();
                                            }
                                        });
                                    }
                                } else {
                                    Toast.makeText(PolylineActivity.this, "No Data", Toast.LENGTH_SHORT).show();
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

   /* private void drawPolyline() {
        if (mMap == null) {
            Log.e("PolylineActivity", "GoogleMap is not ready");
            return;
        }

        // Clear the map to avoid any old markers or polylines
        mMap.clear();

        // Add markers for the start and end points
        if (locationArrayList.size() > 0) {
            LatLng startPoint = locationArrayList.get(0);
            LatLng endPoint = locationArrayList.get(locationArrayList.size() - 1);

            Log.d("PolylineActivity", "Drawing start marker at: " + startPoint.latitude + ", " + startPoint.longitude);
            mMap.addMarker(new MarkerOptions().position(startPoint).title("Start"));

            Log.d("PolylineActivity", "Drawing end marker at: " + endPoint.latitude + ", " + endPoint.longitude);
            mMap.addMarker(new MarkerOptions().position(endPoint).title("End"));
        }

        // Draw the polyline based on the updated list
        PolylineOptions polylineOptions = new PolylineOptions()
                .addAll(locationArrayList)
                .width(10)
                .color(Color.RED)
                .geodesic(true);
        mMap.addPolyline(polylineOptions);
    }*/
   private void drawPolyline() {
       if (mMap == null) {
           Log.e("PolylineActivity", "GoogleMap is not ready");
           return;
       }

       // Clear the map to avoid any old markers or polylines
       mMap.clear();

       // Add markers for the start and end points with different colors and custom text
       if (locationArrayList.size() > 0) {
           LatLng startPoint = locationArrayList.get(0);
           LatLng endPoint = locationArrayList.get(locationArrayList.size() - 1);

           // Add a start marker with a custom color (e.g., GREEN) and title "Start"
           Log.d("PolylineActivity", "Drawing start marker at: " + startPoint.latitude + ", " + startPoint.longitude);
           mMap.addMarker(new MarkerOptions()
                   .position(startPoint)
                   .title("Start")
                   .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));

           // Add an end marker with a custom color (e.g., BLUE) and title "End"
           Log.d("PolylineActivity", "Drawing end marker at: " + endPoint.latitude + ", " + endPoint.longitude);
           mMap.addMarker(new MarkerOptions()
                   .position(endPoint)
                   .title("End")
                   .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
       }

       // Draw the polyline based on the updated list
       PolylineOptions polylineOptions = new PolylineOptions()
               .addAll(locationArrayList)
               .width(10)
               .color(Color.RED)
               .geodesic(true);
       mMap.addPolyline(polylineOptions);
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
