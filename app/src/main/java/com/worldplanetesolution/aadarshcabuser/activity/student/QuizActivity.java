package com.worldplanetesolution.aadarshcabuser.activity.student;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.CountDownTimer;

import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.bumptech.glide.Glide;
import com.worldplanetesolution.aadarshcabuser.R;


import com.worldplanetesolution.aadarshcabuser.model.QuizModel;
import com.worldplanetesolution.aadarshcabuser.utils.AppController;
import com.worldplanetesolution.aadarshcabuser.utils.Contract;
import com.worldplanetesolution.aadarshcabuser.utils.ScoreAlertDialogFragment;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

public class QuizActivity extends AppCompatActivity {

    private TextView nQuestionCount, nQuestion, nTime, nCorrectAns, nWrongAns;
    private ImageView nImage;
    private Button nPrevious, nNext;
    private int mScore = 0;
    private int QuestionNumber;
    public static final String URL = Contract.QUIZ;
    public static final String TAG = QuizActivity.class.getCanonicalName();
    private ArrayList<QuizModel> arrayList = new ArrayList<>();

    private String mAnswer;
    private Boolean isAnswered = false;
    private LinearLayout nResultDisplay;

    public static final int COUNTDOWN_IN_MILLS = 30000;
    private CountDownTimer mCountDownTimer;
    private long timeLeftInMillis;

    private RadioGroup nOptionGroup;
    private RadioButton nOptionOne, nOptionTwo, nOptionThree,nOptionFour;

    QuizModel quizModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        getData();

        nQuestionCount = (TextView) findViewById(R.id.question_counter);
        nQuestion = (TextView) findViewById(R.id.question_);
        nTime = (TextView) findViewById(R.id._timeclock);

        nOptionGroup = (RadioGroup) findViewById(R.id.optionsGroup);
        nOptionOne = (RadioButton) findViewById(R.id.option1);
        nOptionTwo = (RadioButton) findViewById(R.id.option2);
        nOptionThree = (RadioButton) findViewById(R.id.option3);
        nOptionFour=(RadioButton) findViewById(R.id.option4);

        nCorrectAns = (TextView) findViewById(R.id.correct);
        nWrongAns = (TextView) findViewById(R.id.wrong);

        nImage = (ImageView) findViewById(R.id.image_option);
        nPrevious = (Button) findViewById(R.id.previous_Question);
        nNext = (Button) findViewById(R.id.next_question);

        nResultDisplay = (LinearLayout) findViewById(R.id.anssers);


        nOptionGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @SuppressLint("ResourceType")
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int checkedId) {
                RadioButton nOptionChecked = (RadioButton) radioGroup.findViewById(checkedId);
                //   int result = nOptionGroup.indexOfChild(nOptionChecked);
                //   Log.d("index", "onCheckedChanged: " + result);
                if (null != nOptionChecked && checkedId > -1) {
                    if (nOptionOne.isChecked() || nOptionTwo.isChecked() || nOptionThree.isChecked()||nOptionFour.isChecked()) {
                        if (nOptionChecked.getText().equals(mAnswer)) {
                            if (nOptionGroup.getCheckedRadioButtonId() == nOptionChecked.getId()) {
                                nOptionChecked.setTextColor(getResources().getColor(android.R.color.white));
                                nOptionChecked.setBackgroundColor(getResources().getColor(android.R.color.holo_green_dark));
                            }
                            isAnswered = true;
                            mScore = mScore + 1;
                            UpdateScore(mScore);
                        } else {
                            isAnswered = true;
                            nOptionChecked.setTextColor(getResources().getColor(android.R.color.white));
                            nOptionChecked.setBackgroundColor(getResources().getColor(android.R.color.holo_red_dark));
                        }

                    }

                }

                for (int i = 0; i < nOptionGroup.getChildCount(); i++) {
                    nOptionGroup.getChildAt(i).setEnabled(false);
                }
            }
        });

        nNext.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(final View view) {

                RadioButton radioButton = (RadioButton)
                        nOptionGroup.findViewById(nOptionGroup.getCheckedRadioButtonId());
                int check = nOptionGroup.getCheckedRadioButtonId();

                if (QuestionNumber < arrayList.size()) {
                    if (check > -1) {
                        onClear(view);
                        radioButton.setTextColor(getResources().getColor(android.R.color.black));
                        radioButton.setBackgroundColor(getResources().getColor(android.R.color.transparent));
                        for (int i = 0; i < nOptionGroup.getChildCount(); i++) {
                            nOptionGroup.getChildAt(i).setEnabled(true);
                        }
                        UpdateQuestion();
                        UpdateScore(mScore);
                    }
                } else {

                    nNext.setText("Result");
                    nResultDisplay.setVisibility(View.VISIBLE);
                    //  int mCalculate = mQuestionBank.getLength();
                    nCorrectAns.setText(String.valueOf(quizModel.getmScore()));
                    nWrongAns.setText(String.valueOf((arrayList.size()) - quizModel.getmScore()));
                    //  showAlertDialog();
                }

                nPrevious.setAlpha(1);

            }
        });
        nPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                QuestionNumber = QuestionNumber - 2;
                if (QuestionNumber > 0) {
                    nQuestionCount.setText("" + (QuestionNumber) + "/" + (arrayList.size()));
                    Log.i(TAG, "fromPrevious: " + (QuestionNumber));
                    nQuestion.setText(arrayList.get(QuestionNumber).getQuestion());
                    try {
                        nOptionOne.setText("" + arrayList.get(QuestionNumber).getOption().get(0));
                        nOptionTwo.setText("" + arrayList.get(QuestionNumber).getOption().get(1));
                        nOptionThree.setText("" + arrayList.get(QuestionNumber).getOption().get(2));
                        nOptionFour.setText("" +arrayList.get(QuestionNumber).getOption().get(3));
                        if (!arrayList.get(QuestionNumber).getImage().isEmpty()) {
                            nImage.setVisibility(View.VISIBLE);
                            Glide.with(QuizActivity.this).
                                    load((arrayList.get(QuestionNumber).getQuestionimage_path() + arrayList.get(QuestionNumber).getImage()))
                                    .into(nImage);
                        }

                        mAnswer = arrayList.get(QuestionNumber).getAnswer();

                        QuestionNumber++;
                        mScore = mScore - 1;
                        quizModel = new QuizModel(mScore);
                        isAnswered = false;

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }


/*
            timeLeftInMillis = COUNTDOWN_IN_MILLS;
            startCountDown();*/
                }
                if (QuestionNumber == 0) {
                    Log.i(TAG, "fromPrevious: 0 " + (QuestionNumber));

                    nQuestion.setText(arrayList.get(QuestionNumber).getQuestion());
                    try {
                        nOptionOne.setText("" + arrayList.get(QuestionNumber).getOption().get(0));
                        nOptionTwo.setText("" + arrayList.get(QuestionNumber).getOption().get(1));
                        nOptionThree.setText("" + arrayList.get(QuestionNumber).getOption().get(2));
                        nOptionFour.setText("" + arrayList.get(QuestionNumber).getOption().get(3));

                        if (!arrayList.get(QuestionNumber).getImage().isEmpty()) {
                            nImage.setVisibility(View.VISIBLE);
                            Glide.with(QuizActivity.this).
                                    load((arrayList.get(QuestionNumber).getQuestionimage_path() + arrayList.get(QuestionNumber).getImage()))
                                    .into(nImage);
                        }
                        mAnswer = arrayList.get(QuestionNumber).getAnswer();
                        isAnswered = false;
                        mScore = mScore - 1;
                        quizModel = new QuizModel(mScore);

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }


                }
                if (QuestionNumber < 0) {
                    Log.i(TAG, "onClick: less");
                    QuestionNumber = 1;
                    nPrevious.setAlpha(0.45f);
                }


            }
        });

    }

    private void showAlertDialog() {
        int mCalculate = arrayList.size();
        Bundle args = new Bundle();
        args.putString("correct", String.valueOf(mScore));
        args.putString("wrong", String.valueOf(mCalculate - mScore));
        FragmentManager fm = getSupportFragmentManager();
        ScoreAlertDialogFragment alertDialog = ScoreAlertDialogFragment.newInstance("Result");
        alertDialog.setArguments(args);
        alertDialog.show(fm, "Result");
        alertDialog.setCancelable(false);

    }


    public void onClear(View view) {
        nOptionGroup.clearCheck();
    }

    private void UpdateScore(int point) {
        quizModel = new QuizModel(point);
        nQuestionCount.setText("" + (QuestionNumber) + "/" + (arrayList.size()));
        //    nCorrectAns.setText(String.valueOf(mScore));
    }

    private void UpdateQuestion() {
        Log.i(TAG, "UpdateQuestion: " + QuestionNumber);
        if (QuestionNumber < arrayList.size()) {
            nQuestion.setText(arrayList.get(QuestionNumber).getQuestion());
            try {
                nOptionOne.setText("" + arrayList.get(QuestionNumber).getOption().get(0));
                nOptionTwo.setText("" + arrayList.get(QuestionNumber).getOption().get(1));
                nOptionThree.setText("" + arrayList.get(QuestionNumber).getOption().get(2));
                nOptionFour.setText("" + arrayList.get(QuestionNumber).getOption().get(3));
                if (!arrayList.get(QuestionNumber).getImage().isEmpty()) {
                    nImage.setVisibility(View.VISIBLE);
                    Glide.with(QuizActivity.this).
                            load((arrayList.get(QuestionNumber).getQuestionimage_path() + arrayList.get(QuestionNumber).getImage()))
                            .into(nImage);
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }

            mAnswer = arrayList.get(QuestionNumber).getAnswer();
            QuestionNumber++;
            isAnswered = false;
/*
            timeLeftInMillis = COUNTDOWN_IN_MILLS;
            startCountDown();*/
        }


    }

    private void startCountDown() {

        mCountDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long l) {
                timeLeftInMillis = l;
                updateCountDown();
            }

            @Override
            public void onFinish() {
                timeLeftInMillis = 0;
                UpdateQuestion();
                UpdateScore(mScore);
            }
        }.start();
    }

    private void updateCountDown() {

        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;

        String timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        nTime.setText(timeFormatted + " sec");
        if (timeLeftInMillis < 10000) {
            nTime.setTextColor(Color.RED);
        } else {
            nTime.setTextColor(Color.GREEN);
        }
    }

    public void resetQuestion(View view) {
        finish();
        startActivity(getIntent());
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    private void getData() {
        JsonObjectRequest jsonRequest = new JsonObjectRequest(
                Request.Method.POST,
                URL,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            if (response.getString("success").contains("1")) {
                                manageData(response);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(QuizActivity.this, "" + error, Toast.LENGTH_SHORT).show();
            }
        });

        AppController.getInstance(this).addToRequest(jsonRequest);
    }

    private void manageData(JSONObject response) {
        try {
            arrayList.clear();
            JSONArray ListArray = response.getJSONArray("Data");
            Log.i(TAG, "manageData: " + response);
            for (int i = 0; i < ListArray.length(); i++) {
                JSONObject list = ListArray.getJSONObject(i);
                JSONArray option = list.getJSONArray("option");
                QuizModel quizModel = new QuizModel(
                        response.getString("questionimage_path"),
                        list.getString("question"),
                        list.getString("image"),
                        list.getString("answer"),
                        option,
                        0
                );
                arrayList.add(quizModel);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        //   nQuestionCount.setText(QuestionNumber + "/" + (arrayList.size()));

        UpdateQuestion();

        UpdateScore(mScore);

    }


}
