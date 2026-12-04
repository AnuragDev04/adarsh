package com.worldplanetesolution.aadarshcabuser.activity;

import android.app.DatePickerDialog;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentInquiryActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {
    private Toolbar toolbar;
    private Spinner inquery_spinner;

    EditText edtfirstname,edtlastname,edtemailid,edtcity,edtMobileNo,edtdob,edtproffession,
    edtjoiningplan,edtaddress,edtpincode;

    Button btnEnquiry;
    DatePickerDialog  datePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_inquiry);

        toolbar = (Toolbar) findViewById(R.id.tool_bar);
        toolbar.setTitle("Inquiry");
        setSupportActionBar(toolbar);
        btnEnquiry=findViewById(R.id.btn_enquiry);
        edtfirstname=findViewById(R.id.firstname);
        edtlastname=findViewById(R.id.lastname);
        edtemailid=findViewById(R.id.emailid);
        edtcity=findViewById(R.id.city);
        edtMobileNo=findViewById(R.id.whatsppno);
        edtdob=findViewById(R.id.dob);
        edtproffession=findViewById(R.id.proffession);
        edtaddress=findViewById(R.id.address);
        edtjoiningplan=findViewById(R.id.joiningplan);
        edtpincode=findViewById(R.id.pincode);

     btnEnquiry.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View v) {
             validation();
         }
     });

     edtjoiningplan.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View view) {
             final Calendar calendar = Calendar.getInstance();
             int yy = calendar.get(Calendar.YEAR);
             int mm = calendar.get(Calendar.MONTH);
             int dd = calendar.get(Calendar.DAY_OF_MONTH);
              datePicker = new DatePickerDialog(StudentInquiryActivity.this, new DatePickerDialog.OnDateSetListener() {
                 @Override
                 public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                     String date = String.valueOf(dayOfMonth) + "/" + String.valueOf(monthOfYear+1)
                             + "/" + String.valueOf(year);
                     edtjoiningplan.setText(date);
                 }
             }, yy, mm, dd);
             datePicker.show();
         }
     });

        inquery_spinner = (Spinner) findViewById(R.id.inquery_spinner);
        inquery_spinner.setOnItemSelectedListener(this);


        // Spinner Drop down elements
        List<String> categories = new ArrayList<String>();
        categories.add("Select Inquiry For");
        categories.add("Driving Classes");
        categories.add("Licence");



        // Creating adapter for spinner
        ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, categories);

        // Drop down layout style - list view with radio button
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // attaching data adapter to spinner
        inquery_spinner.setAdapter(dataAdapter);

    }

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }


    private void registorUser() {

        Map<String, String> params = new HashMap<>();
        params.put("mobile_no", edtMobileNo.getText().toString());
        params.put("first_name", edtfirstname.getText().toString());
        params.put("last_name", edtlastname.getText().toString());
        params.put("email_id", edtemailid.getText().toString());
        params.put("company_id", "1");
        params.put("branch_id", "1");
        params.put("city", edtcity.getText().toString());
        params.put("enquiry_for",inquery_spinner.getSelectedItem().toString() );
        params.put("dob", edtdob.getText().toString());
        params.put("whatsapp", edtMobileNo.getText().toString());
        params.put("profession", edtproffession.getText().toString());
        params.put("pin_code", edtpincode.getText().toString());
        params.put("joining_plan", edtjoiningplan.getText().toString());
        params.put("address", edtaddress.getText().toString());

        JSONObject parameters = new JSONObject(params);



        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST,
                Contract.EnquiryForm,
                parameters,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.i("onresponce", "onResponse: " + response);
                        try {
                            if (response.getInt("success") == 1) {

                                Toast.makeText(getApplicationContext(),response.getString("Data"),Toast.LENGTH_LONG).show();


                                Intent intent = new Intent(getApplicationContext(), CommonStudentDashboard.class);

                                startActivity(intent);

                            }
                            else {
                                Toast.makeText(getApplicationContext(),response.getString("Data"),Toast.LENGTH_LONG).show();

                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //.i(TAG, "onErrorResponse: " + error);
                    }
                });

        AppController.getInstance(getApplicationContext()).addToRequest(jsonObjectRequest);
    }

    public void validation(){
        if(edtfirstname.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter first name", Toast.LENGTH_SHORT).show();

        }else if(edtlastname.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter last name", Toast.LENGTH_SHORT).show();
        }
        else if(edtemailid.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter email id", Toast.LENGTH_SHORT).show();
        }
        else if(edtcity.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter city", Toast.LENGTH_SHORT).show();
        }
        else if(edtMobileNo.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter mobile number", Toast.LENGTH_SHORT).show();
        }
        else if(edtdob.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter date of birth", Toast.LENGTH_SHORT).show();
        }
        else if(edtproffession.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter your proffession", Toast.LENGTH_SHORT).show();
        }
        else if(edtaddress.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter address", Toast.LENGTH_SHORT).show();
        }
        else if(edtjoiningplan.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter joining plan", Toast.LENGTH_SHORT).show();
        }
        else if(edtpincode.getText().toString().isEmpty()){
            Toast.makeText(this, "Enter pincode", Toast.LENGTH_SHORT).show();
        }else {
            registorUser();
        }




    }
}
