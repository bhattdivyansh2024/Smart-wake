package com.example.smartwake;
import android.app.*;import android.content.*;import android.os.*;
public class AlarmScheduler {
 static void schedule(Context c,long at){
  AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
  Intent i=new Intent(c,AlarmReceiver.class);
  PendingIntent pi=PendingIntent.getBroadcast(c,1001,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  if(Build.VERSION.SDK_INT>=31 && !am.canScheduleExactAlarms()){
   Intent settings=new Intent(android.provider.Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);settings.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);c.startActivity(settings);return;
  }
  if(Build.VERSION.SDK_INT>=23)am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,pi);else am.setExact(AlarmManager.RTC_WAKEUP,at,pi);
 }
}
