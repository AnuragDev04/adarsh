package com.worldplanetesolution.aadarshcabuser;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;

import androidx.annotation.NonNull;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.location.LocationResult;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.worldplanetesolution.aadarshcabuser.activity.StudentInquiryActivity;
import com.worldplanetesolution.aadarshcabuser.activity.StudentLoginActivity;
import com.worldplanetesolution.aadarshcabuser.application.MyApplication;
import com.worldplanetesolution.aadarshcabuser.utils.LocationUtil;
import com.worldplanetesolution.aadarshcabuser.utils.locationListener;

import pl.droidsonroids.gif.GifImageView;

public class LaunherActivity extends AppCompatActivity {
    TextView txtwelcome;
    Animation move_anim;
    GifImageView Chat;
    Button inqueryButton, btnLogin;
    Dialog myDialog;
    TextView txtservice, txtservice1;
    Button btnpricesil, btnpricebasic, btnpricegold;
    LocationUtil location = null;
    CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_launher);
        myDialog = new Dialog(this);

        txtwelcome = findViewById(R.id.txtWelcome);
//        move_anim= AnimationUtils.loadAnimation(getApplicationContext(),R.anim.textanim);
//        txtwelcome.setAnimation(move_anim);
        txtwelcome.setSelected(true);
        Chat = (GifImageView) findViewById(R.id.chat);
        inqueryButton = findViewById(R.id.inqueryButton);
        btnLogin = findViewById(R.id.btnLogin);
        txtservice = findViewById(R.id.txtservice);
        txtservice1 = findViewById(R.id.txtservice1);
        btnpricesil = findViewById(R.id.btnpricesil);
        btnpricebasic = findViewById(R.id.btnpricebasic);
        btnpricegold = findViewById(R.id.btnpricegold);

        location = new LocationUtil(LaunherActivity.this, new locationListener() {
            @Override
            public void locationResponse(LocationResult response) {
                Log.d("TAG", "locationResponse: 1212 " + response);
            }
        });

        btnpricesil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), StudentInquiryActivity.class);
                startActivity(intent);
            }
        });

        btnpricebasic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), StudentInquiryActivity.class);
                startActivity(intent);
            }
        });

        btnpricegold.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), StudentInquiryActivity.class);
                startActivity(intent);
            }
        });


        BottomNavigationView navigationView = (BottomNavigationView) findViewById(R.id.navigation);
        navigationView.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);


        txtservice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowPopupDrivingService();
            }
        });
        txtservice1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                licenceServicePopup();
            }
        });


        inqueryButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), StudentInquiryActivity.class);
                startActivity(intent);
            }
        });
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), StudentLoginActivity.class);
                startActivity(intent);
                //addDetails();
            }
        });

        Chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String smsNumber = "918888334786";
                Intent sendIntent = new Intent("android.intent.action.MAIN");
                sendIntent.setComponent(new ComponentName("com.whatsapp", "com.whatsapp.Conversation"));
                sendIntent.putExtra("jid", PhoneNumberUtils.stripSeparators(smsNumber) + "@s.whatsapp.net");//phone number without "+" prefix
                startActivity(sendIntent);
                if (sendIntent.resolveActivity(getApplicationContext().getPackageManager()) != null) {
                    startActivity(sendIntent);
                } else {
                    Toast.makeText(getApplicationContext(), "Whatsapp isn't install please install whatsapp", Toast.LENGTH_LONG).show();
                }
            }
        });
    }


    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            Fragment fragment;
            int id = item.getItemId();
            if (id == R.id.navigation_home) {
                return true;
            } else if (id == R.id.navigation_call) {
                String phone = "+918888334786";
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
                Log.d("TAG", "locationResponse: ");
                location = new LocationUtil(LaunherActivity.this, new locationListener() {
                    @Override
                    public void locationResponse(LocationResult response) {
                        Log.d("TAG", "locationResponse: 1212 " + response);
                    }
                });
                return true;
            }
            return false;
        }
    };


    public void ShowPopupDrivingService() {
        TextView txtclose;
        Button btnFollow;
        myDialog.setContentView(R.layout.service_popup);
        txtclose = (TextView) myDialog.findViewById(R.id.txtclose);

//        btnFollow = (Button) myDialog.findViewById(R.id.btnfollow);
        txtclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myDialog.dismiss();
            }
        });
        myDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        myDialog.show();
    }

    public void licenceServicePopup() {
        TextView txtclose;
        Button btnFollow;
        myDialog.setContentView(R.layout.licenceservice_popup);
        txtclose = (TextView) myDialog.findViewById(R.id.txtclose);

//        btnFollow = (Button) myDialog.findViewById(R.id.btnfollow);
        txtclose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myDialog.dismiss();
            }
        });
        myDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        myDialog.show();
    }

    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        location.onRequestPermissionResult(requestCode, permissions, grantResults);
    }

    protected void onResume() {
        super.onResume();
        location.initializeLocation();
    }

    protected void onStop() {
        super.onStop();
        location.stopUpdateLocation();
    }


    public void onConnected(@Nullable Bundle bundle) {

    }

    public void onConnectionSuspended(int i) {

    }

    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }

    public void validation() {
        if (!checkBox.isChecked()) {
            Toast.makeText(this, "Please click of Checkbox to continue", Toast.LENGTH_SHORT).show();
        } else {
            startActivity(new Intent(LaunherActivity.this, StudentLoginActivity.class));
            //finish();
        }
    }

    public void addDetails() {
        Button yes, no;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater layoutInflater = this.getLayoutInflater();
        View dialogView = layoutInflater.inflate(R.layout.layout_dialog_add, null);
        builder.setView(dialogView);
        final AlertDialog alertDialog = builder.create();
        ImageView ivCancel;
        ivCancel = dialogView.findViewById(R.id.cancel);
        yes = dialogView.findViewById(R.id.continue1);
        checkBox = dialogView.findViewById(R.id.check);
        //no = dialogView.findViewById(R.id.btn_Cancel);

       /* no.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                alertDialog.dismiss();
            }
        });*/

        yes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (MyApplication.getInstance().isConnectedToNetwork(LaunherActivity.this)) {
                    validation();
                } else {
                }
                alertDialog.dismiss();
            }
        });
        ivCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                alertDialog.dismiss();
            }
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

}