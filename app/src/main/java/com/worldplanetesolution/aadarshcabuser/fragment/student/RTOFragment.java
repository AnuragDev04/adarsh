package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.RTOItemAdapter;
import com.worldplanetesolution.aadarshcabuser.model.Sign;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class RTOFragment extends Fragment {

    private ArrayList<Sign> arrayList = new ArrayList<>();
    private RTOItemAdapter mRtoItemAdapter;
    private Context mContext;
    private Toolbar toolbar;

    public RTOFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_rto, container, false);
        RecyclerView mRecycler = (RecyclerView) view.findViewById(R.id.rto_recycler);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new LinearLayoutManager(getContext()));

//        mRtoItemAdapter = new RTOItemAdapter(getContext(), getRTOList());
        mRecycler.setAdapter(mRtoItemAdapter);
        return view;
    }

//    private ArrayList<Sign> getRTOList() {
//
//        arrayList.clear();
//        Sign nSign = new Sign(
//                1,
//                "Question Bank",
//                "List of questions and answers and meaning of road signs",
//                R.drawable.ic_question_bank
//        );
//        arrayList.add(nSign);
//
//        nSign = new Sign(
//                2,
//                "Practice",
//                "Test your Knowledge without worrying about time",
//                R.drawable.ic_practice
//        );
//        arrayList.add(nSign);
//
//        nSign = new Sign(
//                3,
//                "Exam",
//                "Time and question bound test exactly same as actual RTO test",
//                R.drawable.ic_exam
//        );
//        arrayList.add(nSign);
//
//        return arrayList;
//    }

}
