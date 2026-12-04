package com.worldplanetesolution.aadarshcabuser.fragment.student;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScheduleDetailsFragment extends FragmentActivity implements OnMapReadyCallback {

    public static final String TAG = ScheduleDetailsFragment.class.getSimpleName();

    // ── Views ─────────────────────────────────────────────────────────────────
    private TextView txtId, txtTrainee, txtInstructor, txtDate, txtStartKm, txtEndKm, txtTot, txtStime, txtEtime;

    // ── Data passed from FullCourseFragment ───────────────────────────────────
    private String userId = "";
    private String date   = "";

    // ── Map ───────────────────────────────────────────────────────────────────
    private GoogleMap mMap;
    private SupportMapFragment mapFragment;

    // Trip data to draw on map once it is ready
    private LatLng   tripStart = null;
    private LatLng   tripEnd   = null;
    private List<LatLng> latLongPoints = new ArrayList<>();

    // ── Lifecycle ─────────────────────────────────────────────────────────────

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule_details);

        // Read extras sent from FullCourseFragment via FullCourseAdapter
        Intent intent = getIntent();
        userId = intent.getStringExtra("user_id");
        date   = intent.getStringExtra("date");
        if (userId == null) userId = "";
        if (date   == null) date   = "";

        Log.d(TAG, "onCreate: userId=" + userId + "  date=" + date);

        // Wire views
        txtId         = findViewById(R.id.num_period);
        txtTrainee    = findViewById(R.id.txt_trainee);
        txtInstructor = findViewById(R.id.txt_instructor);
        txtDate       = findViewById(R.id.txt_date);
        txtStartKm    = findViewById(R.id.txt_start_km);
        txtEndKm      = findViewById(R.id.txt_distance);
        txtTot        = findViewById(R.id.tot_distance);
        txtStime      = findViewById(R.id.stime);
        txtEtime      = findViewById(R.id.etime);

        // Show date passed from list immediately (before API responds)
        if (!date.isEmpty()) {
            txtDate.setText(date);
        }

        // Init map
        mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Fetch trip details
        getDemoTripDetails();
    }

    // ── API ───────────────────────────────────────────────────────────────────

    /**
     * Calls DEMO_TRIP_API with student_id = userId and date.
     * Populates UI fields and stores lat/long points for the map.
     */
    private void getDemoTripDetails() {

        StringRequest request = new StringRequest(
                Request.Method.POST,
                Contract.DEMO_TRIP_API,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d(TAG, "getDemoTripDetails response: " + response);
                        try {
                            JSONObject root = new JSONObject(response);
                            if (root.optInt("success", 0) != 1) {
                                Toast.makeText(ScheduleDetailsFragment.this,
                                        root.optString("message", "No trip found."),
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }

                            JSONArray data = root.getJSONArray("data");
                            if (data.length() == 0) {
                                Toast.makeText(ScheduleDetailsFragment.this,
                                        "No trip records found.", Toast.LENGTH_SHORT).show();
                                return;
                            }

                            // Use the first record
                            JSONObject trip = data.getJSONObject(0);

                            // ── Fill text fields ──────────────────────────
                            txtId.setText(trip.optString("id", "-"));

                            String studentName = trip.optString("student_name", "");
                            if (studentName.isEmpty()) {
                                studentName = (trip.optString("student_first_name", "")
                                        + " " + trip.optString("student_last_name", "")).trim();
                            }
                            txtTrainee.setText(studentName);

                            // Instructor name is not in this response directly;
                            // use instructor_id as fallback until backend adds the name.
                            txtInstructor.setText(trip.optString("instructor_id", "-"));

                            // Date — from API "date" field
                            txtDate.setText(trip.optString("date", date));

                            // Start Time — from API "start_time"
                            String startTime = trip.optString("start_time", "");
                            txtStime.setText(startTime.isEmpty() ? "-" : startTime);

                            // End Time — from API "end_time"
                            String endTime = trip.optString("end_time", "null");
                            if ("null".equalsIgnoreCase(endTime) || endTime.trim().isEmpty()) {
                                txtEtime.setText("-");
                            } else {
                                txtEtime.setText(endTime);
                            }

                            // Start KM — from API "start_reading"
                            String startReading = trip.optString("start_reading", "");
                            txtStartKm.setText(startReading.isEmpty() ? "-" : startReading);

                            // End KM — from API "end_reading"
                            String endReading = trip.optString("end_reading", "null");
                            if ("null".equalsIgnoreCase(endReading) || endReading.trim().isEmpty()) {
                                txtEndKm.setText("-");
                            } else {
                                txtEndKm.setText(endReading);
                            }

                            // Total KM — from API "total_reading"
                            String totalReading = trip.optString("total_reading", "");
                            txtTot.setText(totalReading.isEmpty() ? "-" : totalReading);

                            // ── Parse lat_long array (breadcrumb points) ──
                            latLongPoints.clear();
                            JSONArray latLongArr = trip.optJSONArray("lat_long");
                            if (latLongArr != null) {
                                for (int i = 0; i < latLongArr.length(); i++) {
                                    JSONObject pt = latLongArr.getJSONObject(i);
                                    double ptLat = Double.parseDouble(pt.optString("lat", "0"));
                                    double ptLng = Double.parseDouble(pt.optString("long", "0"));
                                    latLongPoints.add(new LatLng(ptLat, ptLng));
                                }
                            }

                            // ── Parse start_lat_log and end_lat_log ───────
                            // Format: "lat,lng"  e.g. "21.11686,79.08815"
                            String startLatLog = trip.optString("start_lat_log", "");
                            String endLatLog   = trip.optString("end_lat_log",   "");
                            tripStart = parseLatLng(startLatLog);
                            tripEnd   = parseLatLng(endLatLog);

                            // If no explicit start/end, fall back to first/last breadcrumb
                            if (tripStart == null && !latLongPoints.isEmpty()) {
                                tripStart = latLongPoints.get(0);
                            }
                            if (tripEnd == null && !latLongPoints.isEmpty()) {
                                tripEnd = latLongPoints.get(latLongPoints.size() - 1);
                            }

                            // Draw on map if it is already ready
                            if (mMap != null) {
                                drawTripOnMap();
                            }

                        } catch (JSONException e) {
                            Log.e(TAG, "getDemoTripDetails parse error: " + e.getMessage());
                            Toast.makeText(ScheduleDetailsFragment.this,
                                    "Error reading trip data.", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e(TAG, "getDemoTripDetails error: " + error.toString());
                        Toast.makeText(ScheduleDetailsFragment.this,
                                "Network error. Please try again.", Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("student_id", userId);
                params.put("date",       date);
                return params;
            }
        };

        AppController.getInstance(getApplicationContext()).addToRequest(request);
    }

    // ── Map ───────────────────────────────────────────────────────────────────

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        mMap.getUiSettings().setZoomControlsEnabled(true);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            mMap.setMyLocationEnabled(true);
        }

        // If API already returned data, draw immediately; otherwise wait for it
        if (tripStart != null || !latLongPoints.isEmpty()) {
            drawTripOnMap();
        }
    }

    /**
     * Pins a green START marker (start_lat_log) and a red END marker (end_lat_log),
     * then draws a blue polyline using FreeRoute API to follow actual roads.
     * Camera is auto-fitted to show all points.
     */
    private void drawTripOnMap() {
        if (mMap == null) return;
        mMap.clear();

        LatLngBounds.Builder boundsBuilder = new LatLngBounds.Builder();
        boolean hasPoints = false;

        // ── Start marker — green pin (from start_lat_log) ─────────────────────
        if (tripStart != null) {
            mMap.addMarker(new MarkerOptions()
                    .position(tripStart)
                    .title("Start")
                    .icon(BitmapDescriptorFactory
                            .defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));
            boundsBuilder.include(tripStart);
            hasPoints = true;
        }

        // ── End marker — red pin (from end_lat_log) ───────────────────────────
        if (tripEnd != null) {
            mMap.addMarker(new MarkerOptions()
                    .position(tripEnd)
                    .title("End")
                    .icon(BitmapDescriptorFactory
                            .defaultMarker(BitmapDescriptorFactory.HUE_RED)));
            boundsBuilder.include(tripEnd);
            hasPoints = true;
        }

        // Include breadcrumb points in bounds even if only one marker exists
        for (LatLng pt : latLongPoints) {
            boundsBuilder.include(pt);
            hasPoints = true;
        }

        // ── Fit camera to all points ──────────────────────────────────────────
        if (hasPoints) {
            try {
                LatLngBounds bounds = boundsBuilder.build();
                mMap.animateCamera(CameraUpdateFactory.newLatLngBounds(bounds, 150));
            } catch (Exception e) {
                // Fallback: zoom on the start point (or end if start is null)
                LatLng center = tripStart != null ? tripStart : tripEnd;
                if (center != null) {
                    mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(center, 15f));
                }
            }
        }

        // ── Fetch route from Google Directions API ────────────────────────────
        if (tripStart != null && tripEnd != null) {
            getDirectionsRoute(tripStart, tripEnd);
        }
    }

    /**
     * Fetches route from FreeRoute API and draws it on the map
     */
    private void getDirectionsRoute(LatLng origin, LatLng destination) {
        String url = buildFreeRouteUrl(origin, destination);
        
        StringRequest directionsRequest = new StringRequest(
                Request.Method.GET,
                url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonResponse = new JSONObject(response);
                            
                            // Check if routes array exists
                            if (jsonResponse.has("routes")) {
                                JSONArray routes = jsonResponse.getJSONArray("routes");
                                if (routes.length() > 0) {
                                    JSONObject route = routes.getJSONObject(0);
                                    JSONObject geometry = route.getJSONObject("geometry");
                                    
                                    // FreeRoute returns coordinates in [lng, lat] format
                                    JSONArray coordinates = geometry.getJSONArray("coordinates");
                                    
                                    // Convert to LatLng points
                                    List<LatLng> routePoints = new ArrayList<>();
                                    for (int i = 0; i < coordinates.length(); i++) {
                                        JSONArray coord = coordinates.getJSONArray(i);
                                        double lng = coord.getDouble(0);
                                        double lat = coord.getDouble(1);
                                        routePoints.add(new LatLng(lat, lng));
                                    }
                                    
                                    if (!routePoints.isEmpty()) {
                                        PolylineOptions polylineOptions = new PolylineOptions()
                                                .addAll(routePoints)
                                                .width(8f)
                                                .color(0xFF1A73E8)   // Google-blue
                                                .geodesic(true);
                                        mMap.addPolyline(polylineOptions);
                                        
                                        Log.d(TAG, "FreeRoute: Drew route with " + routePoints.size() + " points");
                                    }
                                } else {
                                    Log.e(TAG, "FreeRoute: No routes found");
                                    drawFallbackPolyline();
                                }
                            } else if (jsonResponse.has("error")) {
                                String error = jsonResponse.getString("error");
                                Log.e(TAG, "FreeRoute API error: " + error);
                                drawFallbackPolyline();
                            } else {
                                Log.e(TAG, "FreeRoute: Unexpected response format");
                                drawFallbackPolyline();
                            }
                        } catch (JSONException e) {
                            Log.e(TAG, "Error parsing FreeRoute response: " + e.getMessage());
                            drawFallbackPolyline();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e(TAG, "FreeRoute API error: " + error.toString());
                        // Fallback to drawing straight line
                        drawFallbackPolyline();
                    }
                });
        
        AppController.getInstance(getApplicationContext()).addToRequest(directionsRequest);
    }

    /**
     * Builds the FreeRoute API URL with coordinates
     * FreeRoute API endpoint: https://api.freeroute.org/v2/directions/driving-car
     */
    private String buildFreeRouteUrl(LatLng origin, LatLng destination) {
        String apiKey = "fro_95feb4d56981e5eb15ff8c3389dfc5c443cf1002013857b10cee1c44193a2b35";
        String baseUrl = "https://api.freeroute.org/v2/directions/driving-car";
        
        // Build coordinates string: lng,lat|lng,lat format
        StringBuilder coordinates = new StringBuilder();
        coordinates.append(origin.longitude).append(",").append(origin.latitude);
        
        // Add waypoints (breadcrumb points) if available
        if (!latLongPoints.isEmpty()) {
            for (LatLng point : latLongPoints) {
                coordinates.append("|").append(point.longitude).append(",").append(point.latitude);
            }
        }
        
        coordinates.append("|").append(destination.longitude).append(",").append(destination.latitude);
        
        // Build full URL
        String url = baseUrl + "?coordinates=" + coordinates.toString() + "&api_key=" + apiKey;
        
        Log.d(TAG, "FreeRoute URL: " + url);
        return url;
    }

    /**
     * Fallback method to draw straight line if Directions API fails
     */
    private void drawFallbackPolyline() {
        if (mMap == null) return;
        
        List<LatLng> polylinePath = new ArrayList<>();
        
        if (tripStart != null) {
            polylinePath.add(tripStart);
        }
        polylinePath.addAll(latLongPoints);
        if (tripEnd != null) {
            polylinePath.add(tripEnd);
        }

        if (polylinePath.size() >= 2) {
            PolylineOptions polylineOptions = new PolylineOptions()
                    .addAll(polylinePath)
                    .width(8f)
                    .color(0xFF1A73E8)
                    .geodesic(true);
            mMap.addPolyline(polylineOptions);
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    /**
     * Parses "lat,lng" string into a LatLng. Returns null if blank or malformed.
     */
    @Nullable
    private LatLng parseLatLng(String value) {
        if (value == null || value.trim().isEmpty()) return null;
        String[] parts = value.split(",");
        if (parts.length < 2) return null;
        try {
            double lat = Double.parseDouble(parts[0].trim());
            double lng = Double.parseDouble(parts[1].trim());
            if (lat == 0 && lng == 0) return null;
            return new LatLng(lat, lng);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
