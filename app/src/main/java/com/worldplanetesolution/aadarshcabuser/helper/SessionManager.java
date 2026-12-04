package com.worldplanetesolution.aadarshcabuser.helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.util.Log;

import com.worldplanetesolution.aadarshcabuser.model.Data;
import com.worldplanetesolution.aadarshcabuser.model.Student;

public class SessionManager {


    //the constants
    private static final String KEY_USERNAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_ID = "id";
    private static final String KEY_ADDRESS = "address";
    private static final String KEY_PROFILE = "profile";
    private static final String KEY_MOBILE = "mobile";

    // LogCat tag
    private static String TAG = SessionManager.class.getSimpleName();

    // Shared Preferences
    SharedPreferences pref;

    private static SessionManager mInstance;

    Editor editor;
    Context _context;

    // Shared pref mode
    int PRIVATE_MODE = 0;

    // Shared preferences file name
    private static final String PREF_NAME = "driving_seva";
    private static final String KEY_IS_LOGGEDIN = "isLoggedIn";
    private static final String KEY_IS_INSTRUCTOR = "isLoggedIn";
    private static final String KEY_IS_GENREAL = "isLoggedIn";

    public SessionManager(Context context) {
        this._context = context;
        pref = _context.getSharedPreferences(PREF_NAME, PRIVATE_MODE);
        editor = pref.edit();
        //  editor.apply();
    }

    public static synchronized SessionManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new SessionManager(context);
        }
        return mInstance;
    }


    //this method will store the user data in shared preferences
    public void userLogin(Data user) {
        editor = pref.edit();
        editor.putString(KEY_ID, user.getUserId());
        editor.putString(KEY_USERNAME, user.getName());
        editor.putString(KEY_EMAIL, user.getEmailId());
        editor.putString(KEY_MOBILE, user.getMobileNo());
        editor.putString(KEY_ADDRESS, user.getAddress());
        editor.putString(KEY_PROFILE, user.getProfileImage());
        editor.apply();
    }


    public void student_login_done() {
        editor = pref.edit();
        editor.putString("isLogin", "Done");
        editor.commit();
        editor.apply();

    }


    //this method will give the logged in user
    public Data getUser() {
        return new Data(
                pref.getString(KEY_ID, null),
                pref.getString(KEY_USERNAME, null),
                pref.getString(KEY_EMAIL, null),
                pref.getString(KEY_MOBILE, null),
                pref.getString(KEY_ADDRESS, null),
                pref.getString(KEY_PROFILE, null)
        );
    }

    //this method will logout the user
    public void logout() {
        Editor editor = pref.edit();
        editor.clear();
        editor.apply();
        editor.commit();
    }

    public void setLogin(boolean isLoggedIn) {
        editor.putBoolean(KEY_IS_LOGGEDIN, isLoggedIn);
        // commit changes
        editor.commit();

        //  Log.d(TAG, "User login session modified!");
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGEDIN, false);
    }

    public void setInstructorLogin(boolean isLoggedIn) {
        editor.putBoolean(KEY_IS_INSTRUCTOR, isLoggedIn);
        // commit changes
        editor.commit();

        //  Log.d(TAG, "User login session modified!");
    }

    public boolean isInstructorLoggedIn() {
        return pref.getBoolean(KEY_IS_INSTRUCTOR, false);
    }
}