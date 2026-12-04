package com.worldplanetesolution.aadarshcabuser.fragment.student;


import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.worldplanetesolution.aadarshcabuser.R;

public class MyClassesFragment extends Fragment {

    private Toolbar toolbar;
    String instructorId;

    public MyClassesFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_schedule, container, false);

        AppCompatActivity activity = (AppCompatActivity) view.getContext();
        toolbar = (Toolbar) activity.findViewById(R.id.toolbar);
        toolbar.setVisibility(View.GONE);

        TabLayout tabLayout = view.findViewById(R.id.tabs);
        tabLayout.addTab(tabLayout.newTab().setText("On Road Driving"));
        tabLayout.addTab(tabLayout.newTab().setText("Simulator Machine"));

        SharedPreferences preferences = this.getActivity().getSharedPreferences("instructor_id", Context.MODE_PRIVATE);

        instructorId = preferences.getString("Instructorid", instructorId);
        Log.d("InstructorMyclass",instructorId);


        final ViewPager viewPager = view.findViewById(R.id.viewpager);
        final MyClassesFragment.ScheduleFragmentViewAdapter adapter = new MyClassesFragment.ScheduleFragmentViewAdapter(getFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(adapter);
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));


        tabLayout.addOnTabSelectedListener(new TabLayout.BaseOnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });


        return view;
    }

    class ScheduleFragmentViewAdapter extends FragmentStatePagerAdapter {

        int mNoOfTabs;

        public ScheduleFragmentViewAdapter(FragmentManager fm, int NumberOfTabs) {
            super(fm);
            this.mNoOfTabs = NumberOfTabs;
        }

        @Override
        public Fragment getItem(int position) {
            switch (position) {
                case 0:
                 /*   ClassesFragment shortTermFragment = new ClassesFragment();
                    return shortTermFragment;*/

                    FullCourseFragment fullCourseFragment = new FullCourseFragment();
                    return fullCourseFragment;
                case 1:
                    SimulatorMachineFragment simulatorMachineFragment = new SimulatorMachineFragment();
                    return simulatorMachineFragment;
                    default:
                    return null;
            }
        }

        @Override
        public int getCount() {
            return mNoOfTabs;
        }
    }
}
