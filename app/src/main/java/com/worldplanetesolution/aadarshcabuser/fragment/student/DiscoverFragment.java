package com.worldplanetesolution.aadarshcabuser.fragment.student;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;
import android.telephony.PhoneNumberUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Cache;
import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonObjectRequest;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.BannerAdapter;
import com.worldplanetesolution.aadarshcabuser.activity.student.About;
import com.worldplanetesolution.aadarshcabuser.adapter.ServiceAdapter;
import com.worldplanetesolution.aadarshcabuser.adapter.DlInformationAdapter;
import com.worldplanetesolution.aadarshcabuser.adapter.RcInfomationAdapter;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.DlInfoModel;
import com.worldplanetesolution.aadarshcabuser.model.RcInfoModel;
import com.worldplanetesolution.aadarshcabuser.model.ServiceModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;
import pl.droidsonroids.gif.GifImageView;


public class DiscoverFragment extends Fragment {
    private Context context;
    private TextView mSession;
    private Toolbar toolbar;
    private RecyclerView rc_recyclerView, dl_recyclerView, rv_service;
    private RcInfomationAdapter adapterRc;
    private DlInformationAdapter adapterDl;
    private ServiceAdapter adapterS;
    private ArrayList<RcInfoModel> rcInfoModels = new ArrayList<>();
    private ArrayList<DlInfoModel> dlInfoModels = new ArrayList<>();
    private ArrayList<ServiceModel> serviceModels = new ArrayList<>();
    public static final String TAG = DiscoverFragment.class.getCanonicalName();
    private ProgressDialog progressDialog;
    private RadioGroup radio_group;
    private EditText et_inpute;
    private RadioButton radioButton;
    private TextView txtName, txtAddress, stud_course;
    private CircleImageView student_icon;
    private String userId = "";
    ViewPager2 imageSlider;
    private Handler sliderHandler = new Handler();
    private Runnable sliderRunnable;
    private ArrayList<String> bannerArrayList = new ArrayList<>();
    private ActionBar toolbar1;
    GifImageView Chat;


    private SQLiteDataHelpers db;

    public DiscoverFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_discover, container, false);
        AppCompatActivity activity = (AppCompatActivity) view.getContext();

        db = new SQLiteDataHelpers(getContext());
        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");

        toolbar = (Toolbar) activity.findViewById(R.id.toolbar);
        toolbar.setVisibility(View.VISIBLE);

        //  include_view = view.findViewById(R.id.include_view);
        radio_group = view.findViewById(R.id.radio_group);
        et_inpute = view.findViewById(R.id.et_inpute);
        et_inpute.setFocusable(false);

        getSupportActionBar();

        BottomNavigationView navigation = (BottomNavigationView) view.findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);


        radio_group.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {

                int selectedId = radio_group.getCheckedRadioButtonId();
                radioButton = (RadioButton) view.findViewById(selectedId);

                if (radioButton.getText().toString().contains("DL")) {
                    et_inpute.setHint("Enter DL Number to get details");
                } else {
                    et_inpute.setHint("Enter Vehicle number to get details");
                }


            }
        });


        txtName = (TextView) view.findViewById(R.id.stuName);
        txtAddress = (TextView) view.findViewById(R.id.text_address);
        stud_course = (TextView) view.findViewById(R.id.stud_course);
        student_icon = (CircleImageView) view.findViewById(R.id.student1_icon);
        imageSlider = view.findViewById(R.id.fh_slider);
        Chat=(GifImageView) view.findViewById(R.id.chat);

        Chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String smsNumber = "918888334786";
                Intent sendIntent = new Intent("android.intent.action.MAIN");
                sendIntent.setComponent(new ComponentName("com.whatsapp", "com.whatsapp.Conversation"));
                sendIntent.putExtra("jid", PhoneNumberUtils.stripSeparators(smsNumber) + "@s.whatsapp.net");//phone number without "+" prefix
                startActivity(sendIntent);
                if (sendIntent.resolveActivity(getActivity().getPackageManager()) != null) {
                    startActivity(sendIntent);
                } else {
                    Toast.makeText(getActivity(), "Whatsapp isn't install please install whatsapp", Toast.LENGTH_LONG).show();
                }
            }
        });

//        getStudentDetails(data);
        studentdetails();

        //slider();

        getBannerlist();

        /*  Rc Infomaton Recycler View*/
        rc_recyclerView = view.findViewById(R.id.rc_recyclerView);
        rc_recyclerView.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        rc_recyclerView.setLayoutManager(manager);
        adapterRc = new RcInfomationAdapter(getContext(), rcInfoModels);
        rc_recyclerView.setAdapter(adapterRc);
        getDataRC();

        /*  Dc Infomaton Recycler View*/
        dl_recyclerView = view.findViewById(R.id.dl_recyclerView);
        dl_recyclerView.setHasFixedSize(true);
        RecyclerView.LayoutManager manager1 = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        dl_recyclerView.setLayoutManager(manager1);
        getDataDL();

        /*  Rc Infomaton Recycler View*/
        rv_service = view.findViewById(R.id.rv_service);
        rv_service.setHasFixedSize(true);
        RecyclerView.LayoutManager manager2 = new GridLayoutManager(getContext(), 3, LinearLayoutManager.VERTICAL, false);
        rv_service.setLayoutManager(manager2);
        adapterS = new ServiceAdapter(getContext(), getItemList());
        rv_service.setAdapter(adapterS);
        return view;
    }

    private void getSupportActionBar() {
    }

//    private void getStudentDetails(Data data) {
//        txtName.setText(data.getName());
//        txtAddress.setText(data.getAddress());
//
//        Glide.with(getContext()).load(data.getProfileImage())
//                .thumbnail(0.5f)
//                .into(student_icon);
//    }



    private void getDataRC() {
        progressDialog = new ProgressDialog(getContext());
        progressDialog.setMessage("Loading....");
        //progressDialog.show();
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.RC_INFO,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        try {
                            if (response.getInt("success") == 1) {
                                manageRcinfo(response);
                                //  progressDialog.dismiss();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.i(TAG, "onErrorResponse: " + error.getMessage());
            }
        }) {
            @Override
            protected Response<JSONObject> parseNetworkResponse(NetworkResponse response) {
                try {
                    Cache.Entry cacheEntry = HttpHeaderParser.parseCacheHeaders(response);
                    if (cacheEntry == null) {
                        cacheEntry = new Cache.Entry();
                    }
                    final long cacheHitButRefreshed = 3 * 60 * 1000; // in 3 minutes cache will be hit, but also refreshed on background
                    final long cacheExpired = 24 * 60 * 60 * 1000; // in 24 hours this cache entry expires completely
                    long now = System.currentTimeMillis();
                    final long softExpire = now + cacheHitButRefreshed;
                    final long ttl = now + cacheExpired;
                    cacheEntry.data = response.data;
                    cacheEntry.softTtl = softExpire;
                    cacheEntry.ttl = ttl;
                    String headerValue;
                    headerValue = response.headers.get("Date");
                    if (headerValue != null) {
                        cacheEntry.serverDate = HttpHeaderParser.parseDateAsEpoch(headerValue);
                    }
                    headerValue = response.headers.get("Date");
                    if (headerValue != null) {
                        cacheEntry.lastModified = HttpHeaderParser.parseDateAsEpoch(headerValue);
                    }
                    cacheEntry.responseHeaders = response.headers;
                    final String jsonString = new String(response.data,
                            HttpHeaderParser.parseCharset(response.headers));
                    return Response.success(new JSONObject(jsonString), cacheEntry);
                } catch (UnsupportedEncodingException | JSONException e) {
                    return Response.error(new ParseError(e));
                }
            }

        };

        AppController.getInstance(getContext()).addToRequest(jsonRequest);
    }

    private void manageRcinfo(JSONObject response) {
        try {
            rcInfoModels.clear();
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                RcInfoModel model = new RcInfoModel(
                        object.getString("title"),
                        object.getString("image"),
                        object.getString("url"),
                        object.getString("id")
                );

                rcInfoModels.add(model);
            }

            adapterRc = new RcInfomationAdapter(context, rcInfoModels);
            rc_recyclerView.setAdapter(adapterRc);

        } catch (JSONException e) {
            e.printStackTrace();
        }
        try {
            rcInfoModels.clear();
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                RcInfoModel model = new RcInfoModel(
                        object.getString("title"),
                        object.getString("image"),
                        object.getString("url"),
                        object.getString("id")
                );

                rcInfoModels.add(model);
            }
            adapterRc = new RcInfomationAdapter(context, rcInfoModels);
            rc_recyclerView.setAdapter(adapterRc);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /*  Dashboard*/
    private ArrayList<ServiceModel> getItemList() {
        serviceModels.clear();

        ServiceModel serviceModel = new ServiceModel(
                "My Classes",
                R.drawable.ic_class_library
        );
        serviceModels.add(serviceModel);
        serviceModel = new ServiceModel(
                "Payment",
                R.drawable.ic_payment_wallet
        );
        serviceModels.add(serviceModel);

        serviceModel = new ServiceModel(
                "Office",
                R.drawable.ic_desktop_office
        );
        serviceModels.add(serviceModel);


        serviceModel = new ServiceModel(
                "Question Bank",
                R.drawable.ic_question_bank
        );
        serviceModels.add(serviceModel);

        serviceModel = new ServiceModel(
                "Practice",
                R.drawable.ic_practice
        );
        serviceModels.add(serviceModel);


        serviceModel = new ServiceModel(
                "Exam",
                R.drawable.ic_exam
        );
        serviceModels.add(serviceModel);


        return serviceModels;
    }

    private void getDataDL() {
        progressDialog = new ProgressDialog(getContext());
        progressDialog.setMessage("Loading....");
        //progressDialog.show();
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.DL_INFO,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        try {
                            if (response.getInt("success") == 1) {
                                manageDLinfo(response);
                                //  progressDialog.dismiss();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.i(TAG, "onErrorResponse: " + error.getMessage());
            }
        }) {
            @Override
            protected Response<JSONObject> parseNetworkResponse(NetworkResponse response) {
                try {
                    Cache.Entry cacheEntry = HttpHeaderParser.parseCacheHeaders(response);
                    if (cacheEntry == null) {
                        cacheEntry = new Cache.Entry();
                    }
                    final long cacheHitButRefreshed = 3 * 60 * 1000; // in 3 minutes cache will be hit, but also refreshed on background
                    final long cacheExpired = 24 * 60 * 60 * 1000; // in 24 hours this cache entry expires completely
                    long now = System.currentTimeMillis();
                    final long softExpire = now + cacheHitButRefreshed;
                    final long ttl = now + cacheExpired;
                    cacheEntry.data = response.data;
                    cacheEntry.softTtl = softExpire;
                    cacheEntry.ttl = ttl;
                    String headerValue;
                    headerValue = response.headers.get("Date");
                    if (headerValue != null) {
                        cacheEntry.serverDate = HttpHeaderParser.parseDateAsEpoch(headerValue);
                    }
                    headerValue = response.headers.get("Date");
                    if (headerValue != null) {
                        cacheEntry.lastModified = HttpHeaderParser.parseDateAsEpoch(headerValue);
                    }
                    cacheEntry.responseHeaders = response.headers;
                    final String jsonString = new String(response.data,
                            HttpHeaderParser.parseCharset(response.headers));
                    return Response.success(new JSONObject(jsonString), cacheEntry);
                } catch (UnsupportedEncodingException | JSONException e) {
                    return Response.error(new ParseError(e));
                }
            }
        };

        AppController.getInstance(getContext()).addToRequest(jsonRequest);
    }

    private void manageDLinfo(JSONObject response) {
        dlInfoModels.clear();
        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                DlInfoModel dlInfoModel = new DlInfoModel(
                        object.getString("title"),
                        object.getString("image"),
                        object.getString("url"),
                        object.getString("id")
                );
                dlInfoModels.add(dlInfoModel);
            }
            adapterDl = new DlInformationAdapter(context, dlInfoModels);
            dl_recyclerView.setAdapter(adapterDl);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    private void studentdetails() {
        final ProgressDialog progressDialog = new ProgressDialog(getContext());
        progressDialog.setTitle("Get Your Details");
        progressDialog.setMessage("Please wait,While we are gettings your information");
        progressDialog.setCancelable(false);
        progressDialog.show();


        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);


        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.STUDENT_DETAILS,

                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        Log.d("TAGGGG", "onResponse: " + response);
                        try {
                            if (response.getString("success").contains("1")) {
                                progressDialog.dismiss();
                                JSONObject object = response.getJSONObject("Data");
                                txtName.setText(object.getString("full_name"));
                                stud_course.setText(object.getString("course_name"));
                                txtAddress.setText(object.getString("address"));

                                Glide.with(getContext()).load(object.getString("profile_image"))
                                        .thumbnail(0.5f)
                                        .into(student_icon);

                            }

                        } catch (JSONException e) {

                            progressDialog.dismiss();
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                progressDialog.dismiss();
                Log.i("TAG", "onErrorResponse: " + error);
            }
        });
        AppController.getInstance(getContext()).addToRequest(jsonRequest);
    }


    @Override
    public void onStart() {
        super.onStart();
        studentdetails();
        getBannerlist();
    }


//    public void slider() {
//        ArrayList<String> listUrl = new ArrayList<>();
//        ArrayList<String> listName = new ArrayList<>();
//
//        listUrl.add("http://drivingseva.com/./admin/uploads/banner_image/8479_3.png");
//        listName.add("JPG - Github");
//
//        listUrl.add("http://drivingseva.com/./admin/uploads/banner_image/8479_3.png");
//        listName.add("PNG - Android Studio");
//
//        listUrl.add("http://drivingseva.com/./admin/uploads/banner_image/8479_3.png");
//        listName.add("GIF - Disney");
//
//        listUrl.add("http://drivingseva.com/./admin/uploads/banner_image/8479_3.png");
//        listName.add("WEBP - Mountain");
//
//        for (int i = 0; i < listUrl.size(); i++) {
//
//            textSliderView = new DefaultSliderView(getContext());
//            textSliderView
//                    .description("")
//                    .image(listUrl.get(i))
//                    .setScaleType(BaseSliderView.ScaleType.Fit)
//                                   /* .setOnSliderClickListener(new BaseSliderView.OnSliderClickListener() {
//                                        @Override
//                                        public void onSliderClick(BaseSliderView slider) {
//                                            Intent intent = new Intent(getActivity(), ActCreatedPackages.class);
//                                            intent.putExtra("banner_id", banner_id);
//                                            startActivity(intent);
//                                            Log.w("TAG", "Banner id =="+ banner_id);
//                                        }
//                                    })*/;
//            textSliderView.bundle(new Bundle());
//            textSliderView.getBundle()
//                    .putString("extra", "");
//            imageSlider.addSlider(textSliderView);
//
//            final int finalI = i;
//            textSliderView.setOnSliderClickListener(new DefaultSliderView.OnSliderClickListener() {
//                @Override
//                public void onSliderClick(BaseSliderView slider) {
//
//                }
//            });
//
//        }
//        imageSlider.startAutoCycle();
//        imageSlider.getPagerIndicator().setVisibility(View.INVISIBLE);
//
//
//    }

    public void getBannerlist() {
//    progressBar.setVisibility(View.VISIBLE);


        Map<String, String> params = new HashMap<>();
        JSONObject parameters = new JSONObject(params);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.BANNERS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getInt("success") == 1) {
                                ManageData(response);
                                //progressBar.setVisibility(View.INVISIBLE);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //  progressBar.setVisibility(View.INVISIBLE);

                    }
                }
        );
        AppController.getInstance(getContext()).addToRequest(jsonRequest);

    }

    private void ManageData(JSONObject response) {
        try {
            JSONArray jsonArray = response.getJSONArray("Data");
            bannerArrayList.clear();
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                bannerArrayList.add("https://drivingseva.com/AndroidApis/../admin/uploads/banner_image/" + object.getString("image"));
            }
            BannerAdapter bannerAdapter = new BannerAdapter(getContext(), bannerArrayList);
            imageSlider.setAdapter(bannerAdapter);
            startAutoSlide();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void startAutoSlide() {
        sliderRunnable = new Runnable() {
            @Override
            public void run() {
                int next = (imageSlider.getCurrentItem() + 1) % bannerArrayList.size();
                imageSlider.setCurrentItem(next);
                sliderHandler.postDelayed(this, 3000);
            }
        };
        sliderHandler.postDelayed(sliderRunnable, 3000);
    }

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            Fragment fragment;
            Activity activity;
            int id = item.getItemId();
            if (id == R.id.navigation_home) {
                toolbar.setTitle("HOME");
                return true;
            } else if (id == R.id.navigation_call) {
                String phone = "+918888334786";
                toolbar.setTitle("CALL");
                Intent intent2 = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", phone, null));
                startActivity(intent2);
                return true;
            } else if (id == R.id.navigation_profile) {
                Intent sharingIntent = new Intent(android.content.Intent.ACTION_SEND);
                sharingIntent.setType("text/plain");
                String shareBody = "Download from playstore";
                sharingIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, "Subject Here");
                sharingIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(sharingIntent, "Share via"));
                return true;
            } else if (id == R.id.navigation_about) {
                toolbar.setTitle("ABOUTUS");
                Intent intent1=new Intent(getActivity(), About.class);
                startActivity(intent1);
                return true;
            }
            return false;
        }
    };

    private void loadFragment(Fragment fragment) {
        // load fragment
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frame_container, fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }

    private FragmentManager getSupportFragmentManager() {
        return null;
    }

}

