package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.worldplanetesolution.aadarshcabuser.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class TearmAndConditionFragment extends Fragment {

    private Toolbar toolbar;

    public TearmAndConditionFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_tearm_and_condition, container, false);

        toolbar=(Toolbar)view.findViewById(R.id.tool_bar);
        AppCompatActivity activity = (AppCompatActivity) view.getContext();
        activity.setSupportActionBar(toolbar);
        toolbar.setTitle("Term's And Condition");
        return view;
    }

}
