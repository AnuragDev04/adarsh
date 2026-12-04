package com.worldplanetesolution.aadarshcabuser.fragment;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.worldplanetesolution.aadarshcabuser.R;


/**
 * A simple {@link Fragment} subclass.
 */
public class StudentInquiryFragment extends Fragment {


    public StudentInquiryFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_student_inquiry, container, false);
    }

}
