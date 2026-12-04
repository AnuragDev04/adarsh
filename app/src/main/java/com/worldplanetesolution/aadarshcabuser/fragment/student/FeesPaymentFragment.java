package com.worldplanetesolution.aadarshcabuser.fragment.student;

import android.app.ProgressDialog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.os.Bundle;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;


import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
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

public class FeesPaymentFragment extends Fragment implements PaymentResultWithDataListener, ExternalWalletListener {

    private RecyclerView recyclerView;
    private ArrayList<FeesDetailsModel> list = new ArrayList<>();
    TextView totalamt, advancedamt, balanceamt, tvDate,txtdiscount;
    FeesDetailsAdapter adapter;
    public static final String TAG = FeesPaymentFragment.class.getCanonicalName();
    ProgressDialog progressDialog;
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


    public FeesPaymentFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_fees_payment, container, false);

        recyclerView = (RecyclerView) view.findViewById(R.id.recyler);
        recyclerView.setHasFixedSize(true);
        RecyclerView.LayoutManager manager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(manager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());

        totalamt = view.findViewById(R.id.totalamt);
        advancedamt = view.findViewById(R.id.advancedamt);
        balanceamt = view.findViewById(R.id.balanceamt);
        tvDate = view.findViewById(R.id.tvDate);
        btnPay=view.findViewById(R.id.pay);
        txtdiscount=view.findViewById(R.id.txtdiscount);
      //  fullpay=view.findViewById(R.id.fullPayment);
      //  halfpay=view.findViewById(R.id.halfpayment);

        db = new SQLiteDataHelpers(getContext());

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

                View popupView = LayoutInflater.from(getActivity()).inflate(R.layout.paymentpopup, null);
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
                            Toast.makeText(getActivity(),"Please Enter Amount to pay",Toast.LENGTH_SHORT).show();
                        }else {
                            pay_amt = edtEnterAmount.getText().toString().trim();
                            getPayment(edtEnterAmount.getText().toString().trim());
//                            paymendupdate("0");
//                            RazerpayPaymentHalppay(edtEnterAmount.getText().toString());
                            popupWindow.dismiss();
                            progressDialog = new ProgressDialog(getContext());
                            progressDialog.setMessage("Loading....");
                            progressDialog.show();

                        }



                    }
                });
                fullpay.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        RazerpayPayment();
                        popupWindow.dismiss();
                        progressDialog = new ProgressDialog(getContext());
                        progressDialog.setMessage("Loading....");
                        progressDialog.show();

                    }
                });
            }

        });






        getData();
        return view;

    }
    private void getData() {
        progressDialog = new ProgressDialog(getContext());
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
        AppController.getInstance(getContext()).addToRequest(jsonRequest);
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

            adapter = new FeesDetailsAdapter(list, getContext());
            recyclerView.setAdapter(adapter);

        } catch (JSONException e) {
            e.printStackTrace();

        }
    }


   private void RazerpayPayment(){


        String finalAmount=totalamt.getText().toString().trim();

        pay_amt = ""+finalAmount;
        // rounding off the amount.
        int amount = Math.round(Float.parseFloat(finalAmountPay) * 100);

        // initialize Razorpay account.
        Checkout checkout = new Checkout();

        // set your id as below
        checkout.setKeyID("rzp_live_b1F3bRXP2kGeIj");

        // set image
        checkout.setImage(R.drawable.logonew);

        // initialize json object
        JSONObject object = new JSONObject();
        try {
            // to put name
            object.put("name", name);

            // put description
            object.put("description", "Test payment");

            // to set theme color
            object.put("theme.color", "");


            // put the currency
            object.put("currency", "INR");

            // put amount
            object.put("amount", amount);

            // put mobile number
            object.put("prefill.contact", mobileNumber);

            // put email
            object.put("prefill.email", email);

            // open razorpay to checkout activity
            checkout.open(getActivity()
                    , object);
        } catch (JSONException e) {
            e.printStackTrace();
            progressDialog.dismiss();
        }
    }


//    public void onPaymentSuccess(String s) {
//        // this method is called on payment success.
//        paymendupdate("0");
//        Log.d("TAG", "onPaymentSuccess: "+s);
//        Toast.makeText(getContext(), "Payment is successful : " + s, Toast.LENGTH_SHORT).show();
//    }
//
//
//    public void onPaymentError(int i, String s) {
//        // on payment failed.
//        Log.d("TAG", "onPaymentError: "+s);
//        progressDialog.dismiss();
//        Toast.makeText(getContext(), "Payment Failed due to error : " + s, Toast.LENGTH_SHORT).show();
//    }



    private void RazerpayPaymentHalppay( String halpayment){
        Log.d("amoount","agag"+halpayment);
        //String finalAmount=totalamt.getText().toString();


        // rounding off the amount.
        int amount = Math.round(Float.parseFloat(halpayment) * 100);

        // initialize Razorpay account.
        Checkout checkout = new Checkout();

        // set your id as below
//        checkout.setKeyID("rzp_live_6anNY5wDwThbYh");
        checkout.setKeyID("rzp_live_b1F3bRXP2kGeIj");
        // set image
        checkout.setImage(R.drawable.logonew);

        // initialize json object
        JSONObject object = new JSONObject();
        try {
            // to put name
            object.put("name", name);

            // put description
            object.put("description", "Test payment");

            // to set theme color
            object.put("theme.color", "");


            // put the currency
            object.put("currency", "INR");

            // put amount
            object.put("amount", amount);

            // put mobile number
            object.put("prefill.contact", mobileNumber);

            // put email

            if (email.isEmpty()) {
                object.put("prefill.email", "bashir.sheaikh@gmail.com");
            }else{
                object.put("prefill.email", email);
            }

            // open razorpay to checkout activity
            checkout.open(getActivity()
                    , object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void paymendupdate(String amount){
        progressDialog.dismiss();
        progressDialog = new ProgressDialog(getContext());
        progressDialog.setMessage("Loading Milind....");
        progressDialog.show();
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put("user_id", userId);
        hashMap.put("due_amt", ""+(Double.parseDouble(due_amt.trim()) - Double.parseDouble(pay_amt.trim())));
        hashMap.put("adv_amt", ""+(Double.parseDouble(advance_amt.trim()) + Double.parseDouble(pay_amt.trim())));
        hashMap.put("pay", pay_amt);

        Log.d("TAG", "paymendupdate: "+hashMap);
        JSONObject parameters = new JSONObject(hashMap);
        Log.d("TAG", "paymendupdate: 1 "+parameters);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, "https://drivingseva.com/AndroidApis/index.php/Apies/saveTransactionFees", parameters, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                try{
                    progressDialog.dismiss();
                    if (jsonObject.getInt("success") == 1) {

                        if (jsonObject.getString("Data").trim().equals("Data inserted")) {
                            getData();
                            Toast.makeText(getContext(), jsonObject.getString("Data").trim(), Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(getContext(), jsonObject.getString("Data").trim(), Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(getContext(),jsonObject.getString("Data").trim(),Toast.LENGTH_SHORT).show();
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
        AppController.getInstance(getContext()).addToRequest(jsonObjectRequest);
    }


    @Override
    public void onExternalWalletSelected(String s, PaymentData paymentData) {
        try{
            Log.d("TAG", "onExternalWalletSelected: "+paymentData.getData());
            Log.d("TAG", "onExternalWalletSelected: 1 "+s);
//            alertDialogBuilder.setMessage("External Wallet Selected:\nPayment Data: "+paymentData.getData());
//            alertDialogBuilder.show();
        }catch (Exception e){
            e.printStackTrace();
        }

    }


    @Override
    public void onPaymentSuccess(String s, PaymentData paymentData) {
        try{
            Log.d("TAG", "onPaymentSuccess: "+paymentData.getData());
            Log.d("TAG", "onPaymentSuccess: 1 "+s);
//            alertDialogBuilder.setMessage("Payment Successful :\nPayment ID: "+s+"\nPayment Data: "+paymentData.getData());
//            alertDialogBuilder.show();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void onPaymentError(int i, String s, PaymentData paymentData) {
        try{
            Log.d("TAG", "onPaymentError: "+paymentData.getData());
            Log.d("TAG", "onPaymentError: 1 "+s);
//            alertDialogBuilder.setMessage("Payment Failed:\nPayment Data: "+paymentData.getData());
//            alertDialogBuilder.show();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void getPayment(String amount){
        progressDialog.dismiss();
        // on below line we are getting
        // amount that is entered by user.
        String samount = amount.toString().trim();

        // rounding off the amount.
        double amount1 = Math.round(Float.parseFloat(samount) * 100);

        final Checkout co = new Checkout();
        co.setKeyID("rzp_live_b1F3bRXP2kGeIj");

        String email_id = "";
        if (email.isEmpty()) {
            email_id = "bashir.sheaikh@gmail.com";
        }else{
            email_id = email;
        }
        String mobile_number_id = "";
        if (mobileNumber.isEmpty()) {
            mobile_number_id = "9665974013";
        }else{
            mobile_number_id = mobileNumber;
        }

        try {
            JSONObject options = new JSONObject();
            options.put("name", ""+name);
            options.put("description", "Adrash Driving Payment");
            options.put("send_sms_hash",true);
            options.put("allow_rotation", true);
            //You can omit the image option to fetch the image from dashboard
            options.put("image", "https://s3.amazonaws.com/rzp-mobile/images/rzp.png");
            options.put("currency", "INR");
            options.put("amount", ""+amount1);

            JSONObject preFill = new JSONObject();
            preFill.put("email", ""+email_id);
            preFill.put("contact", ""+mobile_number_id);

            options.put("prefill", preFill);

            co.open(getActivity(), options);
        } catch (Exception e) {
            Toast.makeText(getContext(), "Error in payment: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }

//        // initialize Razorpay account.
//        Checkout checkout = new Checkout();
//
//        // set your id as below
//        checkout.setKeyID("rzp_live_b1F3bRXP2kGeIj");
//
//        // set image
//        checkout.setImage(R.drawable.m_driving);
//
//        // initialize json object
//        JSONObject object = new JSONObject();
//        try {
//            // to put name
//            object.put("name", ""+name);
//
//            // put description
//            object.put("description", "Payment Driving Class");
//
//            // to set theme color
//            object.put("theme.color", "");
//
//            // put the currency
//            object.put("currency", "INR");
//
//            // put amount
//            object.put("amount", amount1);
//
//            // put mobile number
//            object.put("prefill.contact", ""+mobileNumber);
//
//            // put email
//            if (email.isEmpty()) {
//                object.put("prefill.email", "bashir.sheaikh@gmail.com");
//            }else{
//                object.put("prefill.email", email);
//            }
////            object.put("prefill.email", "chaitanyamunje@gmail.com");
//
//            // open razorpay to checkout activity
//            checkout.open(getActivity(), object);
//        } catch (JSONException e) {
////            Log.d("TAG", "getPayment: + "+e.getMessage());
//            e.printStackTrace();
//        }
    }



}


