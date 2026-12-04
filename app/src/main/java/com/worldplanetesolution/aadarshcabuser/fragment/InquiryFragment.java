package com.worldplanetesolution.aadarshcabuser.fragment;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.worldplanetesolution.aadarshcabuser.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class InquiryFragment extends Fragment {

    private Button mStudent,mInstructor;
    public InquiryFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_inquiry, container, false);

        mStudent = (Button)view.findViewById(R.id.student);
        mInstructor = (Button)view.findViewById(R.id.instructor);

        mStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                getFragmentManager().beginTransaction()
                        .replace(R.id.student_container,new RegisterFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        mInstructor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getFragmentManager().beginTransaction()
                        .replace(R.id.student_container, new RegisterFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });
        return view;
    }

}
