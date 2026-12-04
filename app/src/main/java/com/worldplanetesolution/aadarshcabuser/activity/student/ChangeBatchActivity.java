package com.worldplanetesolution.aadarshcabuser.activity.student;

import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.BRANCH_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.USER_ID;
import static com.worldplanetesolution.aadarshcabuser.utils.AppConstantsAndUtils.VEHICLE_ID;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.worldplanetesolution.aadarshcabuser.BaseActivity;
import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.model.AllGroupListModel1;
import com.worldplanetesolution.aadarshcabuser.model.AllGroupListModel2;
import com.worldplanetesolution.aadarshcabuser.model.GroupList1;
import com.worldplanetesolution.aadarshcabuser.model.GroupList2;
import com.worldplanetesolution.aadarshcabuser.model.LoginModel;
import com.worldplanetesolution.aadarshcabuser.model.SameModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.NetworkRequestUtil;
import com.worldplanetesolution.aadarshcabuser.utils.VolleyCallback;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class ChangeBatchActivity extends BaseActivity {
    TextView tvName, tvInsName, tvInsAddress, tvInstMobile, tvInsCar;
    EditText edFrom, edTo, edPickup;
    Spinner spinnerVehicle, spinnerBatch;
    ImageView insImage, ivBack;
    Button buttonSave;
    ArrayList<GroupList1> vehicleArray = new ArrayList<GroupList1>();
    ArrayList<GroupList2> batchArray = new ArrayList<GroupList2>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_batch);


        tvName = findViewById(R.id.name);
        tvInsName = findViewById(R.id.iName);
        tvInsAddress = findViewById(R.id.iAddress);
        tvInstMobile = findViewById(R.id.iNum);
        tvInsCar = findViewById(R.id.iCar);
        edFrom = findViewById(R.id.from);
        edTo = findViewById(R.id.to);
        edPickup = findViewById(R.id.pickup);
        spinnerVehicle = findViewById(R.id.spinvehicle);
        spinnerBatch = findViewById(R.id.spinBatch);
        insImage = findViewById(R.id.instImage);
        buttonSave = findViewById(R.id.btn_save);

        ivBack = findViewById(R.id.back);
        if (ivBack != null) {
            ivBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }

        vehicleArray = new ArrayList<GroupList1>();
        getspinnerVehicle();

        batchArray = new ArrayList<GroupList2>();
        getspinnerBatch();


        studentDetails();

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (MyApplication.getInstance().isConnectedToNetwork(ChangeBatchActivity.this)){
                    updateDetails();
                }else {
                    Toast.makeText(ChangeBatchActivity.this, "Network Issue", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    public void getspinnerVehicle() {
        final JSONObject requestJson;
        try {
            requestJson = new JSONObject();
            requestJson.put("user_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            new NetworkRequestUtil().postData(Contract.AllVehicleList , requestJson, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    AllGroupListModel1 model = new Gson().fromJson(response.toString(), AllGroupListModel1.class);
                    if (model != null) {
                        if (model.getSuccess()==1) {
                            vehicleArray.add(new GroupList1("0", "Select Vehicle"));
                            for (int i = 0; i < model.getResult().size(); i++) {
                                vehicleArray.add(new GroupList1(model.getResult().get(i).getId(),
                                        model.getResult().get(i).getModel_name()));

                            }
                            setSpinner();
                        }// else showDialogWithOkButton(model.getMessage());

                    } else {
                        //showDialogWithOkButton(getString(R.string.error_someting_went_wrong));
                    }
                }

                @Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {
        }
    }

    public void setSpinner() {
        final ArrayAdapter<GroupList1> spinnerArrayAdapter1 = new ArrayAdapter<GroupList1>(
                ChangeBatchActivity.this, android.R.layout.simple_spinner_item, vehicleArray) {
            @Override
            public boolean isEnabled(int position) {
                if (position == -1) {
                    return false;
                } else {
                    return true;
                }
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = (TextView) view;
                if (position == 0) {
                    // Set the hint text color gray
                    tv.setTextColor(Color.WHITE);
                    tv.setBackgroundColor(Color.GRAY);
                } else {
                    tv.setTextColor(Color.BLACK);
                }
                return view;
            }
        };
        spinnerArrayAdapter1.setDropDownViewResource(R.layout.spinner_item);
        spinnerVehicle.setAdapter(spinnerArrayAdapter1);

        spinnerVehicle.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                GroupList1 idd = (GroupList1) parent.getSelectedItem();
                MyApplication.getInstance().addToSharedPreference(VEHICLE_ID, idd.getId());

                driverDetails();



            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }

    public void getspinnerBatch() {
        final JSONObject requestJson;
        try {
            requestJson = new JSONObject();
            requestJson.put("user_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            new NetworkRequestUtil().postData(Contract.AllBatchList, requestJson, new VolleyCallback() {
                //new NetworkRequestUtil(this).getData(URL_GET_DAY_LIST, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    // printLog("response : " + response.toString());
                    AllGroupListModel2 model = new Gson().fromJson(response.toString(), AllGroupListModel2.class);
                    if (model != null) {
                        if (model.getSuccess()== 1) {
                            batchArray.add(new GroupList2("0", "Select Batch"));
                            for (int i = 0; i < model.getResult().size(); i++) {
                                batchArray.add(new GroupList2(model.getResult().get(i).getId(),
                                        model.getResult().get(i).getBatch_name()));
                            }
                            setSpinner1();
                        }// else showDialogWithOkButton(model.getMessage());

                    } else {
                        //showDialogWithOkButton(getString(R.string.error_someting_went_wrong));
                    }
                }

                @Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {
        }
    }

    public void setSpinner1() {
        final ArrayAdapter<GroupList2> spinnerArrayAdapter2 = new ArrayAdapter<GroupList2>(
                ChangeBatchActivity.this, android.R.layout.simple_spinner_item, batchArray) {
            @Override
            public boolean isEnabled(int position) {
                if (position == -1) {
                    return false;
                } else {
                    return true;
                }
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = (TextView) view;
                if (position == 0) {
                    // Set the hint text color gray
                    tv.setTextColor(Color.WHITE);
                    tv.setBackgroundColor(Color.GRAY);
                } else {
                    tv.setTextColor(Color.BLACK);
                }
                return view;
            }
        };
        spinnerArrayAdapter2.setDropDownViewResource(R.layout.spinner_item);
        spinnerBatch.setAdapter(spinnerArrayAdapter2);

        spinnerBatch.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                GroupList2 idd = (GroupList2) parent.getSelectedItem();
               MyApplication.getInstance().addToSharedPreference(BRANCH_ID, idd.getId());

                timingDetails();

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }
    public void studentDetails() {
        final JSONObject requestJson;
        try {
            requestJson = new JSONObject();
            requestJson.put("user_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            new NetworkRequestUtil().postData(Contract.FetchTraineeDetails, requestJson, new VolleyCallback() {
                //new NetworkRequestUtil(this).getData(URL_GET_DAY_LIST, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    // printLog("response : " + response.toString());
                    LoginModel model = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (model != null) {
                        if (model.getSuccess()==1) {

                            tvName.setText(model.getData().getFull_name());
                            edFrom.setText(model.getData().getBatch_time_from());
                            edTo.setText(model.getData().getBatch_time_to());
                            edPickup.setText(model.getData().getPick_up_point());
                            spinnerVehicle.setSelection(getIndex(spinnerVehicle, model.getData().getVehicle_id()));
                            spinnerBatch.setSelection(getIndex(spinnerBatch, model.getData().getBatch_id()));

                           /* tvInsName.setText(model.getData().getName());
                            tvInsAddress.setText(model.getData().getAddress());
                            tvInstMobile.setText(model.getData().getContact_no());
                            tvInsCar.setText(model.getData().getCar_no());
                            Glide.with(ChangeBatchActivity.this).load(model.getData().getImage()).into(insImage);*/

                        }// else showDialogWithOkButton(model.getMessage());

                    } else {
                        //showDialogWithOkButton(getString(R.string.error_someting_went_wrong));
                    }
                }

                @Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {
        }
    }

    public void driverDetails() {
        final JSONObject requestJson;
        try {
            requestJson = new JSONObject();
            requestJson.put("id", MyApplication.getInstance().getFromSharedPreference(VEHICLE_ID));
            new NetworkRequestUtil().postData(Contract.FetchTraineeDetails1, requestJson, new VolleyCallback() {
                //new NetworkRequestUtil(this).getData(URL_GET_DAY_LIST, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    // printLog("response : " + response.toString());
                    LoginModel model = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (model != null) {
                        if (model.getSuccess()==1) {

                           /* tvName.setText(model.getData().getFull_name());
                            edFrom.setText(model.getData().getBatch_time_from());
                            edTo.setText(model.getData().getBatch_time_to());
                            edPickup.setText(model.getData().getPick_up_point());
                            spinnerVehicle.setSelection(getIndex(spinnerVehicle, model.getData().getVehicle_id()));
                            spinnerBatch.setSelection(getIndex(spinnerBatch, model.getData().getBatch_id()));*/

                            tvInsName.setText(model.getData().getName());
                            tvInsAddress.setText(model.getData().getAddress());
                            tvInstMobile.setText(model.getData().getContact_no());
                            tvInsCar.setText(model.getData().getCar_no());
                            Glide.with(ChangeBatchActivity.this).load(model.getData().getImage()).into(insImage);

                        }// else showDialogWithOkButton(model.getMessage());

                    } else {
                        //showDialogWithOkButton(getString(R.string.error_someting_went_wrong));
                    }
                }

                @Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {
        }
    }
    private int getIndex(Spinner spinner, String myString) {
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)) {
                return i;
            }
        }

        return 0;
    }
    public void timingDetails() {
        final JSONObject requestJson;
        try {
            requestJson = new JSONObject();
            requestJson.put("batch_name", spinnerBatch.getSelectedItem().toString());
            new NetworkRequestUtil().postData(Contract.FetchBatchTime, requestJson, new VolleyCallback() {
                //new NetworkRequestUtil(this).getData(URL_GET_DAY_LIST, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    // printLog("response : " + response.toString());
                    LoginModel model = new Gson().fromJson(response.toString(), LoginModel.class);
                    if (model != null) {
                        if (model.getSuccess()==1) {
                            edFrom.getText().clear();
                            edTo.getText().clear();
                            edFrom.setText(model.getData().getBatch_time_from());
                            edTo.setText(model.getData().getBatch_time_to());

                        }// else showDialogWithOkButton(model.getMessage());

                    } else {
                        //showDialogWithOkButton(getString(R.string.error_someting_went_wrong));
                    }
                }

                @Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {
        }
    }

    public void updateDetails() {
        final JSONObject requestJson;
        try {
            requestJson = new JSONObject();
            requestJson.put("created_by", "app");
            requestJson.put("user_id", MyApplication.getInstance().getFromSharedPreference(USER_ID));
            requestJson.put("vehicle_id", spinnerVehicle.getSelectedItem().toString());
            requestJson.put("batch_id", spinnerBatch.getSelectedItem().toString());
            requestJson.put("pick_up_point", edPickup.getText().toString());
            new NetworkRequestUtil().postData(Contract.UpdateBatchData, requestJson, new VolleyCallback() {
                //new NetworkRequestUtil(this).getData(URL_GET_DAY_LIST, new VolleyCallback() {
                @Override
                public void onSuccess(JSONObject response) {
                    // printLog("response : " + response.toString());
                    SameModel model = new Gson().fromJson(response.toString(), SameModel.class);
                    if (model != null) {
                        if (model.getSuccess()==1) {
                            Toast.makeText(ChangeBatchActivity.this, "Data Updated", Toast.LENGTH_SHORT).show();

                        }// else showDialogWithOkButton(model.getMessage());

                    } else {
                        //showDialogWithOkButton(getString(R.string.error_someting_went_wrong));
                    }
                }

                @Override
                public void onError(VolleyError error) {

                }
            });
        } catch (Exception e) {
        }
    }
    @Override
    protected String getTag() {
        return null;
    }


}