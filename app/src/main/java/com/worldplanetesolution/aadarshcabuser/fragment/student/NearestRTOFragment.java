package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.NearestRTOAdapter;
import com.worldplanetesolution.aadarshcabuser.model.NearestRTOModel;
import com.worldplanetesolution.aadarshcabuser.utils.RecyclerTouchListener;


import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class NearestRTOFragment extends Fragment implements OnMapReadyCallback {


    private GoogleMap mMap;
    private ArrayList<NearestRTOModel> models = new ArrayList<>();
    private Marker mMarker;
    private LatLngBounds.Builder builder;
    private LatLngBounds bounds;
    public static final String TAG = NearestRTOFragment.class.getCanonicalName();
    private RecyclerView rv;
    private NearestRTOModel list;
    private NearestRTOAdapter mNearestRTOAdapter;

    String[] location = {"RTO Nagpur MH49", "RTO Office Nagpur West", "RTO, Nagpur Rural"};

    public NearestRTOFragment() {
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_nearest_rto, container, false);

        SupportMapFragment mapFragment = (SupportMapFragment) this.getChildFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        rv = view.findViewById(R.id.rv);
        rv.setHasFixedSize(true);
        rv.setFocusable(true);
        rv.setFocusableInTouchMode(true);
        rv.setClickable(true);
        rv.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));


        rv.addOnItemTouchListener(new RecyclerTouchListener(getContext(), rv, new RecyclerTouchListener.ClickListener() {
            @Override
            public void onClick(View view, int position) {
                list = models.get(position);
                LatLng latLng = new LatLng(list.getLat(), list.getLng());
                addZoomArea(latLng);
            }
            @Override
            public void onLongClick(View view, int position) {
            }
        }));

        return view;
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        list();
        setDataToMap();
    }

    private void setDataToMap() {
        builder = new LatLngBounds.Builder();
        for (int i = 0; i < list().size(); i++) {
            Log.i(TAG, "setDataToMap: " + list().get(i).getLat() + ":" + list().get(i).getLng());
            mMarker = mMap.addMarker(new MarkerOptions()
                    .position(new LatLng(list().get(i).getLat(), list().get(i).getLng()))
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN))
                    .title(list().get(i).getLocation())
            );
            addZoomArea();

            list = new NearestRTOModel(list().get(i).getLat(), list().get(i).getLat(), location[i]);

            models.add(list);
            //adding to adapter
            mNearestRTOAdapter = new NearestRTOAdapter(models, getContext());
            rv.setAdapter(mNearestRTOAdapter);

        }
    }

    private ArrayList<NearestRTOModel> list() {
        models.clear();
        NearestRTOModel nearestRTOModel = new NearestRTOModel(21.123110, 79.038590, "Hingna T point");
        models.add(nearestRTOModel);

        nearestRTOModel = new NearestRTOModel(21.136049, 78.987373, "Datta Wadi Nagpur");
        models.add(nearestRTOModel);

        nearestRTOModel = new NearestRTOModel(21.123110, 79.038561, "Crpf Branch");
        models.add(nearestRTOModel);
        return models;
    }

    public void addZoomArea() {
        builder.include(mMarker.getPosition());
        bounds = builder.build();
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        int padding = (int) (width * 0.20); // offset from edges of the map 10% of screen
        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, width, height, padding);
        mMap.animateCamera(cu);
    }

    public void addZoomArea(LatLng latLng) {
        builder.include(mMarker.getPosition());
        bounds = builder.build();
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        int padding = (int) (width * 0.50); // offset from edges of the map 10% of screen
        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, width, height, padding);
        CameraUpdate cameraUpdate = CameraUpdateFactory.newLatLngZoom(latLng, 15.0f);
        mMap.animateCamera(cameraUpdate);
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
