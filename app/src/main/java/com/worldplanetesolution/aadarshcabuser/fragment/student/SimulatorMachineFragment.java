package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.SimulatorAdapter;
import com.worldplanetesolution.aadarshcabuser.model.Schedule;
import com.worldplanetesolution.aadarshcabuser.utils.DividerItemDecoration;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class SimulatorMachineFragment extends Fragment {

    private ArrayList<Schedule> mSimArrayList = new ArrayList<>();
    private SimulatorAdapter mSimulatorAdapter;
    private RecyclerView mSimRecycler;

    public SimulatorMachineFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_simulator_machine, container, false);

        mSimRecycler = (RecyclerView) view.findViewById(R.id.simulator_recycler);
        mSimRecycler.setHasFixedSize(true);
        mSimRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        mSimRecycler.addItemDecoration(new DividerItemDecoration(getContext(), DividerItemDecoration.VERTICAL_LIST, 8));
        //        mSimulatorAdapter = new SimulatorAdapter(getContext(), getSimItems());
        mSimRecycler.setAdapter(mSimulatorAdapter);
        return view;
    }

//    private ArrayList<Schedule> getSimItems() {
//
//        mSimArrayList.clear();
//
//        Schedule schedule = new Schedule(
//                "1",
//                "12/01/19",
//                "Aniket"
//        );
//        mSimArrayList.add(schedule);
//
//        schedule = new Schedule(
//
//                "2",
//                "14/01/19",
//                "Nikhil"
//        );
//        mSimArrayList.add(schedule);
//        schedule = new Schedule(
//
//                "3",
//                "Nikita",
//                "Sneha"
//        );
//        mSimArrayList.add(schedule);
//
//        schedule = new Schedule(
//                "4",
//                "15/01/19",
//                "Sneha"
//        );
//        mSimArrayList.add(schedule);
//        schedule = new Schedule(
//                "5",
//                "15/01/19",
//                "Sneha"
//        );
//        mSimArrayList.add(schedule);
//
//
//        return mSimArrayList;
//    }

}
