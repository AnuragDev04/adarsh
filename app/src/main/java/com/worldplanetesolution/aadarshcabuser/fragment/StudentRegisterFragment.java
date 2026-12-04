package com.worldplanetesolution.aadarshcabuser.fragment;


import android.app.DatePickerDialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.fragment.student.DiscoverFragment;
import com.worldplanetesolution.aadarshcabuser.fragment.student.TearmAndConditionFragment;

import java.util.Calendar;

/**
 * A simple {@link Fragment} subclass.
 */
public class StudentRegisterFragment extends Fragment {

    private Toolbar toolbar;
    private int mYear, mMonth, mDay, mHour, mMinute;
    private EditText etDate, mAgeCalculator;
    private TextView textViewTP;
    private ImageView ivCalender;
    private Button mRegister;

    public StudentRegisterFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_student_register, container, false);


      /*  toolbar = (Toolbar) view.findViewById(R.id.tool_bar);
        AppCompatActivity activity = (AppCompatActivity) view.getContext();
        activity.setSupportActionBar(toolbar);
        toolbar.setTitle("Register");*/

        mRegister = (Button) view.findViewById(R.id.btnRrgister);
        etDate = (EditText) view.findViewById(R.id.etDate);
        ivCalender = (ImageView) view.findViewById(R.id.ivCalender);
        mAgeCalculator = (EditText) view.findViewById(R.id.day);
        textViewTP = (TextView) view.findViewById(R.id.textViewTP);


        AppCompatActivity activity = (AppCompatActivity) view.getContext();
        toolbar = (Toolbar) activity.findViewById(R.id.toolbar);
        toolbar.setVisibility(View.GONE);

        textViewTP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // startActivity(new Intent(getContext(), TearmAndCondition.class));
                getFragmentManager().beginTransaction()
                        .replace(R.id.student_container, new TearmAndConditionFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        ivCalender.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get Current Date
                final Calendar c = Calendar.getInstance();
                mYear = c.get(Calendar.YEAR);
                mMonth = c.get(Calendar.MONTH);
                mDay = c.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(),
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {

                                etDate.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year);
                                mAgeCalculator.setText(getAge(year, (monthOfYear + 1), dayOfMonth));
                            }
                        }, mYear, mMonth, mDay);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();
            }
        });

        mRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                getFragmentManager().beginTransaction()
                        .replace(R.id.student_container, new DiscoverFragment())
                        .commit();
            }
        });
        return view;
    }

    private String getAge(int year, int month, int day) {
        Calendar dob = Calendar.getInstance();
        Calendar today = Calendar.getInstance();
        dob.set(year, month, day);
        int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < dob.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }
        Integer ageInt = new Integer(age);
        String ageS = ageInt.toString();


        if (age < 18) {
            etDate.setText("");
            mAgeCalculator.setText("");
            etDate.setHint("Date Of Birth");
            Toast.makeText(getContext(), "User Restricted", Toast.LENGTH_SHORT).show();

        } else {

            Toast.makeText(getContext(), "Welcome User", Toast.LENGTH_SHORT).show();
        }

        return ageS;
    }

    /**
     * calculates age from birth date
     *
     * @param selectedMilli
     */
  /*  private void getAge(long selectedMilli) {
        Date dateOfBirth = new Date(selectedMilli);
        Calendar dob = Calendar.getInstance();
        dob.setTime(dateOfBirth);
        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
        if (today.get(Calendar.MONTH) < dob.get(Calendar.MONTH)) {
            age--;
        } else if (today.get(Calendar.MONTH) == dob.get(Calendar.MONTH)
                && today.get(Calendar.DAY_OF_MONTH) < dob
                .get(Calendar.DAY_OF_MONTH)) {
            age--;
        }

        if (age < 18) {
            //do something
        } else {

        }

        String str_age = age + "";
        Log.d("", getClass().getSimpleName() + ": Age in year= " + age);
    }*/
}
