package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.adapter.DrivingLessonAdapterList;
import com.worldplanetesolution.aadarshcabuser.model.Lesson;

import java.util.ArrayList;
import java.util.List;


/**
 * A simple {@link Fragment} subclass.
 */
public class LearningLessonFragment extends Fragment {


    private List<Lesson> mLessonListArray = new ArrayList<>();
    private DrivingLessonAdapterList lessonAdapterList;
    private Context mContext;

    private RecyclerView mRecyclerView;


    public LearningLessonFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_learning_lesson, container, false);

        initLessonFragments(view);
        return view;
    }

    private void initLessonFragments(View view) {

        mRecyclerView = (RecyclerView) view.findViewById(R.id.lesson_list_items);
        mRecyclerView.setHasFixedSize(true);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        mRecyclerView.setItemAnimator(new DefaultItemAnimator());
        lessonAdapterList = new DrivingLessonAdapterList(getDrivingLessons(), getContext());
        mRecyclerView.setAdapter(lessonAdapterList);

    }

    private List<Lesson> getDrivingLessons() {

        mLessonListArray.clear();

        Lesson lesson = new Lesson(
                1,
                "Lesson First about know your vehicle",
                "Click here to more view",
                "24/02/2019",
                "OTP"
        );

        mLessonListArray.add(lesson);

        lesson = new Lesson(
                2,
                "Lesson 3rd vehicle",
                "Click here to more view",
                "25/02/2019",
                "OTP"
        );

        mLessonListArray.add(lesson);
        lesson = new Lesson(
                2,
                "Lesson 4th vehicle",
                "Click here to more view",
                "25/02/2019",
                "OTP"
        );

        mLessonListArray.add(lesson);


        lesson = new Lesson(
                2,
                "Lesson 5th vehicle",
                "Click here to more view",
                "25/02/2019",
                "OTP"
        );

        mLessonListArray.add(lesson);


        lesson = new Lesson(
                2,
                "Lesson 6 vehicle",
                "Click here to more view",
                "25/02/2019",
                "OTP"
        );

        mLessonListArray.add(lesson);


        lesson = new Lesson(
                2,
                "Lesson 7 vehicle",
                "Click here to more view",
                "25/02/2019",
                "OTP"
        );

        mLessonListArray.add(lesson);
        return mLessonListArray;
    }

}
