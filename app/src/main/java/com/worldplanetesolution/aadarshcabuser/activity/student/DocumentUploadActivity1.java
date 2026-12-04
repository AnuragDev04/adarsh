package com.worldplanetesolution.aadarshcabuser.activity.student;

import static com.worldplanetesolution.aadarshcabuser.activity.student.MainActivity.TAG;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.Contract.FetchUserDocuments;
import static com.worldplanetesolution.aadarshcabuser.utils.Contract.UpdateProfileImage;
import static com.worldplanetesolution.aadarshcabuser.utils.ImageUtil.printLog;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.telephony.SmsManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.squareup.picasso.Picasso;
import com.worldplanetesolution.aadarshcabuser.BaseActivity;
import com.worldplanetesolution.aadarshcabuser.ItemClickListener;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.DocumentAdapter;
import com.worldplanetesolution.aadarshcabuser.model.Document_ListModel;
import com.worldplanetesolution.aadarshcabuser.model.ImageModel1;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.model.MediaModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.ImageUtil;
import com.worldplanetesolution.aadarshcabuser.utils.MultipartRequest;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyMultipartRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DocumentUploadActivity1 extends Activity {
    private PopupWindow popupWindow;
    private Button btnCamera, btnGallery;
    Bitmap bitmap;
    private LinkedHashMap<Integer, MediaModel> fileHashMap = new LinkedHashMap<>();
    private final static int PERMISSION_CAMERA1 = 8;
    private final static int PERMISSION_CAMERA2 = 9;
    private final static int PERMISSION_CAMERA3 = 10;
    private final static int PERMISSION_CAMERA4 = 11;
    private static final int REQUEST_CAMERA1 = 12;
    private static final int REQUEST_CAMERA2 = 13;
    private static final int REQUEST_CAMERA3 = 14;
    private static final int REQUEST_CAMERA4 = 15;
    private int currentPosition = 0;
    private Uri fileUri1, fileUri2, fileUri3, fileUri4;
    MediaModel mediaModel;

    ImageView imageViewID1, imageViewID3, imageViewID4, imageViewID2;
    private final static int GALLERY_REQUEST_CODE1 = 188;
    private final static int GALLERY_REQUEST_CODE2 = 189;
    private final static int GALLERY_REQUEST_CODE3 = 190;
    private final static int GALLERY_REQUEST_CODE4 = 191;
    private static final int PERMISSION_REQUEST_CODE1 = 22;
    private static final int PERMISSION_REQUEST_CODE2 = 23;
    private static final int PERMISSION_REQUEST_CODE3 = 24;
    private static final int PERMISSION_REQUEST_CODE4 = 25;
    public static final String CONSTANT_MEDIA_IMAGE = "picture";
    private SQLiteDataHelpers db;
    private String userId = "";
    private String regId = "";
    private List<Document_ListModel> listModels;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_document_upload1);

        ImageView imageView = (ImageView)findViewById(R.id. back);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DocumentUploadActivity1.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });


        listModels = new ArrayList<>();
        db = new SQLiteDataHelpers(getApplicationContext());

        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        Log.d("UserId", userId);


        mediaModel = new MediaModel();
        imageViewID1 = findViewById(R.id.imageUpload1);
        imageViewID2 = findViewById(R.id.imageUpload2);
        imageViewID3 = findViewById(R.id.imageUpload3);
        imageViewID4 = findViewById(R.id.imageUpload4);



        imageViewID1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPopup1(0);
            }
        });
        imageViewID2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPopup2(0);
            }
        });

        imageViewID3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPopup3(0);
                //Toast.makeText(DocumentUploadActivity1.this, "Api is Null", Toast.LENGTH_SHORT).show();
            }
        });

        imageViewID4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Toast.makeText(DocumentUploadActivity1.this, "Api is Null", Toast.LENGTH_SHORT).show();
                showPopup4(0);
            }
        });

        fetchImageData();
    }

    private void fetchImageData() {
        final JSONObject requestJson = new JSONObject();
        try {
            requestJson.put("user_id", userId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        String url = FetchUserDocuments;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, requestJson,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getString("success").equals("1") && response.getBoolean("status")) {

                                JSONObject data = response.getJSONObject("Data");

                                // Load profile image
                                String profileImage = data.getString("profile_image");
                                if (!TextUtils.isEmpty(profileImage)) {
                                    Glide.with(getApplicationContext())
                                            .load(profileImage)
                                            .into(imageViewID1);
                                }

                                // Load signature image
                                String signatureImage = data.getString("signatur_image");
                                if (!TextUtils.isEmpty(signatureImage)) {
                                    Glide.with(getApplicationContext())
                                            .load(signatureImage)
                                            .into(imageViewID2);
                                }

                                // Load address proof image (if not empty)
                                String addressProof = data.getString("add_img");
                                if (!TextUtils.isEmpty(addressProof)) {
                                    Glide.with(getApplicationContext())
                                            .load(addressProof)
                                            .into(imageViewID3);
                                }

                                // Load age proof image (if not empty)
                                String ageProof = data.getString("age_img");
                                if (!TextUtils.isEmpty(ageProof)) {
                                    Glide.with(getApplicationContext())
                                            .load(ageProof)
                                            .into(imageViewID4);
                                }

                            } else {
                                Toast.makeText(getApplicationContext(), "Failed to fetch data", Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "Error in parsing response", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error response
                        Toast.makeText(getApplicationContext(), "Error in network request", Toast.LENGTH_SHORT).show();
                    }
                });

        // Add the request to the Volley queue
        Volley.newRequestQueue(this).add(jsonObjectRequest);
    }


    private void showPopup1(int position) {
        View popupView = LayoutInflater.from(DocumentUploadActivity1.this).inflate(R.layout.popupcamera, null);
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
                checkPermissions1();
            }
        });

        btnGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkPermissionsGal1();
            }
        });
    }

    private void showPopup2(int position) {
        View popupView = LayoutInflater.from(DocumentUploadActivity1.this).inflate(R.layout.popupcamera, null);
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
                checkPermissions2();
            }
        });

        btnGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkPermissionsGal2();
            }
        });
    }

    private void showPopup3(int position) {
        View popupView = LayoutInflater.from(DocumentUploadActivity1.this).inflate(R.layout.popupcamera, null);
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
                checkPermissions3();
            }
        });

        btnGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkPermissionsGal3();
            }
        });
    }

    private void showPopup4(int position) {
        View popupView = LayoutInflater.from(DocumentUploadActivity1.this).inflate(R.layout.popupcamera, null);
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
                checkPermissions4();
            }
        });

        btnGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkPermissionsGal4();
            }
        });
    }


    private void checkPermissions1() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA1);
        } else {
            cameraIntent1();
        }
    }

    private void checkPermissions2() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA2);
        } else {
            cameraIntent2();
        }
    }

    private void checkPermissions3() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA3);
        } else {
            cameraIntent3();
        }
    }

    private void checkPermissions4() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA4);
        } else {
            cameraIntent4();
        }
    }

    private void cameraIntent1() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        fileUri1 = getOutputMediaFileUri();
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri1);
        startActivityForResult(intent, REQUEST_CAMERA1);
    }

    private void cameraIntent2() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        fileUri2 = getOutputMediaFileUri();
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri2);
        startActivityForResult(intent, REQUEST_CAMERA2);
    }

    private void cameraIntent3() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        fileUri3 = getOutputMediaFileUri();
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri3);
        startActivityForResult(intent, REQUEST_CAMERA3);
    }

    private void cameraIntent4() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        fileUri4 = getOutputMediaFileUri();
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri4);
        startActivityForResult(intent, REQUEST_CAMERA4);
    }


    private Uri getOutputMediaFileUri() {
        File mediaStorageDir = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "MyAppImages");
        if (!mediaStorageDir.exists()) {
            if (!mediaStorageDir.mkdirs()) {
                return null;
            }
        }
        File mediaFile = new File(mediaStorageDir, "IMG_" + System.currentTimeMillis() + ".jpg");
        return FileProvider.getUriForFile(this, getApplicationContext().getPackageName() + ".provider", mediaFile);
    }

    private void checkPermissionsGal1() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{
                        Manifest.permission.READ_MEDIA_IMAGES,
                        Manifest.permission.CAMERA
                }, PERMISSION_REQUEST_CODE1);
            } else {
                openGallery1();
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{
                        Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.CAMERA
                }, PERMISSION_REQUEST_CODE1);
            } else {
                openGallery1();
            }
        }
    }

    private void checkPermissionsGal2() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{
                        Manifest.permission.READ_MEDIA_IMAGES,
                        Manifest.permission.CAMERA
                }, PERMISSION_REQUEST_CODE2);
            } else {
                openGallery2();
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{
                        Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.CAMERA
                }, PERMISSION_REQUEST_CODE2);
            } else {
                openGallery2();
            }
        }
    }

    private void checkPermissionsGal3() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{
                        Manifest.permission.READ_MEDIA_IMAGES,
                        Manifest.permission.CAMERA
                }, PERMISSION_REQUEST_CODE3);
            } else {
                openGallery3();
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{
                        Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.CAMERA
                }, PERMISSION_REQUEST_CODE3);
            } else {
                openGallery3();
            }
        }
    }

    private void checkPermissionsGal4() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{
                        Manifest.permission.READ_MEDIA_IMAGES,
                        Manifest.permission.CAMERA
                }, PERMISSION_REQUEST_CODE4);
            } else {
                openGallery4();
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{
                        Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.CAMERA
                }, PERMISSION_REQUEST_CODE4);
            } else {
                openGallery4();
            }
        }
    }

    private void openGallery1() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, GALLERY_REQUEST_CODE1);
    }

    private void openGallery2() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, GALLERY_REQUEST_CODE2);
    }

    private void openGallery3() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, GALLERY_REQUEST_CODE3);
    }

    private void openGallery4() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, GALLERY_REQUEST_CODE4);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        
        // Handle gallery image selection
        if (resultCode == RESULT_OK && data != null) {
            if (requestCode == GALLERY_REQUEST_CODE1) {
                Uri uri = data.getData();
                if (uri != null) {
                    byte[] fileInByte = getFileBytesFromUri(uri);
                    if (fileInByte != null) {
                        mediaModel.setBytesFile(fileInByte);
                        mediaModel.setFileName(getFileNameFromUri(uri));
                        mediaModel.setMediaType("image/jpeg");

                        if (imageViewID1 != null) {
                            Bitmap bitmap = BitmapFactory.decodeByteArray(fileInByte, 0, fileInByte.length);
                            imageViewID1.setImageBitmap(bitmap);
                        }
                        imageUpload1();
                    } else {
                        Log.e(TAG, "File bytes are null");
                    }
                }
            } else if (requestCode == GALLERY_REQUEST_CODE2) {
                Uri uri = data.getData();
                if (uri != null) {
                    byte[] fileInByte = getFileBytesFromUri(uri);
                    if (fileInByte != null) {
                        mediaModel.setBytesFile(fileInByte);
                        mediaModel.setFileName(getFileNameFromUri(uri));
                        mediaModel.setMediaType("image/jpeg");

                        if (imageViewID2 != null) {
                            Bitmap bitmap = BitmapFactory.decodeByteArray(fileInByte, 0, fileInByte.length);
                            imageViewID2.setImageBitmap(bitmap);
                        }
                        imageUpload2();
                    } else {
                        Log.e(TAG, "File bytes are null");
                    }
                }
            } else if (requestCode == GALLERY_REQUEST_CODE3) {
                Uri uri = data.getData();
                if (uri != null) {
                    byte[] fileInByte = getFileBytesFromUri(uri);
                    if (fileInByte != null) {
                        mediaModel.setBytesFile(fileInByte);
                        mediaModel.setFileName(getFileNameFromUri(uri));
                        mediaModel.setMediaType("image/jpeg");

                        if (imageViewID3 != null) {
                            Bitmap bitmap = BitmapFactory.decodeByteArray(fileInByte, 0, fileInByte.length);
                            imageViewID3.setImageBitmap(bitmap);
                        }
                        imageUpload3();
                    } else {
                        Log.e(TAG, "File bytes are null");
                    }
                }
            } else if (requestCode == GALLERY_REQUEST_CODE4) {
                Uri uri = data.getData();
                if (uri != null) {
                    byte[] fileInByte = getFileBytesFromUri(uri);
                    if (fileInByte != null) {
                        mediaModel.setBytesFile(fileInByte);
                        mediaModel.setFileName(getFileNameFromUri(uri));
                        mediaModel.setMediaType("image/jpeg");

                        if (imageViewID4 != null) {
                            Bitmap bitmap = BitmapFactory.decodeByteArray(fileInByte, 0, fileInByte.length);
                            imageViewID4.setImageBitmap(bitmap);
                        }
                        imageUpload4();
                    } else {
                        Log.e(TAG, "File bytes are null");
                    }
                }
            }
        }
        
        // Handle camera image capture
        if (resultCode == RESULT_OK) {
            if (requestCode == REQUEST_CAMERA1) {
                onCaptureImageResult1();
            } else if (requestCode == REQUEST_CAMERA2) {
                onCaptureImageResult2();
            } else if (requestCode == REQUEST_CAMERA3) {
                onCaptureImageResult3();
            } else if (requestCode == REQUEST_CAMERA4) {
                onCaptureImageResult4();
            }
            
            // Check network and upload based on which camera was used
            if (MyApplication.getInstance().isConnectedToNetwork(this)) {
                if (requestCode == REQUEST_CAMERA1) {
                    imageUpload1();
                } else if (requestCode == REQUEST_CAMERA2) {
                    imageUpload2();
                } else if (requestCode == REQUEST_CAMERA3) {
                    imageUpload3();
                } else if (requestCode == REQUEST_CAMERA4) {
                    imageUpload4();
                }
            } else {
                Toast.makeText(this, "No Internet", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private byte[] getFileBytesFromUri(Uri uri) {
        try (InputStream inputStream = getContentResolver().openInputStream(uri);
             ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            if (inputStream == null) {
                return null;
            }
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                byteArrayOutputStream.write(buffer, 0, bytesRead);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            Log.e(TAG, "Error reading file bytes", e);
            return null;
        }
    }

    private byte[] getFileBytes(File file) {
        FileInputStream fileInputStream = null;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                byteArrayOutputStream.write(buffer, 0, bytesRead);
            }

            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } finally {
            try {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private String getRealPathFromURI(Uri uri) {
        if (uri == null) return null;
        String filePath = null;
        if (ContentResolver.SCHEME_CONTENT.equals(uri.getScheme())) {
            Cursor cursor = null;
            try {
                cursor = getContentResolver().query(uri, new String[]{MediaStore.Images.Media.DATA}, null, null, null);
                if (cursor != null && cursor.moveToFirst()) {
                    int idx = cursor.getColumnIndex(MediaStore.Images.Media.DATA);
                    if (idx != -1) {
                        filePath = cursor.getString(idx);
                    }
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        } else if (ContentResolver.SCHEME_FILE.equals(uri.getScheme())) {
            filePath = uri.getPath();
        }

        return filePath;
    }

    private String getFileNameFromUri(Uri uri) {
        String fileName = null;
        if (ContentResolver.SCHEME_CONTENT.equals(uri.getScheme())) {
            try (Cursor cursor = getContentResolver().query(uri, new String[]{MediaStore.Images.Media.DISPLAY_NAME}, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    int idx = cursor.getColumnIndex(MediaStore.Images.Media.DISPLAY_NAME);
                    if (idx != -1) {
                        fileName = cursor.getString(idx);
                    }
                }
            }
        } else if (ContentResolver.SCHEME_FILE.equals(uri.getScheme())) {
            fileName = uri.getPath();
        }
        return fileName;
    }

    private void onCaptureImageResult1() {
        try {
            if (fileUri1 == null) {
                Toast.makeText(this, "Error capturing image, URI is null", Toast.LENGTH_SHORT).show();
                return;
            }
            String filePath = getRealPathFromURI(fileUri1);
            File file = (filePath != null) ? new File(filePath) : null;

            byte[] fileInByte;
            if (file == null || !file.exists()) {
                fileInByte = getFileBytesFromUri(fileUri1);
                if (fileInByte == null) {
                    Toast.makeText(this, "Error reading image file from URI", Toast.LENGTH_SHORT).show();
                    return;
                }
            } else {
                fileInByte = getFileBytes(file);
                if (fileInByte == null) {
                    Toast.makeText(this, "Error reading image file from file path", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            mediaModel = getUpdatedMedia(System.currentTimeMillis() + ".jpg", fileInByte);
            if (mediaModel != null) {
                imageViewID1.setImageBitmap(BitmapFactory.decodeByteArray(fileInByte, 0, fileInByte.length));
                mediaModel.setMediaType(CONSTANT_MEDIA_IMAGE);
                fileHashMap.put(currentPosition, mediaModel);
                printLog("Image Capture: " + mediaModel);
            } else {
                Toast.makeText(this, "Error updating media model", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "An error occurred: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void onCaptureImageResult2() {
        try {
            if (fileUri2 == null) {
                Toast.makeText(this, "Error capturing image, URI is null", Toast.LENGTH_SHORT).show();
                return;
            }
            String filePath = getRealPathFromURI(fileUri2);
            File file = (filePath != null) ? new File(filePath) : null;

            byte[] fileInByte;
            if (file == null || !file.exists()) {
                fileInByte = getFileBytesFromUri(fileUri2);
                if (fileInByte == null) {
                    Toast.makeText(this, "Error reading image file from URI", Toast.LENGTH_SHORT).show();
                    return;
                }
            } else {
                fileInByte = getFileBytes(file);
                if (fileInByte == null) {
                    Toast.makeText(this, "Error reading image file from file path", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            mediaModel = getUpdatedMedia(System.currentTimeMillis() + ".jpg", fileInByte);
            if (mediaModel != null) {
                imageViewID2.setImageBitmap(BitmapFactory.decodeByteArray(fileInByte, 0, fileInByte.length));
                mediaModel.setMediaType(CONSTANT_MEDIA_IMAGE);
                fileHashMap.put(currentPosition, mediaModel);
                printLog("Image Capture: " + mediaModel);
            } else {
                Toast.makeText(this, "Error updating media model", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "An error occurred: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void onCaptureImageResult3() {
        try {
            if (fileUri3 == null) {
                Toast.makeText(this, "Error capturing image, URI is null", Toast.LENGTH_SHORT).show();
                return;
            }
            String filePath = getRealPathFromURI(fileUri3);
            File file = (filePath != null) ? new File(filePath) : null;

            byte[] fileInByte;
            if (file == null || !file.exists()) {
                fileInByte = getFileBytesFromUri(fileUri3);
                if (fileInByte == null) {
                    Toast.makeText(this, "Error reading image file from URI", Toast.LENGTH_SHORT).show();
                    return;
                }
            } else {
                fileInByte = getFileBytes(file);
                if (fileInByte == null) {
                    Toast.makeText(this, "Error reading image file from file path", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            mediaModel = getUpdatedMedia(System.currentTimeMillis() + ".jpg", fileInByte);
            if (mediaModel != null) {
                imageViewID3.setImageBitmap(BitmapFactory.decodeByteArray(fileInByte, 0, fileInByte.length));
                mediaModel.setMediaType(CONSTANT_MEDIA_IMAGE);
                fileHashMap.put(currentPosition, mediaModel);
                printLog("Image Capture: " + mediaModel);
            } else {
                Toast.makeText(this, "Error updating media model", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "An error occurred: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void onCaptureImageResult4() {
        try {
            if (fileUri4 == null) {
                Toast.makeText(this, "Error capturing image, URI is null", Toast.LENGTH_SHORT).show();
                return;
            }
            String filePath = getRealPathFromURI(fileUri4);
            File file = (filePath != null) ? new File(filePath) : null;

            byte[] fileInByte;
            if (file == null || !file.exists()) {
                fileInByte = getFileBytesFromUri(fileUri4);
                if (fileInByte == null) {
                    Toast.makeText(this, "Error reading image file from URI", Toast.LENGTH_SHORT).show();
                    return;
                }
            } else {
                fileInByte = getFileBytes(file);
                if (fileInByte == null) {
                    Toast.makeText(this, "Error reading image file from file path", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            mediaModel = getUpdatedMedia(System.currentTimeMillis() + ".jpg", fileInByte);
            if (mediaModel != null) {
                imageViewID4.setImageBitmap(BitmapFactory.decodeByteArray(fileInByte, 0, fileInByte.length));
                mediaModel.setMediaType(CONSTANT_MEDIA_IMAGE);
                fileHashMap.put(currentPosition, mediaModel);
                printLog("Image Capture: " + mediaModel);
            } else {
                Toast.makeText(this, "Error updating media model", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "An error occurred: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void imageUpload1() {
        if (mediaModel == null || mediaModel.getBytesFile() == null) {
            Log.e("DocumentUploadActivity1", "MediaModel or file bytes are null");
            return;
        }

        printLog("upload start");
        HashMap<String, String> params = new HashMap<>();
        params.put("user_id", userId);

        Map<String, VolleyMultipartRequest.DataPart> paramDataPart = new HashMap<>();
        paramDataPart.put("reg_image", new VolleyMultipartRequest.DataPart(".jpg", mediaModel.getBytesFile(), "image1/jpg"));
        MultipartRequest multipartRequest = new MultipartRequest(this);
        multipartRequest.postDataMultipartSecure(UpdateProfileImage, params, paramDataPart, new VolleyCallback() {
            @Override
            public void onSuccess(JSONObject response) {
                ImageModel1 imageModel = new Gson().fromJson(response.toString(), ImageModel1.class);
                if (imageModel != null) {
                    if (imageModel.getSuccess() == 1) {
                        Toast.makeText(DocumentUploadActivity1.this, "Profile Image Saved", Toast.LENGTH_SHORT).show();
                        // Don't fetch all images, just update imageUpload1
                        String profileImage = mediaModel.getFileName();
                        if (imageViewID1 != null) {
                            Glide.with(getApplicationContext())
                                    .load(profileImage)
                                    .into(imageViewID1);
                        }
                        popupWindow.dismiss();
                        fetchImageData();
                    }
                }
            }

            @Override
            public void onError(VolleyError error) {
                Log.e("DocumentUploadActivity1", "Error uploading image", error);
            }
        });
    }

    private void imageUpload2() {
        if (mediaModel == null || mediaModel.getBytesFile() == null) {
            Log.e("DocumentUploadActivity1", "MediaModel or file bytes are null");
            return;
        }

        printLog("upload start");
        HashMap<String, String> params = new HashMap<>();
        params.put("user_id", userId);

        Map<String, VolleyMultipartRequest.DataPart> paramDataPart = new HashMap<>();
        paramDataPart.put("sign_img", new VolleyMultipartRequest.DataPart(".jpg", mediaModel.getBytesFile(), "image2/jpg"));
        MultipartRequest multipartRequest = new MultipartRequest(this);
        multipartRequest.postDataMultipartSecure(UpdateProfileImage, params, paramDataPart, new VolleyCallback() {
            @Override
            public void onSuccess(JSONObject response) {
                ImageModel1 imageModel = new Gson().fromJson(response.toString(), ImageModel1.class);
                if (imageModel != null) {
                    if (imageModel.getSuccess() == 1) {
                        Toast.makeText(DocumentUploadActivity1.this, "Signature Saved", Toast.LENGTH_SHORT).show();
                        // Don't fetch all images, just update imageUpload2
                        String signatureImage = mediaModel.getFileName();
                        if (imageViewID2 != null) {
                            Glide.with(getApplicationContext())
                                    .load(signatureImage)
                                    .into(imageViewID2);
                        }
                        popupWindow.dismiss();
                        fetchImageData();
                    }
                }
            }

            @Override
            public void onError(VolleyError error) {
                Log.e("DocumentUploadActivity1", "Error uploading image", error);
            }
        });
    }

    private void imageUpload3() {
        if (mediaModel == null || mediaModel.getBytesFile() == null) {
            Log.e("DocumentUploadActivity1", "MediaModel or file bytes are null");
            return;
        }

        printLog("upload start");
        HashMap<String, String> params = new HashMap<>();
        params.put("user_id", userId);

        Map<String, VolleyMultipartRequest.DataPart> paramDataPart = new HashMap<>();
        paramDataPart.put("add_img", new VolleyMultipartRequest.DataPart(".jpg", mediaModel.getBytesFile(), "image3/jpg"));
        MultipartRequest multipartRequest = new MultipartRequest(this);
        multipartRequest.postDataMultipartSecure(UpdateProfileImage, params, paramDataPart, new VolleyCallback() {
            @Override
            public void onSuccess(JSONObject response) {
                ImageModel1 imageModel = new Gson().fromJson(response.toString(), ImageModel1.class);
                if (imageModel != null) {
                    if (imageModel.getSuccess() == 1) {
                        Toast.makeText(DocumentUploadActivity1.this, "Address Proof Saved", Toast.LENGTH_SHORT).show();
                        // Don't fetch all images, just update imageUpload3
                        String addressProof = mediaModel.getFileName();
                        if (imageViewID3 != null) {
                            Glide.with(getApplicationContext())
                                    .load(addressProof)
                                    .into(imageViewID3);
                        }
                        popupWindow.dismiss();
                        fetchImageData();
                    }
                }
            }

            @Override
            public void onError(VolleyError error) {
                Log.e("DocumentUploadActivity1", "Error uploading image", error);
            }
        });
    }

    private void imageUpload4() {
        if (mediaModel == null || mediaModel.getBytesFile() == null) {
            Log.e("DocumentUploadActivity1", "MediaModel or file bytes are null");
            return;
        }

        printLog("upload start");
        HashMap<String, String> params = new HashMap<>();
        params.put("user_id", userId);

        Map<String, VolleyMultipartRequest.DataPart> paramDataPart = new HashMap<>();
        paramDataPart.put("age_img", new VolleyMultipartRequest.DataPart(".jpg", mediaModel.getBytesFile(), "image4/jpg"));
        MultipartRequest multipartRequest = new MultipartRequest(this);
        multipartRequest.postDataMultipartSecure(UpdateProfileImage, params, paramDataPart, new VolleyCallback() {
            @Override
            public void onSuccess(JSONObject response) {
                ImageModel1 imageModel = new Gson().fromJson(response.toString(), ImageModel1.class);
                if (imageModel != null) {
                    if (imageModel.getSuccess() == 1) {
                        Toast.makeText(DocumentUploadActivity1.this, "Age Proof Saved", Toast.LENGTH_SHORT).show();
                        // Don't fetch all images, just update imageUpload4
                        String ageProof = mediaModel.getFileName();
                        if (imageViewID4 != null) {
                            Glide.with(getApplicationContext())
                                    .load(ageProof)
                                    .into(imageViewID4);
                        }
                        popupWindow.dismiss();
                        fetchImageData();
                    }
                }
            }

            @Override
            public void onError(VolleyError error) {
                Log.e("DocumentUploadActivity1", "Error uploading image", error);
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openGallery1();
            } else {
                Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
        if (requestCode == PERMISSION_REQUEST_CODE2) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openGallery2();
            } else {
                Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
        if (requestCode == PERMISSION_REQUEST_CODE3) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openGallery3();
            } else {
                Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
        if (requestCode == PERMISSION_REQUEST_CODE4) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openGallery4();
            } else {
                Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }

        if (requestCode == PERMISSION_CAMERA1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                cameraIntent1(); // Launch camera if permission granted
            } else {
                if (!ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CAMERA)) {
                    Toast.makeText(this, "Camera Permission Denied", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Camera permission is required to use this feature", Toast.LENGTH_SHORT).show();
                }
            }
        }
        if (requestCode == PERMISSION_CAMERA2) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                cameraIntent2(); // Launch camera if permission granted
            } else {
                if (!ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CAMERA)) {
                    Toast.makeText(this, "Camera Permission Denied", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Camera permission is required to use this feature", Toast.LENGTH_SHORT).show();
                }
            }
        }
        if (requestCode == PERMISSION_CAMERA3) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                cameraIntent3(); // Launch camera if permission granted
            } else {
                if (!ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CAMERA)) {
                    Toast.makeText(this, "Camera Permission Denied", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Camera permission is required to use this feature", Toast.LENGTH_SHORT).show();
                }
            }
        }
        if (requestCode == PERMISSION_CAMERA4) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                cameraIntent4(); // Launch camera if permission granted
            } else {
                if (!ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CAMERA)) {
                    Toast.makeText(this, "Camera Permission Denied", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Camera permission is required to use this feature", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }

    private MediaModel getUpdatedMedia(String name, byte[] bytes) {
        mediaModel.setFileName(name);
        mediaModel.setBytesFile(bytes);
        return mediaModel;
    }


}