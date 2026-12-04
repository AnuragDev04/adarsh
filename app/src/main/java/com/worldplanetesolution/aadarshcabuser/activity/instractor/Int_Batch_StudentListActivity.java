package com.worldplanetesolution.aadarshcabuser.activity.instractor;

import android.app.ProgressDialog;
import android.graphics.Color;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.maps.model.LatLng;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.instructor.StudentListBatchesAdapter;
import com.worldplanetesolution.aadarshcabuser.helper.Preferance;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.BatchesStudentListModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Int_Batch_StudentListActivity extends AppCompatActivity {

    AppCompatImageView images;
    private RecyclerView recyclerView;
    private StudentListBatchesAdapter adapter;

    String vehical_id;

    ArrayList<BatchesStudentListModel> listBatches = new ArrayList<>();

    String userId = "";
    String batch_id = "";
    SQLiteDataHelpers db;

    double start_lat = 0.0;
    double start_long = 0.0;

    int i1 = 0;
    double dist_value = 0.0;
    ProgressDialog progressDialog = null;

    ArrayList<BatchesStudentListModel> listModels = new ArrayList<>();

    String stringLatitude = "";
        String    stringLongitude = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_int_batch_student_list);
        Bundle bundle = getIntent().getExtras();
        batch_id = bundle.getString("batch");

        vehical_id = bundle.getString("vehical_id");
        images = findViewById(R.id.images);
        images.setColorFilter(Color.argb(255, 255, 255, 255));
        images.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        db = new SQLiteDataHelpers(getApplicationContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");
//        getAuthToken();

        studentList(userId, batch_id);
        Log.d("TAG", "onCreate: batch_id "+batch_id);
        Log.d("TAG", "onCreate: instructor_id "+userId);

    }

    public String studentList(String instructor_id, String batch_id) {

        progressDialog = new ProgressDialog(Int_Batch_StudentListActivity.this);
        progressDialog.setMessage("Please wait....");
        progressDialog.show();

        Log.d("TAG", "studentList: instructor_id "+instructor_id);
        Log.d("TAG", "studentList: batch_id "+batch_id);
        Map<String, String> params = new HashMap<>();
        params.put("instructor_id", instructor_id);
        params.put("batch_id", batch_id);

        Log.d("TAG", "studentList: Milind "+params);
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.BASE_URL + Contract.STUDENT_lIST,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("TAG", "onResponse: "+response);
                        recyclerView = (RecyclerView) findViewById(R.id.recyclerView);


                        ManageData(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        studentList(userId, batch_id);
                        progressDialog.dismiss();
                        Toast.makeText(getApplicationContext(),"Student List "+error.getMessage(),Toast.LENGTH_SHORT).show();
                    }
                }
        );
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
        return "Done";
    }

    private void ManageData(JSONObject response) {
        listBatches.clear();
        try {
            Log.i("TAG", "ManageData: " + response);

            //{"success":0,"Data":"Data not found!"}

            String results = response.getString("success");
            if (results.equals("1")) {
                JSONArray jsonArray = response.getJSONArray("Data");

                for (int i = 0; i < jsonArray.length(); i++) {


                    if (jsonArray.length() != 0) {

                        JSONObject object = jsonArray.getJSONObject(i);
                        BatchesStudentListModel optionModel = new BatchesStudentListModel(
                                object.getString("user_id"),
                                object.getString("student_name"),
                                object.getString("student_image"),
                                object.getString("pick_location"),
                                object.getString("mobile_no"),
                                object.getString("course_name"),
                                object.getString("course_day"),
                                object.getString("attended_classes"),
                                object.getString("bal_amt"),
                                vehical_id,
                                object.getString("lat"),
                                object.getString("long"),
                                0

                        );
                        listBatches.add(optionModel);
                    }

                }

                recyclerView.setHasFixedSize(true);
                RecyclerView.LayoutManager manager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
                recyclerView.setLayoutManager(manager);
                adapter = new StudentListBatchesAdapter(getApplicationContext(), listModels);
                recyclerView.setAdapter(adapter);
            }else {

                Toast.makeText(getApplicationContext(),response.getString("Data"),Toast.LENGTH_LONG).show();


            }
            progressDialog.dismiss();

        } catch (JSONException e) {
            e.printStackTrace();
        }
        listdisc();

//        adapter = new StudentListBatchesAdapter(getApplicationContext(), listBatches);
//        recyclerView.setAdapter(adapter);
    }

    public void listdisc()  {
        Log.d("TAG", "listdisc: ");
        if (listBatches.size() != i1) {
            LatlngCalc(listBatches.get(i1).getLat(),listBatches.get(i1).getLongs(),i1);
        }else{
            Collections.sort(listModels, new Comparator<BatchesStudentListModel>() {
                @Override
                public int compare(BatchesStudentListModel batchesStudentListModel, BatchesStudentListModel t1) {
                    double a1 = batchesStudentListModel.getDistance();
                    double a2 = t1.getDistance();
                    return Double.valueOf(a1).compareTo(Double.valueOf(a2));
                }
            });
            progressDialog.dismiss();
            progressDialog.dismiss();
            recyclerView.setHasFixedSize(true);
            RecyclerView.LayoutManager manager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
            recyclerView.setLayoutManager(manager);
            adapter = new StudentListBatchesAdapter(getApplicationContext(), listModels);
            recyclerView.setAdapter(adapter);

        }
    }


    private void LatlngCalc(String end_lat1,String end_longs1,int position)  {
        Log.d("TAG", "LatlngCalc: "+end_lat1+"   ,   "+position);
        if (!(end_lat1.equals("0"))) {
            dist_value = 0.0;
            RequestQueue requestQueue = Volley.newRequestQueue(getApplicationContext());
            String url = "https://maps.googleapis.com/maps/api/distancematrix/json?origins=" + stringLatitude + "," + stringLongitude + "&destinations=" + end_lat1 + "," + end_longs1 + "&mode=driving&" +
                    "language=en-EN&sensor=false&key=AIzaSyCa_pdM3D1rHhsMtnyhtRA5UCziJ_NFGaU";

            Log.d("TAG", "LatlngCalc: url == " + url);
            StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    // Log.d("res","reponse = "+response);
                    try {
                        JSONObject object = new JSONObject(response);
                        JSONArray row = object.getJSONArray("rows");
                        Log.d("Row", " Rows = " + row);
                        JSONObject element = row.getJSONObject(0);
                        Log.d("Elemtnts ", " Elements = " + element);
                        JSONArray ele = element.getJSONArray("elements");
                        Log.d("Elemtnts ", " Elements  jkfjskjf = " + ele);
                        JSONObject dist = ele.getJSONObject(0);
                        JSONObject dur = ele.getJSONObject(0);
                        Log.d("Distance ", " Distance = " + dist);

//                           JSONArray distArray = dist.getJSONArray("distance");
//                            Log.d("Distance "," Distance Array = "+dur);
                        JSONObject ditObject = dist.getJSONObject("distance");
                        JSONObject durObject = dur.getJSONObject("duration");

                        Log.d("TAG", "DISTANCE  : " + ditObject.getString("text").split(" ")[0]);
                        if (ditObject.getString("text").split(" ")[1].equals("m")) {
                            double value = Double.parseDouble(ditObject.getString("text").toString().split(" ")[0]) / 1000;
                            dist_value = dist_value + value;
                            Log.d("TAG", "value meter " + value);
                        } else {
                            Log.d("TAG", "value meter " + Double.parseDouble(ditObject.getString("text").toString().split(" ")[0]));
                            dist_value = dist_value + Double.parseDouble(ditObject.getString("text").toString().split(" ")[0]);
                        }
                        NumberFormat formatter = new DecimalFormat("#0.000");
//                        skilometer.setText("" + formatter.format(dist_value) + " KM");


                        Log.d("TAG ", " Distance Array = " + dist_value);

                        String kilo = "" + formatter.format(dist_value);
                        BatchesStudentListModel optionModel = new BatchesStudentListModel(
                                listBatches.get(position).getUser_id(),
                                listBatches.get(position).getStudent_name(),
                                listBatches.get(position).getStudent_image(),
                                listBatches.get(position).getPick_location(),
                                listBatches.get(position).getMobile_no(),
                                listBatches.get(position).getViewcourseName(),
                                listBatches.get(position).getViewcourseDay(),
                                listBatches.get(position).getViewattendedClass(),
                                listBatches.get(position).getViewbal_amt(),
                                vehical_id,
                                listBatches.get(position).getLat(),
                                listBatches.get(position).getLongs(),
                                Double.parseDouble(kilo)

                        );
                        listModels.add(optionModel);

                        if (!(listBatches.size() == i1)) {
                            i1++;
                            listdisc();

                        } else {
//                            ArrayList<employeeob> emp=new ArrayList<>();
//                            emp.add(new employeeob(1,14,"h","t"));
//                            emp.add(new employeeob(5,36,"f","k"));
//                            emp.add(new employeeob(2,16,"d","e"));
//                            emp.add(new employeeob(4,14,"g","t"));
//                            emp.add(new employeeob(3,24,"m","r"));
//                            System.out.println(emp);


//                            Collections.sort(emp,new Comparator<employeeob>() {
//
//                                @Override
//                                public int compare(employeeob o1, employeeob o2) {
//                                    // TODO Auto-generated method stub
//                                    int a1=o1.getAge();
//                                    int a2=o2.getAge();
//                                    return Integer.valueOf(a1).compareTo(a2);
//                                }
//                            });

                        }

//                        if (dist_value >= 5) {
//
//                            getSound(1);
//
//                        } else {
//                            getSound(0);
//                        }

//                    Log.d("dur "," dur Array = "+durObject);
//                            tv_distance.setText("Distance :: "+ditObject.getString("text"));
//                            tv_time.setText("Time :: "+durObject.getString("text"));
                        //  Log.d("TAG","Dts = "+distArray);

//                            JSONObject row =object.getJSONObject("rows");
//                            JSONArray elem = row.getJSONArray("elements");
//                            Log.d("TAG","Elements = "+elem);
//                            JSONObject element = row.getJSONObject("");
//                            JSONObject distance = element.getJSONObject("distance");
//                            String distances = distance.getString("text");
//                            Log.d("TAG"," Distance = "+distances);
//                        start_lat = end_lat1;
//                        start_long = end_longs1;
                    } catch (JSONException e) {
                        e.printStackTrace();
                    } catch (NullPointerException e) {
                        e.printStackTrace();
                    }
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    progressDialog.dismiss();
                    Toast.makeText(getApplicationContext(), "Student Lat Error " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
            stringRequest.setRetryPolicy(new DefaultRetryPolicy(5000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            requestQueue.add(stringRequest);
        }else{
                i1++;
                listdisc();

            BatchesStudentListModel optionModel = new BatchesStudentListModel(
                    listBatches.get(position).getUser_id(),
                    listBatches.get(position).getStudent_name(),
                    listBatches.get(position).getStudent_image(),
                    listBatches.get(position).getPick_location(),
                    listBatches.get(position).getMobile_no(),
                    listBatches.get(position).getViewcourseName(),
                    listBatches.get(position).getViewcourseDay(),
                    listBatches.get(position).getViewattendedClass(),
                    listBatches.get(position).getViewbal_amt(),
                    vehical_id,
                    listBatches.get(position).getLat(),
                    listBatches.get(position).getLongs(),
                    0

            );
            listModels.add(optionModel);
        }


//        RequestQueue queue = Volley.newRequestQueue(MapsActivity.this);
//        String url = "https://maps.googleapis.com/maps/api/distancematrix/" +
//                "json?origins=" + locationJsonObject.getString("origin") + "&destinations=" + locationJsonObject.getString("destination") + "&mode=driving&" +
//                "language=en-EN&sensor=false&key=AIzaSyCPxsMbWlNJvbssD_24Q0NBgt47LdgJwRQ";
//
//        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
//                new Response.Listener<String>() {
//                    @Override
//                    public void onResponse(String response) {
//                        // Log.d("res","reponse = "+response);
//                        try {
//                            JSONObject object = new JSONObject(response);
//                            JSONArray row = object.getJSONArray("rows");
//                            Log.d("Row"," Rows = "+row);
//                            JSONObject element = row.getJSONObject(0);
//                            Log.d("Elemtnts "," Elements = "+element);
//                            JSONArray ele = element.getJSONArray("elements");
//                            Log.d("Elemtnts "," Elements  jkfjskjf = "+ele);
//                            JSONObject dist = ele.getJSONObject(0);
//                            JSONObject dur = ele.getJSONObject(0);
//                            Log.d("Distance "," Distance = "+dist);
//
////                           JSONArray distArray = dist.getJSONArray("distance");
////                            Log.d("Distance "," Distance Array = "+dur);
//                            JSONObject ditObject = dist.getJSONObject("distance");
//                            JSONObject durObject = dur.getJSONObject("duration");
//                            Log.d("Distance "," Distance Array = "+ditObject);
//                            Log.d("dur "," dur Array = "+durObject);
////                            tv_distance.setText("Distance :: "+ditObject.getString("text"));
////                            tv_time.setText("Time :: "+durObject.getString("text"));
//                            //  Log.d("TAG","Dts = "+distArray);
//
////                            JSONObject row =object.getJSONObject("rows");
////                            JSONArray elem = row.getJSONArray("elements");
////                            Log.d("TAG","Elements = "+elem);
////                            JSONObject element = row.getJSONObject("");
////                            JSONObject distance = element.getJSONObject("distance");
////                            String distances = distance.getString("text");
////                            Log.d("TAG"," Distance = "+distances);
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }catch (NullPointerException e){
//                            e.printStackTrace();
//                        }
//                        /* mTextView.setText("Response is: " + response.substring(0, 500));*/
//                    }
//                }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                // mTextView.setText("That didn't work!");
//            }
//        });
        }


    public void getAuthToken() {
        progressDialog = new ProgressDialog(Int_Batch_StudentListActivity.this);
        progressDialog.setMessage("Please Wait...");
        progressDialog.setCancelable(false);
        progressDialog.show();
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());


//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Tracking_Api_token_auth,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            Log.d("TAG", "onResponse: Student List  Autontication= "+response.toString());
//                            dialog.dismiss();
                            JSONObject obj = new JSONObject(response);
                            if (obj.getBoolean("status") == true) {
                                JSONObject jsonObject = obj.getJSONObject("entity");
//                                token=jsonObject.getString("tocken").toString();
//                                Auth = jsonObject.getString("authenticationkey").toString();
                                Preferance.setStringValue(getApplicationContext(), "token", jsonObject.getString("tocken"));
                                Preferance.setStringValue(getApplicationContext(), "authenticationkey", jsonObject.getString("authenticationkey"));
                                Log.d("TAG", "onResponse: Token = " + jsonObject.getString("tocken"));
                                Log.d("TAG", "onResponse: Auth = " + jsonObject.getString("authenticationkey"));
//                                Toast.makeText(getApplicationContext(), "Login Successfully", Toast.LENGTH_SHORT).show();
//                                if(value == 0) {
//                                    value = 1;

                                getData1();

                            } else {
                                progressDialog.dismiss();
                                getAuthToken();

//                                Toast.makeText(getApplicationContext(), "Invalid Username  or Password", Toast.LENGTH_SHORT).show();
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
//                dialog.dismiss();

                String errorMessage = "";
                if (error instanceof NetworkError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof ServerError) {

                    errorMessage = "The server could not be found. Please try again after some time!!";
                } else if (error instanceof AuthFailureError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof ParseError) {
                    errorMessage = "Parsing error! Please try again after some time!!";
                } else if (error instanceof NoConnectionError) {
                    errorMessage = "Cannot connect to Internet...Please check your connection!";
                } else if (error instanceof TimeoutError) {
                    errorMessage = "Connection TimeOut! Please check your internet connection.";
                }
//                Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("username", Contract.username);
                params.put("password", Contract.password);
                return params;
            }
        };
        queue.add(stringRequest);
    }

    public void getData1() {

        try {
            RequestQueue queue = Volley.newRequestQueue(getApplicationContext());


//        Map<String, String> params = new HashMap<>();
//        params.put("username",username);
//        params.put("password", password);
//        final String mRequestBody = new JSONObject(params).toString();

            StringRequest stringRequest = new StringRequest(Request.Method.POST, Contract.Tracking_Api_getvehicledatawithdeviceid_new,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            try {
//                            dialog.dismiss();
                                Log.d("TAG", "onResponse: Student List  List Lat & Longs = "+response.toString());
                                JSONObject obj = new JSONObject(response);
                                if (obj.getBoolean("status") == true) {
                                    JSONObject jsonObject = obj.getJSONObject("entity");
                                    JSONArray jsonArray = jsonObject.getJSONArray("details");
                                    JSONObject jsonObject1 = jsonArray.getJSONObject(0);
                                    Log.d("TAG", "onResponse: lat = " + jsonObject1.getString("param6"));
                                    Log.d("TAG", "onResponse: long = " + jsonObject1.getString("param7"));
//
                                    Log.d("TAG", "onResponse: milind 111 " + response);
                                     stringLatitude = jsonObject1.getString("param6");
                                     stringLongitude = jsonObject1.getString("param7");


//                                    lat = Double.parseDouble(jsonObject1.getString("param6"));
//                                    longs = Double.parseDouble(jsonObject1.getString("param7"));   //8788874168
//                                    LatLng latLng1 = new LatLng(lat, longs);
//                                    Location targetLocation1 = new Location(LocationManager.GPS_PROVIDER);
//                                    targetLocation1.setLatitude(lat);
//                                    targetLocation1.setLongitude(longs);


                                    studentList(userId, batch_id);

                                    } else {
                                        String msg = obj.getString("responsemessage");
                                        if (msg.equals("Session Expired!")) {
                                            getAuthToken();
                                        }
//                                Toast.makeText(getApplicationContext(), obj.getString("responsemessage"), Toast.LENGTH_SHORT).show();
                                    }



                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
//                dialog.dismiss();
                    getData1();

                    String errorMessage = "";
                    if (error instanceof NetworkError) {
                        errorMessage = "Cannot connect to Internet...Please check your connection!";
                    } else if (error instanceof ServerError) {
                        errorMessage = "The server could not be found. Please try again after some time!!";
                    } else if (error instanceof AuthFailureError) {
                        errorMessage = "Cannot connect to Internet...Please check your connection!";
                    } else if (error instanceof ParseError) {
                        errorMessage = "Parsing error! Please try again after some time!!";
                    } else if (error instanceof NoConnectionError) {
                        errorMessage = "Cannot connect to Internet...Please check your connection!";
                    } else if (error instanceof TimeoutError) {
                        errorMessage = "Connection TimeOut! Please check your internet connection.";
                    }
                    Toast.makeText(getApplicationContext(), errorMessage, Toast.LENGTH_SHORT).show();
                }
            }) {
                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    Map<String, String> map = new HashMap<>();
                    map.put("deviceid", Preferance.getStringValue(getApplicationContext(),"device_id"));
                    map.put("authenticationkey", Preferance.getStringValue(getApplicationContext(), "authenticationkey"));
                    map.put("tocken", Preferance.getStringValue(getApplicationContext(), "token"));
                    return map;
                }
            };
            queue.add(stringRequest);
        }catch (OutOfMemoryError e){
            e.printStackTrace();
        }
    }

}