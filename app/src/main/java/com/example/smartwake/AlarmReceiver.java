package com.example.smartwake;
import android.content.*;import android.os.*;import android.app.*;
public class AlarmReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context c,Intent i){
  Intent a=new Intent(c,AlarmActivity.class);a.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
  try{c.startActivity(a);}catch(Exception e){}
 }
}
