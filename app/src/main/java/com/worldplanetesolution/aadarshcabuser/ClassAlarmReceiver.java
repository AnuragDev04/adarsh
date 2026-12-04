package com.worldplanetesolution.aadarshcabuser;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class ClassAlarmReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // Show the notification
        NotificationHelper.createNotification(context, "Class Reminder", "Your class starts in 15 minutes!");
    }
}
