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
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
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

public class MyDocumentActivity1 extends AppCompatActivity {
    private static final int CAMERA_REQUEST = 100;
    private static final int MY_CAMERA_PERMISSION_CODE = 100;
    String documentid = "";
    String documentName = "";
    private static final int FILE_SELECT_CODE = 0;
    private static final int SELECT_PICTURE = 1;
    private String selectedImagePath;
    Bitmap bm;
    PopupWindow popupWindow;
    Button btnCamera, btnGallery;
    private int REQUEST_CAMERA = 0, SELECT_FILE = 1;


    ImageView img_ageproof, img_signature, img_profile, img_Pan, img_Residential_proof, img_drivinglic;
    //public static final String URL_DOC = "https://drivingseva.com/AndroidApis/index.php/Login/user_documents";
    //public static final String URL_DOC = "http://drivingseva.com/AndroidApis/index.php/Login/upload_user_documents";
    ProgressDialog progressDialog;

    SQLiteDataHelpers db;
    private String userId = "";
    private String regId = "";
    private int REQUEST_IMAGE_CAPTURE = 111;

    ByteArrayOutputStream bos;
    byte[] bt = null;
    String encodeString = null;
    byte[] imgBytes;
    File imgFile;
    String filePath;
    static final int PICK_IMAGE_REQUEST = 1;
    String Base64Image = "";
    String sImage = "";
    TextView txtbase64;
    ProgressDialog progress;


    //    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_document);
        img_ageproof = findViewById(R.id.img_aadhar);
        img_profile = findViewById(R.id.img_profile);
        img_signature = findViewById(R.id.img_signature);
        img_Pan = findViewById(R.id.img_Pan);



//        img_profile.setOnClickListener(this);
//        img_aadhar.setOnClickListener(this);
//        img_ele_bill.setOnClickListener(this);
//        img_Pan.setOnClickListener(this);
//        img_Residential_proof.setOnClickListener(this);
//        img_signature.setOnClickListener(this);

        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        SharedPreferences preferences = getApplicationContext().getSharedPreferences("registraioncode", Context.MODE_PRIVATE);
        regId = preferences.getString("REG_ID", regId);
        Log.d("regId", "regId" + regId);
        Log.d("UserId", userId);


        img_ageproof.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ContextCompat.checkSelfPermission(MyDocumentActivity1.this,
                        Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    // when permission is nor granted
                    // request permission
                    ActivityCompat.requestPermissions(MyDocumentActivity1.this
                            , new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);

                } else {

                    popupageproof();
                }
            }
        });

        img_signature.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (ContextCompat.checkSelfPermission(MyDocumentActivity1.this,
                        Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    // when permission is nor granted
                    // request permission
                    ActivityCompat.requestPermissions(MyDocumentActivity1.this
                            , new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);

                } else {


                    View popupView = LayoutInflater.from(MyDocumentActivity1.this).inflate(R.layout.popupcamera, null);
                    popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);


                    btnCamera = popupView.findViewById(R.id.camera);
                    btnGallery = popupView.findViewById(R.id.gallery);

                    btnCamera.setText("Camera");
                    btnGallery.setText("Gallery");

                    popupWindow.setFocusable(true);


                    popupWindow.setWidth(600);
                    popupWindow.setHeight(400);
                    popupWindow.showAtLocation(popupView, Gravity.CENTER, 0, 0);

                    btnCamera.setOnClickListener(new View.OnClickListener() {
                        @RequiresApi(api = Build.VERSION_CODES.M)
                        @Override
                        public void onClick(View view) {
                            startCamera();
                            documentid = "2";
                            documentName = "sign_img";
                        }
                    });

                    btnGallery.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            selectImage();
                            documentid = "2";
                            documentName = "sign_img";
                        }
                    });
                    // when permission
                    // is granted
                    // create method

                }


            }
        });

        img_Residential_proof.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (ContextCompat.checkSelfPermission(MyDocumentActivity1.this,
                        Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    // when permission is nor granted
                    // request permission
                    ActivityCompat.requestPermissions(MyDocumentActivity1.this
                            , new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);

                } else {
                    View popupView = LayoutInflater.from(MyDocumentActivity1.this).inflate(R.layout.popupcamera, null);
                    popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);


                    btnCamera = popupView.findViewById(R.id.camera);
                    btnGallery = popupView.findViewById(R.id.gallery);

                    btnCamera.setText("Camera");
                    btnGallery.setText("Gallery");

                    popupWindow.setFocusable(true);


                    popupWindow.setWidth(600);
                    popupWindow.setHeight(400);
                    popupWindow.showAtLocation(popupView, Gravity.CENTER, 0, 0);

                    btnCamera.setOnClickListener(new View.OnClickListener() {
                        @RequiresApi(api = Build.VERSION_CODES.M)
                        @Override
                        public void onClick(View view) {
                            startCamera();
                            documentid = "2";
                            documentName = "documents";
                        }
                    });

                    btnGallery.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            selectImage();
                            documentid = "2";
                            documentName = "documents";
                        }
                    });
                    // when permission
                    // is granted
                    // create method

                }


            }
        });

        img_profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ContextCompat.checkSelfPermission(MyDocumentActivity1.this,
                        Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    // when permission is nor granted
                    // request permission
                    ActivityCompat.requestPermissions(MyDocumentActivity1.this
                            , new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);

                } else {

                    View popupView = LayoutInflater.from(MyDocumentActivity1.this).inflate(R.layout.popupcamera, null);
                    popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);


                    btnCamera = popupView.findViewById(R.id.camera);
                    btnGallery = popupView.findViewById(R.id.gallery);

                    btnCamera.setText("Camera");
                    btnGallery.setText("Gallery");

                    popupWindow.setFocusable(true);


                    popupWindow.setWidth(600);
                    popupWindow.setHeight(400);
                    popupWindow.showAtLocation(popupView, Gravity.CENTER, 0, 0);

                    btnCamera.setOnClickListener(new View.OnClickListener() {
                        @RequiresApi(api = Build.VERSION_CODES.M)
                        @Override
                        public void onClick(View view) {
                            startCamera();
                            documentid = "2727";
                            documentName = "reg_image";
                        }
                    });

                    btnGallery.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            selectImage();
                            documentid = "2727";
                            documentName = "reg_image";
                        }
                    });

                    // when permission
                    // is granted
                    // create method

                }

            }
        });


        img_drivinglic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (ContextCompat.checkSelfPermission(MyDocumentActivity1.this,
                        Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    // when permission is nor granted
                    // request permission
                    ActivityCompat.requestPermissions(MyDocumentActivity1.this
                            , new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);

                } else {

                    View popupView = LayoutInflater.from(MyDocumentActivity1.this).inflate(R.layout.popupcamera, null);
                    popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);


                    btnCamera = popupView.findViewById(R.id.camera);
                    btnGallery = popupView.findViewById(R.id.gallery);

                    btnCamera.setText("Camera");
                    btnGallery.setText("Gallery");

                    popupWindow.setFocusable(true);


                    popupWindow.setWidth(600);
                    popupWindow.setHeight(400);
                    popupWindow.showAtLocation(popupView, Gravity.CENTER, 0, 0);

                    btnCamera.setOnClickListener(new View.OnClickListener() {
                        @RequiresApi(api = Build.VERSION_CODES.M)
                        @Override
                        public void onClick(View view) {
                            startCamera();
                            documentid = "6";
                            documentName = "documents";
                        }
                    });

                    btnGallery.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            selectImage();
                            documentid = "6";
                            documentName = "documents";
                        }
                    });

                    // when permission
                    // is granted
                    // create method

                }


            }
        });
        getDocument();

    }

    private void getDocument() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                URL_DOC,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getString("success").contains("1"))
                                manageResponce(response);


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

    private void manageResponce(JSONObject response) {
        List<String> valueList = new ArrayList<>();
        List<String> imageTitleList = new ArrayList<>();

        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            Log.d("Responce", "Responce" + jsonArray);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
//                 String image1=jsonObject.getString("image");
//                 Log.d("loadimage123","loadimage123"+image1);
                valueList.add(jsonObject.getString("image"));
                imageTitleList.add(jsonObject.getString("title"));
                Log.d("Responce", "Responce" + jsonObject);


            }
            Glide.with(getApplicationContext()).load(valueList.get(0))
                    .thumbnail(0.5f)
                    .into(img_profile);
            Glide.with(getApplicationContext()).load(valueList.get(1))
                    .thumbnail(0.5f)
                    .into(img_signature);
            Glide.with(getApplicationContext()).load(valueList.get(2))
                    .thumbnail(0.5f)
                    .into(img_ageproof);

           /* Glide.with(getApplicationContext()).load(valueList.get(2))
                    .thumbnail(0.5f)
                    .into(img_Residential_proof);*/

//            Glide.with(getApplicationContext()).load(valueList.get(3))
//                    .thumbnail(0.5f)
//                    .into(img_Residential_proof);
//            Glide.with(getApplicationContext()).load(valueList.get(3))
//                    .thumbnail(0.5f)
//                    .into(img_drivinglic);

            Log.d("1", "1" + valueList.get(0));
            Log.d("2", "2" + valueList.get(1));
            Log.d("3", "3" + valueList.get(2));
//            Log.d("image4","image4"+valueList.get(3));
//            Log.d("5","5"+valueList.get(4));


            int index = valueList.indexOf(2);
            Log.d("Index0", "Index0" + index);
            Log.d("Profileimage", "Profileimage" + index);


        } catch (JSONException exception) {

        }


//        JSONObject object = response.optJSONObject("Data");


    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void uploadImage() {
        if (checkSelfPermission(Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.CAMERA},
                    MY_CAMERA_PERMISSION_CODE);
        } else {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(cameraIntent, CAMERA_REQUEST);

        }
    }


    private void SaveDocument() {
        showprogress();
        Log.d("DocumentId", "DocumentId=====" + documentid);
        Log.d("base64newafter", "base64newafter=====" + sImage);

        //String cleanImage="data:image/png;base64"+sImage;
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        hashMap.put("document_id", documentid);
        hashMap.put("registration_no", regId);
        hashMap.put("file_name", documentName);
        //  hashMap.put("imageString",sImage);
        hashMap.put("imageString", "data:image/jpeg;base64," + sImage);
        Log.d("user_id", "user_id=====" + userId);
        Log.d("document_id", "document_id=====" + documentid);
        Log.d("file_name", "file_name=====" + documentName);
        Log.d("imageString", "imageString=====" + sImage);
        JSONObject parameters = new JSONObject(hashMap);

        Log.d("PARAM", "PARAM" + parameters);


        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST,
                Contract.DocumentUpload,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getInt("success") == 1) {
                                Log.d("onResponseafter", "onResponseafter: " + response);
                                popupWindow.dismiss();
                                progress.dismiss();
                                getDocument();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            progress.dismiss();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //.i(TAG, "onErrorResponse: " + error);
                        progress.dismiss();
                    }
                });

        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);

    }


    private void selectImage() {
        // clear previous data

        // Initialize intent
        Intent intent = new Intent(Intent.ACTION_PICK);
        // set type
        intent.setType("image/*");
        // start activity result
        startActivityForResult(Intent.createChooser(intent, "Select Image"), SELECT_FILE);
        popupWindow.dismiss();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

     /*   //check condition
        if (requestCode == 100 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // when permission
            // is granted
            // call method
            selectImage();
        } else {
            // when permission is denied
            Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
        }*/
        selectImage();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        // check condition

        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == SELECT_FILE) {
                Uri uri = data.getData();
                // Initialize bitmap
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    // compress Bitmap
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    // Initialize byte array
                    byte[] bytes = stream.toByteArray();
                    // get base64 encoded string
                    sImage = Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP);
                    Log.d("simage", "simage" + sImage);


                    //  byte[] decodeimage=Base64.decode(bytes,Base64.DEFAULT);

                    if (documentName == "sign_img") {
                        img_signature.setImageURI(uri);
                    } else if (documentid == "1") {
                        img_ageproof.setImageURI(uri);
                    } else if (documentid == "6") {

                        img_drivinglic.setImageURI(uri);
                    } else if (documentid == "2") {
                        img_Residential_proof.setImageURI(uri);
                    } else if (documentName == "reg_image") {
                        img_profile.setImageURI(uri);
                    }

                    SaveDocument();


                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (requestCode == REQUEST_CAMERA) {
                Uri uri = data.getData();
                // Initialize bitmap

                Bitmap picture = (Bitmap) data.getExtras().get("data");//this is your bitmap image and now you can do whatever you want with this
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                // compress Bitmap
                picture.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                // Initialize byte array
                byte[] bytes = stream.toByteArray();
                // get base64 encoded string
                sImage = Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP);
                Log.d("simage", "simage" + sImage);


                //  byte[] decodeimage=Base64.decode(bytes,Base64.DEFAULT);

                if (documentName == "sign_img") {
                    img_signature.setImageBitmap(picture);
                } else if (documentid == "1") {
                    img_ageproof.setImageBitmap(picture);
                } else if (documentid == "6") {

                    img_drivinglic.setImageBitmap(picture);
                } else if (documentid == "2") {
                    img_Residential_proof.setImageBitmap(picture);
                }

                SaveDocument();


            }
        }


    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private void startCamera() {

        if (checkSelfPermission(Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.CAMERA},
                    REQUEST_CAMERA);
        } else {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(cameraIntent, REQUEST_CAMERA);
            //  startActivityForResult(Intent.createChooser(cameraIntent,"Select Image"),100);
            popupWindow.dismiss();

        }
    }


    private void popupageproof() {
        View popupView = LayoutInflater.from(MyDocumentActivity1.this).inflate(R.layout.popupcamera, null);
        popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);


        btnCamera = popupView.findViewById(R.id.camera);
        btnGallery = popupView.findViewById(R.id.gallery);

        btnCamera.setText("Camera");
        btnGallery.setText("Gallery");

        popupWindow.setFocusable(true);


        popupWindow.setWidth(600);
        popupWindow.setHeight(400);
        popupWindow.showAtLocation(popupView, Gravity.CENTER, 0, 0);

        btnCamera.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View view) {
                startCamera();
                documentid = "1";
                documentName = "documents";
            }
        });

        btnGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage();
                documentid = "1";
                documentName = "documents";
            }
        });


    }

    public void showprogress() {
        progress = new ProgressDialog(this);
        progress.setTitle("Uploading");
        progress.setMessage("Wait while Uploading...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        progress.show();
    }

}








    
