package com.worldplanetesolution.aadarshcabuser.activity.student;

import static com.worldplanetesolution.aadarshcabuser.utils.Contract.URL_DOC;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.hardware.Camera;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.worldplanetesolution.aadarshcabuser.ItemClickListener;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.DocumentAdapter;
import com.worldplanetesolution.aadarshcabuser.model.Document_ListModel;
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
import java.util.Locale;
import java.util.Map;
import androidx.core.content.FileProvider;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DocumentUploadActivity extends AppCompatActivity implements ItemClickListener {

    private SQLiteDataHelpers db;
    private String userId = "";
    private String regId = "";
    private String currentPhotoPath;

    private List<Document_ListModel> listModels;
    private String documentid = "";
    private String documentName = "";
    private PopupWindow popupWindow;
    private Button btnCamera, btnGallery;
    private final int REQUEST_CAMERA = 0, SELECT_FILE = 1;
    private String sImage = "";
    private ProgressDialog progress;

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_document_upload);

        recyclerView = findViewById(R.id.idCourseRV);
        GridLayoutManager layoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(layoutManager);
        listModels = new ArrayList<>();
        db = new SQLiteDataHelpers(getApplicationContext());

        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        SharedPreferences preferences = getApplicationContext().getSharedPreferences("registraioncode", Context.MODE_PRIVATE);
        regId = preferences.getString("REG_ID", regId);
        Log.d("regId", "regId" + regId);
        Log.d("UserId", userId);

        getDocument();

    }

    private void getDocument() {
        progress = new ProgressDialog(DocumentUploadActivity.this);
        progress.setMessage("Loading...");
        progress.show();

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
                        progress.dismiss();
                        try {
                            if (response.getString("success").contains("1")) {
                                manageResponse(response);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.i("TAG", "onErrorResponse: " + error);
                progress.dismiss();
            }
        });

        AppController.getInstance(getApplication()).addToRequest(jsonRequest);
    }

    private void manageResponse(JSONObject response) {
        listModels.clear();
        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            Log.d("Response", "Response" + jsonArray);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                Document_ListModel document_listModel = new Document_ListModel();
                document_listModel.setImage(jsonObject.getString("image"));
                document_listModel.setImg_name(jsonObject.getString("title"));
                document_listModel.setId(jsonObject.getString("document_id"));

                listModels.add(document_listModel);
            }

            DocumentAdapter documentAdapter = new DocumentAdapter(listModels, getApplicationContext(), DocumentUploadActivity.this);
            recyclerView.setAdapter(documentAdapter);

        } catch (JSONException exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public void onClick(View view, int position) {
        Log.d("TAG", "onClick: " + position);
        Log.d("TAG", "onClick: " + listModels.get(position).getImg_name());

        String imgNamePrefix = listModels.get(position).getImg_name().toString().trim().substring(0, 3).toLowerCase(Locale.ROOT);

        switch (imgNamePrefix) {
            case "pro":
                documentName = "reg_image";
                break;
            case "sig":
                documentName = "sign_img";
                break;
            default:
                documentName = "documents";
                break;
        }

        if (ContextCompat.checkSelfPermission(DocumentUploadActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(DocumentUploadActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 100);
        } else {
            showPopup(position);
        }
    }

    private void showPopup(int position) {
        View popupView = LayoutInflater.from(DocumentUploadActivity.this).inflate(R.layout.popupcamera, null);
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
                documentid = listModels.get(position).getId();
            }
        });

        btnGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage();
                documentid = listModels.get(position).getId();
            }
        });
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void startCamera() {
        if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA);
        } else {
            dispatchTakePictureIntent();
        }
    }


 /* private void dispatchTakePictureIntent() {
      Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
      if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
          File photoFile = null;
          try {
              photoFile = createImageFile();
          } catch (IOException ex) {
              ex.printStackTrace();
          }
          if (photoFile != null) {
              Uri photoURI = FileProvider.getUriForFile(this,
                      "com.worldplanetesolution.aadarshcabuser.provider",
                      photoFile);
              takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
              takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
              takePictureIntent.putExtra("android.intent.extras.CAMERA_FACING", Camera.CameraInfo.CAMERA_FACING_BACK);
              takePictureIntent.putExtra("android.intent.extras.LENS_FACING_BACK", CameraCharacteristics.LENS_FACING_BACK);
              takePictureIntent.putExtra("android.intent.extra.USE_BACK_CAMERA", true);

              startActivityForResult(takePictureIntent, REQUEST_CAMERA);
          }
      }
  }*/
 /*private void dispatchTakePictureIntent() {
     Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
     if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
         File photoFile = null;
         try {
             photoFile = createImageFile();
         } catch (IOException ex) {
             Log.e("Camera", "Error creating image file", ex);
         }
         if (photoFile != null) {
             Uri photoURI = FileProvider.getUriForFile(this,
                     "com.worldplanetesolution.aadarshcabuser.provider",
                     photoFile);
             takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
             takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
             takePictureIntent.putExtra("android.intent.extras.CAMERA_FACING", Camera.CameraInfo.CAMERA_FACING_BACK);

             Log.d("Camera", "Starting camera intent");
             startActivityForResult(takePictureIntent, REQUEST_CAMERA);
         } else {
             Log.e("Camera", "Photo file is null");
         }
     } else {
         Log.e("Camera", "No activity found to handle camera intent");
     }
 }*/
 @RequiresApi(api = Build.VERSION_CODES.M)
 private void dispatchTakePictureIntent() {
     Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
     String[] permissions = new String[]{Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE};
     if (ContextCompat.checkSelfPermission(this, permissions[0]) != PackageManager.PERMISSION_GRANTED ||
             ContextCompat.checkSelfPermission(this, permissions[1]) != PackageManager.PERMISSION_GRANTED) {
         ActivityCompat.requestPermissions(this, permissions, REQUEST_CAMERA);
     } else {
         File photoFile = null;
         try {
             photoFile = createImageFile();
         } catch (IOException ex) {
             Log.e("Camera", "Error creating image file", ex);
         }
         if (photoFile != null) {
             Uri photoURI = FileProvider.getUriForFile(this,
                     "com.worldplanetesolution.aadarshcabuser.provider",
                     photoFile);
             takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
             takePictureIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
             takePictureIntent.putExtra("android.intent.extras.CAMERA_FACING", Camera.CameraInfo.CAMERA_FACING_BACK);

             Log.d("Camera", "Starting camera intent");
             startActivityForResult(takePictureIntent, REQUEST_CAMERA);
         } else {
             Log.e("Camera", "Photo file is null");
         }
     }
 }



    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    private void selectImage() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(Intent.createChooser(intent, "Select Image"), SELECT_FILE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == SELECT_FILE && data != null) {
                handleSelectedImage(data.getData());
            } else if (requestCode == REQUEST_CAMERA) {
                handleCapturedImage();
            }
        }
    }

    private void handleSelectedImage(Uri uri) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
            encodeImage(bitmap);
            SaveDocument();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleCapturedImage() {
        File file = new File(currentPhotoPath);
        Uri uri = Uri.fromFile(file);
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
            encodeImage(bitmap);
            SaveDocument();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void encodeImage(Bitmap bitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        sImage = Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP);
        Log.d("sImage", "Encoded image: " + sImage);
    }

    private void SaveDocument() {
        Log.d("DocumentId", "DocumentId: " + documentid);
        Log.d("DocumentId", "Base64 Image: " + sImage);

        progress = new ProgressDialog(DocumentUploadActivity.this);
        progress.setMessage("Please Wait...");
        progress.setCancelable(false);
        progress.show();

        Map<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        hashMap.put("document_id", documentid);
        hashMap.put("registration_no", regId);
        hashMap.put("file_name", documentName);
        hashMap.put("imageString", "data:image/jpeg;base64," + sImage);

        JSONObject parameters = new JSONObject(hashMap);
        Log.d("PARAM", "PARAM: " + parameters);

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST,  Contract.DocumentUpload, parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getInt("success") == 1) {
                                Log.d("onResponse", "onResponse: " + response);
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
                        Log.i("TAG", "onErrorResponse: " + error);
                        progress.dismiss();
                    }
                });

        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);
    }
}
