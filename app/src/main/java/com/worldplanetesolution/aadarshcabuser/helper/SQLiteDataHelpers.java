package com.worldplanetesolution.aadarshcabuser.helper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;


import com.worldplanetesolution.aadarshcabuser.model.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class SQLiteDataHelpers extends SQLiteOpenHelper {

    private static final String TAG = SQLiteDataHelpers.class.getSimpleName();

    public static String DATABASE_QUESTION = "drivingseva.db";
    public static final int DATABASE_VERSION = 1;
    public static final String TABLE_QUESTION = "QuestionBank";
    public static final String TABLE_USER = "USER";

    public static final String KEY_ID = "id";
    public static final String QUESTION = "question";
    public static final String CHOICE1 = "choice1";
    public static final String CHOICE2 = "choice2";
    public static final String CHOICE3 = "choice3";
    public static final String ANSWER = "answer";

    // Login Table Columns names
    private static final String KEY_UD = "id";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_UID = "uid";
    private static final String KEY_CREATED_AT = "created_at";
    private static final String KEY_CONTACT = "contact";
    private static final String KEY_ADDRESS = "address";
    private static final String KEY_PROFILE = "icon";
    private static final String KEY_TYPE = "type";


    public static final String CREATE_TABLE_QUESTION = " CREATE TABLE "
            + TABLE_QUESTION + "(" + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," + QUESTION + " TEXT," +
            CHOICE1 + " TEXT," + CHOICE2 + " TEXT," + CHOICE3 + " TEXT," + ANSWER + " TEXT);";

    public static final String CREATE_LOGIN_TABLE = "CREATE TABLE " + TABLE_USER + "("
            + KEY_UD + " INTEGER PRIMARY KEY," + KEY_NAME + " TEXT,"
            + KEY_EMAIL + " TEXT UNIQUE,"
            + KEY_UID + " TEXT,"
            + KEY_CONTACT + " TEXT,"
            + KEY_ADDRESS + " TEXT,"
            + KEY_TYPE + " TEXT)";

    public SQLiteDataHelpers(Context context) {
        super(context, DATABASE_QUESTION, null, DATABASE_VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(CREATE_TABLE_QUESTION);
        sqLiteDatabase.execSQL(CREATE_LOGIN_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL(" DROP TABLE IF EXISTS " + CREATE_TABLE_QUESTION);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        onCreate(sqLiteDatabase);
    }

    public long addInitialQuestion(Question question) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(QUESTION, question.getQuestion());
        values.put(CHOICE1, question.getChoice(0));
        values.put(CHOICE2, question.getChoice(1));
        values.put(CHOICE3, question.getChoice(2));
        values.put(ANSWER, question.getAnswer());

        long insert = db.insert(TABLE_QUESTION, null, values);
        return insert;

    }

    public List<Question> getAllQuestionList() {

        List<Question> questionArrayList = new ArrayList<>();
        String selectQuery = " SELECT * FROM " + TABLE_QUESTION;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {

            do {

                Question question = new Question();
                String questText = cursor.getString(cursor.getColumnIndex(QUESTION));
                question.setQuestion(questText);

                String choice1 = cursor.getString(cursor.getColumnIndex(CHOICE1));
                question.setChoice(0, choice1);

                String choice2 = cursor.getString(cursor.getColumnIndex(CHOICE2));
                question.setChoice(1, choice2);

                String choice3 = cursor.getString(cursor.getColumnIndex(CHOICE3));
                question.setChoice(2, choice3);

                String questAnswer = cursor.getString(cursor.getColumnIndex(ANSWER));
                question.setAnswer(questAnswer);

                // adding questions to list
                questionArrayList.add(question);

            } while (cursor.moveToNext());
            Collections.shuffle(questionArrayList);
        }

        cursor.close();
        return questionArrayList;

    }

    /**
     * Storing user details in database
     */
    public void addUser(String name, String email, String uid, String contact, String address, String type) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_NAME, name); // Name
        values.put(KEY_EMAIL, email); // Email
        values.put(KEY_UID, uid); // uid
        values.put(KEY_CONTACT, contact); // contact
        values.put(KEY_ADDRESS, address); // address
        values.put(KEY_TYPE, type); // type

        // Inserting Row
        long id = db.insert(TABLE_USER, null, values);
        db.close(); // Closing database connection

        Log.d(TAG, "New user inserted into sqlite: " + id);
    }

    /**
     * Getting user data from database
     */


    public HashMap<String, String> getUserDetails() {
        HashMap<String, String> user = new HashMap<String, String>();
        String selectQuery = "SELECT  * FROM " + TABLE_USER;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        // Move to first row
        cursor.moveToFirst();
        if (cursor.getCount() > 0) {
            user.put("name", cursor.getString(1));
            user.put("email", cursor.getString(2));
            user.put("uid", cursor.getString(3));
            user.put("contact", cursor.getString(4));
            user.put("address", cursor.getString(5));
            user.put("type", cursor.getString(6));
        }
        cursor.close();
        db.close();
        // return user
        Log.d(TAG, "Fetching user from Sqlite: " + user.toString());

        return user;
    }

    /**
     * Re crate database Delete all tables and create them again
     */
    public void deleteUsers() {
        SQLiteDatabase db = this.getWritableDatabase();
        // Delete All Rows
        db.delete(TABLE_USER, null, null);
        db.close();
        Log.d(TAG, "Deleted all user info from sqlite");
    }


}
