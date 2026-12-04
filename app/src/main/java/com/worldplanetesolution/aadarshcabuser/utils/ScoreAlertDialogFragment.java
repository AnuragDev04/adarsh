package com.worldplanetesolution.aadarshcabuser.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.worldplanetesolution.aadarshcabuser.R;
import com.worldplanetesolution.aadarshcabuser.activity.student.QuizActivity;


public class ScoreAlertDialogFragment extends DialogFragment {


    private String correctAnswer;
    private String wrongAnswer;

    private TextView nTextCorrect, nTextWrong, nTextStatus, nTextMessage;
    private Button nButtonHome, nButtonScore;
    private ImageView nStatusIcon;
    Context context;

    public ScoreAlertDialogFragment() {
        // Empty constructor required for DialogFragment
    }

    public static ScoreAlertDialogFragment newInstance(String title) {
        ScoreAlertDialogFragment frag = new ScoreAlertDialogFragment();
        Bundle args = new Bundle();
        args.putString("title", title);
        frag.setArguments(args);
        return frag;
    }
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        super.onCreateView(inflater, container, savedInstanceState);
        View view = inflater.inflate(R.layout.high_score_alert_dialog, container, false);


        nTextCorrect = (TextView) view.findViewById(R.id.correct);
        nTextWrong = (TextView) view.findViewById(R.id.wrong);
        nTextStatus = (TextView) view.findViewById(R.id.status);
        nTextMessage = (TextView) view.findViewById(R.id.message_);
        nButtonHome = (Button) view.findViewById(R.id.btn_home);
        nStatusIcon = (ImageView) view.findViewById(R.id.status_icon);

        if (getArguments() != null) {

            correctAnswer = getArguments().getString("correct");
            wrongAnswer = getArguments().getString("wrong");

            nTextCorrect.setText(correctAnswer);
            nTextWrong.setText(wrongAnswer);

            int mCast = Integer.parseInt(correctAnswer);
            if (mCast >= 9) {

                nTextStatus.setText("Congratulations");
                nTextStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                nTextMessage.setText(getString(R.string.txt_success));
                nStatusIcon.setImageResource(R.drawable.ic_smile);

            } else {
                nTextStatus.setText("Failed");
                nTextStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                nTextMessage.setText(getString(R.string.txt_failed));
                nStatusIcon.setImageResource(R.drawable.ic_thinking);

            }
        }

        nButtonHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(getContext(), QuizActivity.class);
                startActivity(intent);

                // dismiss();
            }
        });
        return view;


    }
}
