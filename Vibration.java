package com.example.smartwake;
import android.content.*;import android.os.*;
public class Vibration {
 static void play(Context c,int level,boolean progressive){
  Vibrator v=(Vibrator)c.getSystemService(Context.VIBRATOR_SERVICE);if(v==null||!v.hasVibrator())return;
  long unit=80L+level*75L;long[] p=progressive?new long[]{0,unit,100,unit*2,100,unit*3}:new long[]{0,unit,100,unit,100,unit};
  if(Build.VERSION.SDK_INT>=26)v.vibrate(VibrationEffect.createWaveform(p,0));else v.vibrate(p,0);
 }
}
