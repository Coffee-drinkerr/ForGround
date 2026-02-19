package com.example.forground;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import androidx.core.app.NotificationCompat;

public class ForegroundService extends Service {



    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Notification notification=new NotificationCompat.Builder(this,"1")
                .setContentTitle("M")
                .setContentText("salam alikum")
                .setSmallIcon(R.drawable.ic_launcher_background)
                .build();
        startForeground(1,notification);
        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}