package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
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
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.ShortTermAdapter;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.Schedule;
import com.worldplanetesolution.aadarshcabuser.model.TrackModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 */
public class ClassesFragment extends Fragment implements OnMapReadyCallback {
    private GoogleMap mMap;
    private ArrayList<Schedule> mArrayList = new ArrayList<>();
    private ShortTermAdapter mShortTermAdapter;
    private RecyclerView mRecyclerView;
    TextView total_class, attempt_class, date_txt, text;
    Button pick_btn;
    String Message;
    ImageView img_drive;
    private Marker mMarker;
    private LatLngBounds bounds;
    private LatLngBounds.Builder builder;
    private LatLng desitinationPosition;
    private double latitude;
    private double longitude;
    public static final String TAG = ClassesFragment.class.getCanonicalName();
    private LatLng currentPosition;
    ArrayList<TrackModel> models = new ArrayList<>();
    private SQLiteDataHelpers db;
    private String userId = "";
    private String InstructorId="";


    public ClassesFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        View view = inflater.inflate(R.layout.fragment_short_term, container, false);


        SupportMapFragment mapFragment = (SupportMapFragment) this.getChildFragmentManager().findFragmentById(R.id.map1);
        mapFragment.getMapAsync(this);
//        mRecyclerView = (RecyclerView) view.findViewById(R.id.short_recycler);
        total_class = (TextView) view.findViewById(R.id.total_class);
        attempt_class = (TextView) view.findViewById(R.id.attempt_class);
        date_txt = (TextView) view.findViewById(R.id.date_txt);
        img_drive = (ImageView) view.findViewById(R.id.img_drive);
//        img_drive=(Button)view.findViewById(R.id.pick_btn);

        db = new SQLiteDataHelpers(getContext());
        HashMap<String, String> user = db.getUserDetails();


        SharedPreferences preferences = this.getActivity().getSharedPreferences("instructor_id", Context.MODE_PRIVATE);

        InstructorId = preferences.getString("Instructorid", InstructorId);
        Log.d("Classfragment",InstructorId);
        img_drive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //   trackingdata();
                //         requestForPick();

            }
        });


        final Handler autoUpdateHandler = new Handler();
        autoUpdateHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                //start the following method every 1 second.
                desitinationPosition = new LatLng(latitude, longitude);
                trackingdata();
                autoUpdateHandler.postDelayed(this, 1000);

            }
        }, 1000);


        return view;
    }
    private void trackingdata() {
        Log.i(TAG, "trackingdata: ");
        models.clear();
        Map<String, String> params = new HashMap<>();
        params.put("user_id", userId);
        params.put("instructor_id", InstructorId);
        params.put("flag", "start");
        final JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST, Contract.TRACKING_DATA,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getInt("success") == 1) {
                                JSONArray jsonArray = response.getJSONArray("Data");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);
                                    Log.i(TAG, "onResponse: " + object);

                                    TrackModel model = new TrackModel(
                                            object.getDouble("lat"),
                                            object.getDouble("long"),
                                            object.getString("address"),
                                            object.getString("time"),
                                            object.getString("url")
                                    );
                                    models.add(model);
                                    latitude = object.getDouble("lat");
                                    longitude = object.getDouble("long");
                                }
                                LatLng latLng = new LatLng(latitude, longitude);
                                mMarker = mMap.addMarker(new MarkerOptions()
                                        .icon(bitmapDescriptorFromVector(getContext(), R.drawable.ic_cab_vertical_top_view))
                                        .position(latLng)); //Adding a title
                                //move map camera

                                CameraPosition cameraPosition = new CameraPosition.Builder()
                                        .target(latLng)
                                        .zoom(17.0f).build();
                                //Zoom in and animate the camera.
                                mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));


                                //  currentPosition = new LatLng(nLastLocation.getLatitude(), nLastLocation.getLongitude());
                                currentPosition = new LatLng(latitude, longitude);


                            } else {
                                Log.i(TAG, "onResponse: else");
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.i(TAG, "onErrorResponse: " + error.getMessage());
                    }
                }
        );
        AppController.getInstance(getContext()).addToRequest(jsonRequest);

    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
    }


    private BitmapDescriptor bitmapDescriptorFromVector(Context context, int vectorResId) {
        Drawable vectorDrawable = ContextCompat.getDrawable(context, vectorResId);
        vectorDrawable.setBounds(0, 0, vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight());
        Bitmap bitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        vectorDrawable.draw(canvas);
        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }
}