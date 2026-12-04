package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.INSTRUCTOR_ID1;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;

import android.graphics.Color;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.VolleyError;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.gson.Gson;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.DirectionsJSONParser;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class PolylineActivity1 extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    MarkerOptions origin, destination;
    int var1 , var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13,
     var14, var15, var16, var17, var18, var19, var20,var21, var22, var23, var24, var25, var26, var27,
           var28, var29, var30, var31, var32, var33, var34, var35, var36, var37, var38, var39, var40;
    LatLng newLocation1 = new LatLng(var1, var2);
    LatLng newLocation2 = new LatLng(var3, var4);
    LatLng newLocation3 = new LatLng(var5, var6);
    LatLng newLocation4 = new LatLng(var7, var8);
    LatLng newLocation5 = new LatLng(var9, var10);
    LatLng newLocation6 = new LatLng(var11, var12);
    LatLng newLocation7 = new LatLng(var13, var14);
    LatLng newLocation8 = new LatLng(var15, var16);
    LatLng newLocation9 = new LatLng(var17, var18);
    LatLng newLocation10 = new LatLng(var19, var20);
    LatLng newLocation11 = new LatLng(var21, var22);
    LatLng newLocation12 = new LatLng(var23, var24);
    LatLng newLocation13 = new LatLng(var25, var26);
    LatLng newLocation14 = new LatLng(var27, var28);
    LatLng newLocation15 = new LatLng(var29, var30);
    LatLng newLocation16 = new LatLng(var31, var32);
    LatLng newLocation17 = new LatLng(var33, var34);
    LatLng newLocation18 = new LatLng(var35, var36);
    LatLng newLocation19 = new LatLng(var37, var38);
    LatLng newLocation20 = new LatLng(var39, var40);

    private ArrayList<LatLng> locationArrayList;
    String lat = "";
    String longg = "";
    private GoogleApiClient googleApiClient;
    Location location;
    LocationRequest locationRequest;
    final static int REQUEST_LOCATION = 199;
    TextView tvlat, tvlong;
    //new
    private static final int CAMERA_REQUEST = 1888;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_polyline);


        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);


        origin = new MarkerOptions().position(new LatLng(var1, var2)).snippet("Start Point");
        destination = new MarkerOptions().position(new LatLng(var9, var10)).snippet("Stop Point");

        String url = getDirectionsUrl(origin.getPosition(), destination.getPosition());

        PolylineActivity1.DownloadTask downloadTask = new PolylineActivity1.DownloadTask();

        // Start downloading json data from Google Directions API
        downloadTask.execute(url);

        locationArrayList = new ArrayList<>();

        locationArrayList.add(newLocation1);
        locationArrayList.add(newLocation2);
        locationArrayList.add(newLocation3);
        locationArrayList.add(newLocation4);
        locationArrayList.add(newLocation5);
        locationArrayList.add(newLocation6);
        locationArrayList.add(newLocation7);
        locationArrayList.add(newLocation8);
        locationArrayList.add(newLocation9);
        locationArrayList.add(newLocation10);
        locationArrayList.add(newLocation11);
        locationArrayList.add(newLocation12);
        locationArrayList.add(newLocation13);
        locationArrayList.add(newLocation14);
        locationArrayList.add(newLocation15);
        locationArrayList.add(newLocation16);
        locationArrayList.add(newLocation17);
        locationArrayList.add(newLocation18);
        locationArrayList.add(newLocation19);
        locationArrayList.add(newLocation20);

        //tvlat = findViewById(R.id.latTextView);

        /*String url1 = "https://www.google.com/maps/dir/?api=1&destination=" + getData.getLat() + "," + getData.getLongs() + "&travelmode=driving";
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url1));
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        getApplication().startActivity(intent);*/


        getPoints();

    }

    private void getPoints() {
        SimpleDateFormat timeStampFormat = new SimpleDateFormat("dd-M-yyyy");
        Date myDate = new Date();
        String date = timeStampFormat.format(myDate);
        //showProgress(true);
        final JSONObject requestJson;

        try {
            requestJson = new JSONObject();
            requestJson.put("instructor_id", MyApplication.getInstance().getFromSharedPreference(INSTRUCTOR_ID1));
            requestJson.put("student_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            requestJson.put("date", date);
            new NetworkRequestUtil(this).postData(Contract.FetchPolylineData, requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    LoginModel getList = new Gson().fromJson(response.toString(),  LoginModel.class);
                    if (getList.getSuccess() == 1) {
                        if (getList != null) {

                            //Toast.makeText(PolylineActivity.this, getList.getData().getVar1()+"", Toast.LENGTH_SHORT).show();
                            Toast.makeText(PolylineActivity1.this, var1+"", Toast.LENGTH_SHORT).show();

                            var1 = (int) getList.getData().getVar1();
                            var2 = (int)getList.getData().getVar2();
                            var3 = (int)getList.getData().getVar3();
                            var4 = (int)getList.getData().getVar4();
                            var5 = (int)getList.getData().getVar5();
                            var6 = (int)getList.getData().getVar6();
                            var7 = (int)getList.getData().getVar7();
                            var8 = (int)getList.getData().getVar8();
                            var9 = (int)getList.getData().getVar9();
                            var10 = (int)getList.getData().getVar10();
                            var11 = (int)getList.getData().getVar11();
                            var12 = (int)getList.getData().getVar12();
                            var13 = (int)getList.getData().getVar13();
                            var14 = (int)getList.getData().getVar14();
                            var15 = (int)getList.getData().getVar15();
                            var16 = (int)getList.getData().getVar16();
                            var17 = (int)getList.getData().getVar17();
                            var18 = (int)getList.getData().getVar18();
                            var19 = (int)getList.getData().getVar19();
                            var20 = (int)getList.getData().getVar20();
                            var21 = (int)getList.getData().getVar21();
                            var22 = (int)getList.getData().getVar22();
                            var23 = (int)getList.getData().getVar23();
                            var24 = (int)getList.getData().getVar24();
                            var25 = (int)getList.getData().getVar25();
                            var26 = (int)getList.getData().getVar26();
                            var27 = (int)getList.getData().getVar27();
                            var28 = (int)getList.getData().getVar28();
                            var29 = (int)getList.getData().getVar29();
                            var30 = (int)getList.getData().getVar30();
                            var31 = (int)getList.getData().getVar31();
                            var32 = (int)getList.getData().getVar32();
                            var33 = (int)getList.getData().getVar33();
                            var34 = (int)getList.getData().getVar34();
                            var35 = (int)getList.getData().getVar35();
                            var36 = (int)getList.getData().getVar36();
                            var37 = (int)getList.getData().getVar37();
                            var38 = (int)getList.getData().getVar38();
                            var39 = (int)getList.getData().getVar39();
                            var40 = (int)getList.getData().getVar40();
                            Toast.makeText(PolylineActivity1.this, "get", Toast.LENGTH_SHORT).show();
                            //gotoHome();
                            //MyApplication.getInstance().addToSharedPreference(IDD, getList.getResult());

                        }
                    } else{
                        Toast.makeText(PolylineActivity1.this, "No Data", Toast.LENGTH_SHORT).show();

                    }
                }

                @Override
                public void onError(VolleyError error) {

                }

            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        for (int i = 0; i < locationArrayList.size(); i++) {
            mMap.addMarker(new MarkerOptions().position(locationArrayList.get(i)).title("Marker"));
            mMap.animateCamera(CameraUpdateFactory.zoomTo(18.0f));
            mMap.addPolyline((new PolylineOptions()).add(newLocation1, newLocation2, newLocation3, newLocation4, newLocation5, newLocation6
                            , newLocation7, newLocation8, newLocation9, newLocation10, newLocation11, newLocation12, newLocation13
                            , newLocation14, newLocation15, newLocation16, newLocation17, newLocation18, newLocation19, newLocation20).
                    //mMap.addPolyline((new PolylineOptions()).add(Haldiram, Cyberathon, NitGarden, AmmasIdli, AdarshDriving).
                            width(10)
                    .color(Color.RED)
                    .geodesic(true));
            mMap.moveCamera(CameraUpdateFactory.newLatLng(locationArrayList.get(i)));



            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(newLocation1, 14));


        }


    }

    private class DownloadTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... url) {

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
            PolylineActivity1.ParserTask parserTask = new PolylineActivity1.ParserTask();
            parserTask.execute(result);
        }
    }

    /**
     * A class to parse the JSON format
     */
    private class ParserTask extends AsyncTask<String, Integer, List<List<HashMap<String, String>>>> {

        // Parsing the data in non-ui thread
        @Override
        protected List<List<HashMap<String, String>>> doInBackground(String... jsonData) {

            JSONObject jObject;
            List<List<HashMap<String, String>>> routes = null;

            try {
                jObject = new JSONObject(jsonData[0]);
                DirectionsJSONParser parser = new DirectionsJSONParser();

                routes = parser.parse(jObject);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return routes;
        }

        @Override
        protected void onPostExecute(List<List<HashMap<String, String>>> result) {
            ArrayList points = new ArrayList();
            PolylineOptions lineOptions = new PolylineOptions();

            for (int i = 0; i < result.size(); i++) {

                List<HashMap<String, String>> path = result.get(i);

                for (int j = 0; j < path.size(); j++) {
                    HashMap<String, String> point = path.get(j);

                    double lat = Double.parseDouble(point.get("lat"));
                    double lng = Double.parseDouble(point.get("lng"));
                    LatLng position = new LatLng(lat, lng);

                    points.add(position);
                }

                lineOptions.addAll(points);
                lineOptions.width(12);
                lineOptions.color(Color.RED);
                lineOptions.geodesic(true);

            }

            // Drawing polyline in the Google Map
            if (points.size() != 0)
                mMap.addPolyline(lineOptions);
        }
    }

    private String getDirectionsUrl(LatLng origin, LatLng dest) {

        // Origin of route
        String str_origin = "origin=" + origin.latitude + "," + origin.longitude;

        // Destination of route
        String str_dest = "destination=" + dest.latitude + "," + dest.longitude;

        //setting transportation mode
        String mode = "mode=driving";
        // Building the parameters to the web service
        String sensor = null;
        String parameters = str_origin + "&" + str_dest + "&" + sensor + "&" + mode;

        // Output format
        String output = "json";

        // Building the url to the web service
        String url = "https://maps.googleapis.com/maps/api/directions/" + output + "?" + parameters + "&key=" + "06d6630e4af03e873fd0d44a520140d1";

        return url;
    }

    /**
     * A method to download json data from url
     */
    private String downloadUrl(String strUrl) throws IOException {
        String data = "";
        InputStream iStream = null;
        HttpURLConnection urlConnection = null;
        try {
            URL url = new URL(strUrl);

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
}
