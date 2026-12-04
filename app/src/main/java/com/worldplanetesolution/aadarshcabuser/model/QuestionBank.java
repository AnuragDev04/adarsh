package com.worldplanetesolution.aadarshcabuser.model;

import android.content.Context;


import com.worldplanetesolution.aadarshcabuser.helper.SQLiteDataHelpers;

import java.util.ArrayList;
import java.util.List;

public class QuestionBank {

    List<Question> mQuestions = new ArrayList<>();
    SQLiteDataHelpers quizDataBaseHelper;


    public int getLength() {
        return mQuestions.size();
    }

    public String getQuestion(int i) {
        return mQuestions.get(i).getQuestion();
    }

    public String getChoice(int index, int number) {
        return mQuestions.get(index).getChoice(number - 1);
    }

    public String getCorrectAnswer(int i) {
        return mQuestions.get(i).getAnswer();
    }

    public void initQuestions(Context context) {
        quizDataBaseHelper = new SQLiteDataHelpers(context);

        mQuestions = quizDataBaseHelper.getAllQuestionList();

        if (mQuestions.isEmpty()) {

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "Near a pedestrian crossing,when the pedestrians are waiting to cross the road, you should",
                            new String[]{"Sound horn and proceed", "Slow down, sound horn and pass", "Stop the vehicle and wait till the pedestrians cross the road and then proceed"},
                            "Stop the vehicle and wait till the pedestrians cross the road and then proceed"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "You are approaching a narrow bridge, another vehicle is about to enter the bridge from opposite side you should",
                            new String[]{"Increase the speed and try to cross the bridge as fast as possible", "Put on the head light and pass the bridge", "Wait till the other vehicle crosses the bridge and then proceed"},
                            "Wait till the other vehicle crosses the bridge and then proceed"
                    )
            );


            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "When a vehicle is involved in an accident causinginjury to any person",
                            new String[]{"Take the vehicle to the nearest police station and report the accident", "Stop the vehicle and report to the police station", "Take all reasonable steps to secure medical attention to the injured and report to the nearest police station within 24 hours"},
                            "Take all reasonable steps to secure medical attention to the injured and report to the nearest police station within 24 hours"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "On a road designated as one way",
                            new String[]{"Parking is prohibited", "Overtaking is prohibited", "Should not drive in reverse gear"},
                            "Should not drive in reverse gear"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "You can overtake a vehicle in front",
                            new String[]{"Through the right side of that vehicle", "Through the left side", "Through the left side, if the road is wide"},
                            "Through the right side of that vehicle"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "When a vehicle approaches an unguarded railway level crossing, before crossing it, the driver shall",
                            new String[]{"Stop the vehicle on the left side of the road, get down from the vehicle, go to the railway track, and train or trolley is coming from either side", "Sound horn and cross the track as fast as possible", "Wait till the train passes"},
                            "Stop the vehicle on the left side of the road, get down from the vehicle, go to the railway track, and train or trolley is coming from either side"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "How can you distinguish a transport vehicle.",
                            new String[]{"By looking at the tyre size", "By colour of the vehicle", "By looking at the number plate of the vehicle"},
                            "By looking at the number plate of the vehicle"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "Validity of learners licence",
                            new String[]{"Till the driving licence is obtained", "6 months", "30 days"},
                            "6 months"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "In a road without footpath, the pedestrians",
                            new String[]{"Should walk on the left side of the road", "Should walk on the right side of the road", "May walk on either side of the road"},
                            "Should walk on the right side of the road"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "Free passage should be given to the following types of vehicles",
                            new String[]{"Police vehicles", "Ambulance and fire service vehicles", "Express, Super Express buses"},
                            "Ambulance and fire service vehicles"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "Driver of a vehicle may overtake",
                            new String[]{"while driving down hill", "If the road is sufficiently wide", "When the driver of the vehicle in front shows the signal to overtake"},
                            "When the driver of the vehicle in front shows the signal to overtake"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "Driver of a motor vehicle shall drive through",
                            new String[]{"The right side of the road", "The left side of the road", "The Center of the road"},
                            "The left side of the road"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "When a Vehicle is parked on the road side during night",
                            new String[]{"The vehicle should be locked", "The person having licence to drive such a vehicle should be in the drivers seat", "The park light shall remain lit"},
                            "The park light shall remain lit"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "Fog lamps are used",
                            new String[]{"During night", "When there is mist", "When the opposite vehicle is not using dim light"},
                            "When there is mist"
                    )
            );

            quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "Zebra lines are meant for..",
                            new String[]{"stopping vehicle", "pedestrians crossing", "for giving preference to vehicle"},
                            "pedestrians crossing"
                    )
            );

        /*    quizDataBaseHelper.addInitialQuestion(
                    new Question(
                            "",
                            new String[]{"", "", ""}, ""
                    )
            );
*/
            mQuestions = quizDataBaseHelper.getAllQuestionList();


        }

    }
}
