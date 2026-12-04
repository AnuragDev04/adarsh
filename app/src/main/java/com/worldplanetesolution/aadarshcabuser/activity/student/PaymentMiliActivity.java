package com.worldplanetesolution.aadarshcabuser.activity.student;

import static com.worldplanetesolution.aadarshcabuser.utils.Contract.Payment_Update;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.app.Activity;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.razorpay.Checkout;
import com.razorpay.ExternalWalletListener;
import com.razorpay.PaymentData;
import com.razorpay.PaymentResultListener;
import com.razorpay.PaymentResultWithDataListener;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.FeesDetailsAdapter;
import com.worldplanetesolution.aadarshcabuser.fragment.student.FeesPaymentFragment;
import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;
import com.worldplanetesolution.aadarshcabuser.model.FeesDetailsModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentMiliActivity extends AppCompatActivity implements PaymentResultListener {
    private RecyclerView recyclerView;
    private ArrayList<FeesDetailsModel> list = new ArrayList<>();
    TextView totalamt, advancedamt, balanceamt, tvDate,txtdiscount;
    FeesDetailsAdapter adapter;
    public static final String TAG = FeesPaymentFragment.class.getCanonicalName();
    ProgressDialog progressDialog = null;
    private SQLiteDataHelpers db;
    private String userId = "",name="",email="",mobileNumber="",finalAmountPay="";
    private Button btnPay,halfpay,fullpay;
    private EditText edtEnterAmount;
    PopupWindow popupWindow;
    LinearLayout linearLayout1;
    String Fullpayment="";
    Spinner spinSelectpayment;
    List<String> values;
    ArrayAdapter<CharSequence> listadapter;

    String advance_amt = "";
    String due_amt = "";
    String pay_amt = "";
    ImageView ivBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_mili);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Payment Details");
            }
            toolbar.setNavigationOnClickListener(v -> finish());
        }
        ivBack = findViewById(R.id.back);
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        recyclerView = (RecyclerView) findViewById(R.id.recyler);
        recyclerView.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(manager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        Checkout.preload(getApplicationContext());
        totalamt = findViewById(R.id.totalamt);
        advancedamt = findViewById(R.id.advancedamt);
        balanceamt = findViewById(R.id.balanceamt);
        //tvDate = findViewById(R.id.tvDate);
        btnPay=findViewById(R.id.pay);
        txtdiscount=findViewById(R.id.txtdiscount);
        //  fullpay=view.findViewById(R.id.fullPayment);
        //  halfpay=view.findViewById(R.id.halfpayment);

        db = new SQLiteDataHelpers(getApplicationContext());

        HashMap<String, String> user = db.getUserDetails();
        userId = user.get("uid");
        Log.d("UserId",userId);
        Log.d("UserId", "onResponse: " + userId);
        name=user.get("name");
        email=user.get("email");
        mobileNumber=user.get("contact");

        btnPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // RazerpayPayment();
//                LayoutInflater layoutInflater = (LayoutInflater) getActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//                View customView = layoutInflater.inflate(R.layout.paymentpopup,null);


                View popupView = LayoutInflater.from(PaymentMiliActivity.this).inflate(R.layout.paymentpopup, null);
                final PopupWindow popupWindow = new PopupWindow(popupView, WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);


                halfpay = popupView.findViewById(R.id.halfpayment);
                fullpay=popupView.findViewById(R.id.fullPayment);
                edtEnterAmount=popupView.findViewById(R.id.edtamountpay);
                fullpay.setText(Fullpayment+" Rs to pay");
                halfpay.setText("Pay");
                //halfpay.setText(edtEnterAmount.getText().toString());
                popupWindow.setFocusable(true);

                //final String amountTopay=edtEnterAmount.getText().toString();

                //instantiate popup window
                // popupWindow = new PopupWindow(popupView, LinearLayout.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                popupWindow.showAtLocation(popupView, 0, 0);
                //display the popup window
                popupWindow.setWidth(600);
                popupWindow.setHeight(400);
                popupWindow.showAtLocation(popupView, Gravity.CENTER, 0, 0);

                //close the popup window on button click
                halfpay.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Log.d("aha",""+edtEnterAmount.getText().toString());

                        if(edtEnterAmount.getText().toString().isEmpty()){
                            Toast.makeText(getApplicationContext(),"Please Enter Amount to pay",Toast.LENGTH_SHORT).show();
                        }else {
                            popupWindow.dismiss();
                            pay_amt = edtEnterAmount.getText().toString().trim();
                            startPayment();
//                            getPayment(edtEnterAmount.getText().toString().trim());
//                            paymendupdate("0");
//                            RazerpayPaymentHalppay(edtEnterAmount.getText().toString());
//                            popupWindow.dismiss();
//                            progressDialog = new ProgressDialog(PaymentMiliActivity.this);
//                            progressDialog.setMessage("Loading....");
//                            progressDialog.show();

                        }



                    }
                });
                fullpay.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        popupWindow.dismiss();

                        pay_amt = Fullpayment;

                        if (!isFinishing() && !isDestroyed()) {
                            progressDialog = new ProgressDialog(PaymentMiliActivity.this);
                            progressDialog.setMessage("Loading....");
                            progressDialog.setCancelable(false);
                            progressDialog.setCanceledOnTouchOutside(false);
                            progressDialog.show();
                        }

                        startPayment();
                    }
                });
            }

        });






        getData();
    }

    private void getData() {
        progressDialog = new ProgressDialog(PaymentMiliActivity.this);
        progressDialog.setMessage("Loading....");
        progressDialog.show();

        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        JSONObject parameters = new JSONObject(hashMap);
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                Contract.FEES_DETAILS,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getString("success").contains("1"))
                                manageResponce(response);
                            progressDialog.dismiss();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.i("TAG", "onErrorResponse: " + error);

                progressDialog.dismiss();
            }
        });
        AppController.getInstance(getApplicationContext()).addToRequest(jsonRequest);
    }

    private void manageResponce(JSONObject response) {

        JSONObject jsonObject = null;
        try {
            jsonObject = response.getJSONObject("Data");

            advance_amt = ""+jsonObject.getString("advance_amt").toString().trim();
            due_amt = ""+jsonObject.getString("bal_amt").toString().trim();
            Log.d("ressumit","ressumit"+response.getJSONObject("Data"));
            advancedamt.setText( jsonObject.getString("advance_amt")+" /-");
            totalamt.setText(jsonObject.getString("total_pay")+" /-");
            balanceamt.setText( jsonObject.getString("bal_amt")+"/-");
            txtdiscount.setText( jsonObject.getString("discount")+"/-");

            //  fullpay.setText(jsonObject.getString("bal_amt")+" RS PAY HERE");

            Fullpayment=jsonObject.getString("bal_amt");
//            tvDate.setText( jsonObject.getString("date"));
            finalAmountPay=jsonObject.getString("bal_amt");

            if(finalAmountPay.equalsIgnoreCase("0")){
                btnPay.setVisibility(View.GONE);
            }
            JSONArray jsonArray=response.getJSONArray("details");
            list.clear();
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject object = jsonArray.getJSONObject(i);
                FeesDetailsModel feesDetailsModel = new FeesDetailsModel(
                        object.getString("collect_date"),
                        object.getString("amount"),
                        object.getString("receipt_no"),
                        object.getString("receipt_id")
                );
                list.add(feesDetailsModel);
                Log.d("Listsumit","Listsumit"+jsonArray);

            }

            adapter = new FeesDetailsAdapter(list, getApplicationContext());
            recyclerView.setAdapter(adapter);

        } catch (JSONException e) {
            e.printStackTrace();

        }
    }

//    @Override
//    public void onExternalWalletSelected(String s, PaymentData paymentData) {
//        try{
//            Log.d("TAG", "onExternalWalletSelected: "+paymentData.getData());
//            Log.d("TAG", "onExternalWalletSelected: 1 "+s);
////            alertDialogBuilder.setMessage("External Wallet Selected:\nPayment Data: "+paymentData.getData());
////            alertDialogBuilder.show();
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//
//    }
//
//
//    @Override
//    public void onPaymentSuccess(String s, PaymentData paymentData) {
//        try{
//            Log.d("TAG", "onPaymentSuccess: "+paymentData.getData());
//            Log.d("TAG", "onPaymentSuccess: 1 "+s);
////            alertDialogBuilder.setMessage("Payment Successful :\nPayment ID: "+s+"\nPayment Data: "+paymentData.getData());
////            alertDialogBuilder.show();
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void onPaymentError(int i, String s, PaymentData paymentData) {
//        try{
//            Log.d("TAG", "onPaymentError: "+paymentData.getData());
//            Log.d("TAG", "onPaymentError: 1 "+s);
////            alertDialogBuilder.setMessage("Payment Failed:\nPayment Data: "+paymentData.getData());
////            alertDialogBuilder.show();
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//    }

//    public void getPayment(String amount){
////        progressDialog.dismiss();
//
//        Checkout.preload(getApplicationContext());
//         Activity activity = PaymentMiliActivity.this;
//        // on below line we are getting
//        // amount that is entered by user.
//        String samount = amount.toString().trim();
//
//        // rounding off the amount.
//        double amount1 = Math.round(Float.parseFloat(samount) * 100);
//
//        final Checkout co = new Checkout();
//        co.setImage(R.drawable.logonew);
//        co.setKeyID("rzp_live_b1F3bRXP2kGeIj");
//
//        String email_id = "";
//        if (email.isEmpty()) {
//            email_id = "bashir.sheaikh@gmail.com";
//        }else{
//            email_id = email;
//        }
//        String mobile_number_id = "";
//        if (mobileNumber.isEmpty()) {
//            mobile_number_id = "9665974013";
//        }else{
//            mobile_number_id = mobileNumber;
//        }
//
//        try {
//            JSONObject options = new JSONObject();
//            options.put("name", ""+name);
//            options.put("description", " Adrash Driving Payment");
//            options.put("send_sms_hash",true);
//            options.put("allow_rotation", true);
//            //You can omit the image option to fetch the image from dashboard
//            options.put("image", "https://s3.amazonaws.com/rzp-mobile/images/rzp.png");
//            options.put("currency", "INR");
//            options.put("amount", ""+amount1);
//            JSONObject preFill = new JSONObject();
//            preFill.put("email", ""+email_id);
//            preFill.put("contact", ""+mobile_number_id);
//
//            options.put("prefill", preFill);
//
//            co.open(activity, options);
//        } catch (Exception e) {
//            Toast.makeText(activity, "Error in payment: " + e.getMessage(), Toast.LENGTH_SHORT).show();
//            e.printStackTrace();
//        }
//
////        // initialize Razorpay account.
////        Checkout checkout = new Checkout();
////
////        // set your id as below
////        checkout.setKeyID("rzp_live_b1F3bRXP2kGeIj");
////
////        // set image
////        checkout.setImage(R.drawable.m_driving);
////
////        // initialize json object
////        JSONObject object = new JSONObject();
////        try {
////            // to put name
////            object.put("name", ""+name);
////
////            // put description
////            object.put("description", "Payment Driving Class");
////
////            // to set theme color
////            object.put("theme.color", "");
////
////            // put the currency
////            object.put("currency", "INR");
////
////            // put amount
////            object.put("amount", amount1);
////
////            // put mobile number
////            object.put("prefill.contact", ""+mobileNumber);
////
////            // put email
////            if (email.isEmpty()) {
////                object.put("prefill.email", "bashir.sheaikh@gmail.com");
////            }else{
////                object.put("prefill.email", email);
////            }
//////            object.put("prefill.email", "chaitanyamunje@gmail.com");
////
////            // open razorpay to checkout activity
////            checkout.open(getActivity(), object);
////        } catch (JSONException e) {
//////            Log.d("TAG", "getPayment: + "+e.getMessage());
////            e.printStackTrace();
////        }
//    }

    private void startPayment() {

        // payment_amount = Integer.parseInt(ed_pay.getText().toString().trim());
        String email_id = "";
        if (email == null || email.isEmpty()) {
            email_id = "bashir.sheaikh@gmail.com";
        } else {
            email_id = email;
        }
        String mobile_number_id = "";
        if (mobileNumber == null || mobileNumber.isEmpty()) {
            mobile_number_id = "8888334786";
        } else {
            mobile_number_id = mobileNumber;
        }
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_live_b1F3bRXP2kGeIj");
        checkout.setImage(R.drawable.logonew);
        final Activity activity = this;
        JSONObject object = null;
        try {
            object = new JSONObject();
            object.put("name", ""+name);
            object.put("description", "Adarsh Driving Payment");
            object.put("currency", "INR");
            object.put("amount", Double.parseDouble(pay_amt.toString().trim()) * 100);

            JSONObject preFill = new JSONObject();
            preFill.put("email", ""+email_id);
            preFill.put("contact", ""+mobile_number_id);

            object.put("prefill", preFill);

            checkout.open(activity, object);

        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    @Override
    public void onPaymentSuccess(String s) {
//        statu = true;
        paymendupdate(pay_amt.toString().trim());
        Log.d("TAG", "Success = " + s);
//        sendServerSider(s, "success", s);
//
////        Capture_status(s);
//
//        SharedHelper.putKey(getApplicationContext(), "s", s);
//        SharedHelper.putKey(getApplicationContext(), "success", "success");
//        Toast.makeText(getApplicationContext(), "Succuss = " + s, Toast.LENGTH_SHORT).show();
//        linearMain.setVisibility(View.VISIBLE);
//        linearMain2.setVisibility(View.GONE);
    }

    @Override
    public void onPaymentError(int i, String s) {
        Log.d("TAG", "Failed = " + s);
        try {
            JSONObject errorObj = new JSONObject(s);
            JSONObject error = errorObj.getJSONObject("error");
            String reason = error.optString("reason", "");
            String description = error.optString("description", "Payment failed");

            if (reason.equals("payment_cancelled")) {
                Toast.makeText(getApplicationContext(), "Payment cancelled", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getApplicationContext(), description, Toast.LENGTH_LONG).show();
            }
        } catch (JSONException e) {
            Toast.makeText(getApplicationContext(), "Payment failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
//        linearMain.setVisibility(View.VISIBLE);
//        linearMain2.setVisibility(View.GONE);
    }

    public void paymendupdate(String amount){
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        if (isFinishing() || isDestroyed()) {
            return;
        }
        progressDialog = new ProgressDialog(PaymentMiliActivity.this);
        progressDialog.setMessage("Loading...");
        progressDialog.setCancelable(false);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.show();
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        hashMap.put("due_amt", ""+(Double.parseDouble(due_amt.trim()) - Double.parseDouble(pay_amt.trim())));
        hashMap.put("adv_amt", ""+(Double.parseDouble(advance_amt.trim()) + Double.parseDouble(pay_amt.trim())));
        hashMap.put("pay", pay_amt);

        Log.d("TAG", "paymendupdate: "+hashMap);
        JSONObject parameters = new JSONObject(hashMap);
        Log.d("TAG", "paymendupdate: 1 "+parameters);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, Payment_Update, parameters, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                try{
                    progressDialog.dismiss();
                    if (jsonObject.getInt("success") == 1) {

                        if (jsonObject.getString("Data").trim().equals("Data inserted")) {
                            getData();
                            Toast.makeText(getApplicationContext(), jsonObject.getString("Data").trim(), Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(getApplicationContext(), jsonObject.getString("Data").trim(), Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(getApplicationContext(),jsonObject.getString("Data").trim(),Toast.LENGTH_SHORT).show();
                    }

                }catch (JSONException e){
                    progressDialog.dismiss();
                    e.printStackTrace();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                progressDialog.dismiss();

            }
        });
        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);
    }
}