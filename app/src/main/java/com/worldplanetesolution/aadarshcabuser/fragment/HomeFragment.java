package com.worldplanetesolution.aadarshcabuser.fragment;


import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.fragment.student.DiscoverFragment;
import com.worldplanetesolution.aadarshcabuser.fragment.student.NotificationFragment;


/**
 * A simple {@link Fragment} subclass.
 */

public class HomeFragment extends Fragment implements BottomNavigationView.OnNavigationItemSelectedListener {


    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        //getting bottom navigation view and attaching the listener
        BottomNavigationView navigation = view.findViewById(R.id.bottom_navigation);
        navigation.setOnNavigationItemSelectedListener(this);

        getFragmentManager()
                .beginTransaction()
                .replace(R.id.host_container, new DiscoverFragment())
                .commit();

        return view;
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment fragment = null;
        int id = item.getItemId();
        if (id == R.id.action_discover) {
            fragment = new DiscoverFragment();
        } else if (id == R.id.action_notification) {
            fragment = new NotificationFragment();
        } else if (id == R.id.action_account) {
            fragment = new AccountFragment();
        }
        return loadFragment(fragment);
    }
    private boolean loadFragment(Fragment fragment) {
        //switching fragment
        if (fragment != null) {
            getFragmentManager()
                    .beginTransaction()
                    .replace(R.id.host_container, fragment)
                    .commit();
            return true;
        }
        return false;
    }
}
