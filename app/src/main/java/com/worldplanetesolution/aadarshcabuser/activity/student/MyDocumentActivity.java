package com.worldplanetesolution.aadarshcabuser.activity.student;


import static com.worldplanetesolution.aadarshcabuser.utils.Contract.URL_DOC;

import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;


import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyDocumentActivity extends AppCompatActivity {
    private static final int CAMERA_REQUEST = 100;
    private static final int MY_CAMERA_PERMISSION_CODE = 100;
    private static final int FILE_SELECT_CODE = 0;
    private static final int SELECT_PICTURE = 1;
    private String selectedImagePath;
    private PopupWindow popupWindow;
    private Button btnCamera, btnGallery;
    private String documentid = "";
    private String documentName = "";
    private String userId = "";
    private String regId = "";
    private Bitmap bm;
    private ProgressDialog progressDialog;
    private ByteArrayOutputStream bos;
    private String encodeString = null;
    private String sImage = "";
    private ImageView img_ageproof, img_signature, img_profile, img_Pan, img_Residential_proof, img_drivinglic;
    private SQLiteDataHelpers db;
    private ProgressDialog progress;
    private static final int REQUEST_IMAGE_CAPTURE = 111;
    private static final int PICK_IMAGE_REQUEST = 1;
    private static final String TAG = "MyDocumentActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_document);
        initializeViews();
        setupUserDetails();
        setupListeners();
        getDocument();



    }

    private void initializeViews() {
        img_ageproof = findViewById(R.id.img_aadhar);
        img_profile = findViewById(R.id.img_profile);
        img_signature = findViewById(R.id.img_signature);
        img_Pan = findViewById(R.id.img_Pan);
        img_Residential_proof = findViewById(R.id.img_Residential_proof);
        img_drivinglic = findViewById(R.id.img_drivinglic);
    }

    private void setupUserDetails() {
        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");
        SharedPreferences preferences = getApplicationContext().getSharedPreferences("registraioncode", Context.MODE_PRIVATE);
        regId = preferences.getString("REG_ID", regId);
        Log.d("regId", "regId: " + regId);
        Log.d("UserId", userId);
    }

    private void setupListeners() {
        img_ageproof.setOnClickListener(view -> handleImageClick("1", "documents"));
        img_signature.setOnClickListener(view -> handleImageClick("2", "sign_img"));
        img_profile.setOnClickListener(view -> handleImageClick("2727", "reg_image"));
        img_Residential_proof.setOnClickListener(view -> handleImageClick("2", "documents"));
        img_drivinglic.setOnClickListener(view -> handleImageClick("6", "documents"));
    }

    /*private void handleImageClick(String docId, String docName) {
        if (ContextCompat.checkSelfPermission(MyDocumentActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(MyDocumentActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);
        } else {
            documentid = docId;
            documentName = docName;
            showImageOptionsPopup();
        }
    }*/

    private void handleImageClick(String docId, String docName) {
        documentid = docId;
        documentName = docName;

        // Check for both permissions
        if (ContextCompat.checkSelfPermission(MyDocumentActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
                || ContextCompat.checkSelfPermission(MyDocumentActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(MyDocumentActivity.this,
                    new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA}, 100);
        } else {
            showImageOptionsPopup();
        }
    }

    private void showImageOptionsPopup() {
      /*  View popupView = LayoutInflater.from(MyDocumentActivity.this).inflate(R.layout.popupcamera, null);

        // Ensure popupWindow is focusable and has a background
        popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(Color.WHITE));
        popupWindow.setOutsideTouchable(true); // Allow tapping outside to dismiss
        popupWindow.setFocusable(true); // Make it focusable to receive back button events

        btnCamera = popupView.findViewById(R.id.camera);
        btnGallery = popupView.findViewById(R.id.gallery);

        // Set width and height based on your requirement
        popupWindow.setWidth(WindowManager.LayoutParams.WRAP_CONTENT);
        popupWindow.setHeight(WindowManager.LayoutParams.WRAP_CONTENT);

        // Show at the center of the view
        popupWindow.showAtLocation(popupView, Gravity.CENTER, 0, 0);

        // Button Click Listeners
        btnCamera.setOnClickListener(view -> {
            startCamera();
            popupWindow.dismiss(); // Dismiss popup when button is clicked
        });
        btnGallery.setOnClickListener(view -> {
            selectImage();
            popupWindow.dismiss(); // Dismiss popup when button is clicked
        });*/
        Button btnCamera, btnGallery;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater layoutInflater = this.getLayoutInflater();
        View dialogView = layoutInflater.inflate(R.layout.popupcamera, null);
        builder.setView(dialogView);
        final AlertDialog alertDialog = builder.create();
        btnCamera = dialogView.findViewById(R.id.camera);
        btnGallery = dialogView.findViewById(R.id.gallery);


        btnCamera.setOnClickListener(view -> {
            startCamera();
            popupWindow.dismiss(); // Dismiss popup when button is clicked
        });
        btnGallery.setOnClickListener(view -> {
            selectImage();
            popupWindow.dismiss(); // Dismiss popup when button is clicked
        });

        //alertDialog.setCancelable(false);
        Window window = alertDialog.getWindow();
        WindowManager.LayoutParams wmlp = window.getAttributes();
        wmlp.gravity = Gravity.CENTER;
        wmlp.flags &= ~WindowManager.LayoutParams.FLAG_DIM_BEHIND;
        window.setAttributes(wmlp);
        wmlp.windowAnimations = R.style.dialog_animation;
        window.setBackgroundDrawable(new
                ColorDrawable(android.graphics.Color.TRANSPARENT));
        alertDialog.show();
    }

    private void startCamera() {
        if (ContextCompat.checkSelfPermission(MyDocumentActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(MyDocumentActivity.this, new String[]{Manifest.permission.CAMERA}, MY_CAMERA_PERMISSION_CODE);
        } else {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(cameraIntent, CAMERA_REQUEST);
        }
    }

    private void selectImage() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(Intent.createChooser(intent, "Select Image"), SELECT_PICTURE);
    }
    @RequiresApi(api = Build.VERSION_CODES.M)
    private void uploadImage() {
        if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.CAMERA}, MY_CAMERA_PERMISSION_CODE);
        } else {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(cameraIntent, CAMERA_REQUEST);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == MY_CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startCamera();
            } else {
                Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == 100) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showImageOptionsPopup();
            } else {
                Toast.makeText(this, "Read external storage permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == SELECT_PICTURE) {
                handleGalleryResult(data);
            } else if (requestCode == CAMERA_REQUEST) {
                handleCameraResult(data);
            }
        }
    }

    private void handleGalleryResult(@Nullable Intent data) {
        if (data != null) {
            Uri uri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                sImage = Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP);
                updateImageView(uri);
                SaveDocument();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void handleCameraResult(@Nullable Intent data) {
        if (data != null) {
            Bitmap picture = (Bitmap) data.getExtras().get("data");
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            picture.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            sImage = Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP);
            updateImageView(picture);
            SaveDocument();
        }
    }

    private void updateImageView(Uri uri) {
        switch (documentName) {
            case "sign_img":
                img_signature.setImageURI(uri);
                break;
            case "documents":
                switch (documentid) {
                    case "1":
                        img_ageproof.setImageURI(uri);
                        break;
                    case "2":
                        img_Residential_proof.setImageURI(uri);
                        break;
                    case "6":
                        img_drivinglic.setImageURI(uri);
                        break;
                }
                break;
            case "reg_image":
                img_profile.setImageURI(uri);
                break;
        }
    }

    private void updateImageView(Bitmap bitmap) {
        switch (documentName) {
            case "sign_img":
                img_signature.setImageBitmap(bitmap);
                break;
            case "documents":
                switch (documentid) {
                    case "1":
                        img_ageproof.setImageBitmap(bitmap);
                        break;
                    case "2":
                        img_Residential_proof.setImageBitmap(bitmap);
                        break;
                    case "6":
                        img_drivinglic.setImageBitmap(bitmap);
                        break;
                }
                break;
            case "reg_image":
                img_profile.setImageBitmap(bitmap);
                break;
        }
    }

    public void SaveDocument() {
        // Method implementation for saving document
    }

    public void getDocument() {
        progress = new ProgressDialog(this);
        progress.setMessage("Please wait....");
        progress.setCancelable(false);
        progress.show();
        JsonObjectRequest jsonRequest = new JsonObjectRequest(Request.Method.POST, URL_DOC, null,
                response -> {
                    try {
                        progress.dismiss();
                        JSONArray ja = response.getJSONArray("user_documents");
                        if (ja.length() > 0) {
                            for (int i = 0; i < ja.length(); i++) {
                                JSONObject jsonObject = ja.getJSONObject(i);
                                String doc_id = jsonObject.getString("doc_id");
                                String doc_img = jsonObject.getString("doc_img");
                                switch (doc_id) {
                                    case "1":
                                        Glide.with(getApplicationContext()).load(doc_img).into(img_ageproof);
                                        break;
                                    case "2":
                                        Glide.with(getApplicationContext()).load(doc_img).into(img_signature);
                                        break;
                                    case "2727":
                                        Glide.with(getApplicationContext()).load(doc_img).into(img_profile);
                                        break;
                                    case "6":
                                        Glide.with(getApplicationContext()).load(doc_img).into(img_drivinglic);
                                        break;
                                }
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    error.printStackTrace();
                    progress.dismiss();
                });
        Volley.newRequestQueue(this).add(jsonRequest);
    }
}