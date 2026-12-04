package com.worldplanetesolution.aadarshcabuser.fragment;


import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.worldplanetesolution.aadarshcabuser.activity.InquiryListActivity;
import com.worldplanetesolution.aadarshcabuser.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class RegisterFragment extends Fragment {

    private Button mInquiry, mRegister;
    private Toolbar toolbar;

    public RegisterFragment() {
        // Required empty public constructor
    }
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_register, container, false);


        mInquiry = (Button) view.findViewById(R.id.btn_inq);
        mRegister = (Button) view.findViewById(R.id.btn_reg);

        mInquiry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(view.getContext(), InquiryListActivity.class);
                startActivity(intent);
            }
        });

        mRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getFragmentManager().beginTransaction()
                        .replace(R.id.student_container,new StudentRegisterFragment())
                        .commit();
            }
        });

        AppCompatActivity activity = (AppCompatActivity) view.getContext();
        toolbar = (Toolbar) activity.findViewById(R.id.toolbar);
        toolbar.setVisibility(View.GONE);
        return view;
    }



}
