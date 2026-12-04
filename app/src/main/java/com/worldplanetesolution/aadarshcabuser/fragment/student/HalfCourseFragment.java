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
import com.worldplanetesolution.aadarshcabuser.adapter.HalfCourseAdapter;
import com.worldplanetesolution.aadarshcabuser.model.Schedule;
import com.worldplanetesolution.aadarshcabuser.utils.DividerItemDecoration;


/*import com.org.eclipse.jdt.annotation;
import com.org.jetbrains.annotations;
import com.org.checkerframework.checker.nullness.qual;
import com.lombok.NonNull;*/


import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class HalfCourseFragment extends Fragment {

    private ArrayList<Schedule> mHalfArrayList = new ArrayList<>();
    private HalfCourseAdapter mHalfAdapter;
    private RecyclerView mHalfRecycler;

    public HalfCourseFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_half_course, container, false);

        mHalfRecycler = (RecyclerView) view.findViewById(R.id.half_recycler);
        mHalfRecycler.setHasFixedSize(true);
        mHalfRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        mHalfRecycler.addItemDecoration(new DividerItemDecoration(getContext(), DividerItemDecoration.VERTICAL_LIST, 8));

//        mHalfAdapter = new HalfCourseAdapter(getContext());
//        mHalfRecycler.setAdapter(mHalfAdapter);
        return view;
    }

//    private ArrayList<Schedule> getHalfItems() {
//
//        mHalfArrayList.clear();
//
//        Schedule schedule = new Schedule(
//                "1",
//                "13/01/19",
//                "Aniket"
//        );
//        mHalfArrayList.add(schedule);
//
//        schedule = new Schedule(
//                "2",
//                "14/01/19",
//                "Nikhil"
//        );
//        mHalfArrayList.add(schedule);
//        schedule = new Schedule(
//                "3",
//                "15/01/19",
//                "Sneha"
//        );
//        mHalfArrayList.add(schedule);
//
//        schedule = new Schedule(
//                "4",
//                "20/01/19",
//                "Snehal"
//        );
//        mHalfArrayList.add(schedule);
//
//        schedule = new Schedule(
//                "5",
//                "15/01/19",
//                "Sneha"
//        );
//        mHalfArrayList.add(schedule);
//
//        schedule = new Schedule(
//                "6",
//                "15/01/19",
//                "Sneha"
//        );
//        mHalfArrayList.add(schedule);
//
//        schedule = new Schedule(
//                "7",
//                "12/01/19",
//                "Aniket"
//        );
//        mHalfArrayList.add(schedule);
//
//        schedule = new Schedule(
//                "8",
//                "14/01/19",
//                "Nikhil"
//        );
//        mHalfArrayList.add(schedule);
//        schedule = new Schedule(
//                "9",
//                "15/01/19",
//                "Sneha"
//        );
//        mHalfArrayList.add(schedule);
//
//        schedule = new Schedule(
//                "10",
//                "15/01/19",
//                "Sneha"
//        );
//        mHalfArrayList.add(schedule);
//        return mHalfArrayList;
//    }

}
