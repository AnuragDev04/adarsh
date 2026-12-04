package com.worldplanetesolution.aadarshcabuser.fragment;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.SignAdapter;
import com.worldplanetesolution.aadarshcabuser.model.Sign;

import java.util.ArrayList;


/**
 * A simple {@link Fragment} subclass.
 */
public class DrivingSignFragment extends Fragment {

    private Context context;
    private ArrayList<Sign> signArrayList = new ArrayList<>();
    private SignAdapter signAdapter;
    private RecyclerView recyclerView;
    private Toolbar toolbar;
    public DrivingSignFragment() {
        // Required empty public constructor
    }
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_driving_sign, container, false);

        /*toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        AppCompatActivity activity = (AppCompatActivity) view.getContext();
        activity.setSupportActionBar(toolbar);
        toolbar.setTitle("Driving Signs");*/

        recyclerView = (RecyclerView) view.findViewById(R.id.sign_recycler);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

//        signAdapter = new SignAdapter(getContext(), getSignList());
        recyclerView.setAdapter(signAdapter);
        return view;
    }
//    private ArrayList<Sign> getSignList() {
//
//        signArrayList.clear();
//
//        Sign mSign = new Sign(
//                1,
//                "Sign 1",
//                "description 1"
//        );
//        signArrayList.add(mSign);
//
//        mSign = new Sign(
//                2,
//                "Sign 2",
//                "description 2"
//        );
//        signArrayList.add(mSign);
//
//        mSign = new Sign(
//                3,
//                "Sign 3",
//                "description 3"
//        );
//        signArrayList.add(mSign);
//
//        mSign = new Sign(
//                4,
//                "Sign 4",
//                "description 4"
//        );
//        signArrayList.add(mSign);
//
//        return signArrayList;
//    }

}
