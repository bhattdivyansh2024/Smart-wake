package com.example.smartwake;
import android.content.*;import android.os.*;
public class BootReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context c,Intent i){
  if(Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())){
   long at=c.getSharedPreferences("alarm",0).getLong("time",0);
   if(at>System.currentTimeMillis())AlarmScheduler.schedule(c,at);
  }
 }
}
