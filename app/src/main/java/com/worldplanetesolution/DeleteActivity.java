package com.worldplanetesolution;

import static com.worldplanetesolution.aadarshcabuser.utils.ImageUtil.printLog;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.FontResourcesParserCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.bumptech.glide.Glide;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapFragment;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.gson.Gson;
import com.razorpay.PaymentResultListener;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.student.DocumentUploadActivity1;
import com.worldplanetesolution.aadarshcabuser.model.ImageModel1;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.model.MediaModel;
import com.worldplanetesolution.aadarshcabuser.utils.DirectionsJSONParser;
import com.worldplanetesolution.aadarshcabuser.utils.ImageUtil;
import com.worldplanetesolution.aadarshcabuser.utils.MultipartRequest;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyMultipartRequest;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

public class DeleteActivity  extends AppCompatActivity
        implements PaymentResultListener {

    private Button btnPay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete);

        Checkout.preload(getApplicationContext());

        btnPay = findViewById(R.id.btnPay);

        btnPay.setOnClickListener(v -> startPayment());
    }

    private void startPayment() {

        Checkout checkout = new Checkout();

        checkout.setKeyID("rzp_live_b1F3bRXP2kGeIj");

        try {

            JSONObject options = new JSONObject();

            options.put("name", "Adarsh Driving");
            options.put("description", "Adarsh Driving Payment");

            options.put("currency", "INR");

            // ₹100
            options.put("amount", 10000);

            JSONObject prefill = new JSONObject();

            prefill.put("email", "customer@gmail.com");
            prefill.put("contact", "9876543210");

            options.put("prefill", prefill);

            checkout.open(this, options);

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Error : " + e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

            Log.e("RAZORPAY", e.getMessage());
        }
    }

    @Override
    public void onPaymentSuccess(String razorpayPaymentID) {

        Log.d("RAZORPAY", "Payment Success : "
                + razorpayPaymentID);

        Toast.makeText(
                this,
                "Payment Successful\nID : "
                        + razorpayPaymentID,
                Toast.LENGTH_LONG
        ).show();

        // Call API to update order status here
    }

    @Override
    public void onPaymentError(int code, String response) {

        Log.e("RAZORPAY", "Error Code : " + code);
        Log.e("RAZORPAY", "Response : " + response);

        Toast.makeText(
                this,
                "Payment Failed\n" + response,
                Toast.LENGTH_LONG
        ).show();
    }
}