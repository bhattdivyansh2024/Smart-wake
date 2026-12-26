package com.example.smartwake;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    int level=3;
    CheckBox math, steps, confirm, progressive, repeat;
    RadioGroup mode;
    TextView status;
    int dp(float n){return (int)(n*getResources().getDisplayMetrics().density);}
    TextView text(String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextColor(Color.WHITE);t.setTextSize(size);return t;}
    LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(dp(18),dp(14),dp(18),dp(14));l.setBackgroundColor(Color.rgb(21,29,51));return l;}
    void add(LinearLayout p, View v){LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=dp(10);p.addView(v,lp);}
    Button button(String s){Button b=new Button(this);b.setText(s);b.setAllCaps(false);return b;}
    @Override public void onCreate(Bundle b){super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(11,16,32)); getWindow().setNavigationBarColor(Color.rgb(11,16,32));
        ScrollView scroll=new ScrollView(this); LinearLayout page=new LinearLayout(this);page.setOrientation(1);page.setPadding(dp(18),dp(22),dp(18),dp(28));page.setBackgroundColor(Color.rgb(11,16,32));scroll.addView(page);setContentView(scroll);
        add(page,text("SMART WAKE",27)); add(page,text("Your quiet, personal wake-up assistant",14));
        LinearLayout alarm=column();add(page,alarm);add(alarm,text("Set your alarm",21));
        TimePicker picker=new TimePicker(this);picker.setIs24HourView(true);add(alarm,picker);
        EditText label=new EditText(this);label.setSingleLine(true);label.setHint("Alarm label (e.g. Wake up)");label.setTextColor(Color.WHITE);label.setHintTextColor(0xff9ba8c7);add(alarm,label);
        add(alarm,text("Vibration intensity",16));
        LinearLayout levels=new LinearLayout(this);
        for(int i=1;i<=5;i++){final int n=i;Button x=button(""+i);x.setOnClickListener(v->{level=n;Toast.makeText(this,"Vibration level "+n,Toast.LENGTH_SHORT).show();});levels.addView(x,new LinearLayout.LayoutParams(0,dp(48),1));}
        add(alarm,levels);
        Button test=button("Test vibration");test.setOnClickListener(v->Vibration.play(this,level,false));add(alarm,test);
        progressive=new CheckBox(this);progressive.setText("Gradually increase vibration");progressive.setTextColor(Color.WHITE);progressive.setChecked(true);add(alarm,progressive);
        repeat=new CheckBox(this);repeat.setText("Repeat vibration until dismissed");repeat.setTextColor(Color.WHITE);repeat.setChecked(true);add(alarm,repeat);
        Button save=button("Save alarm");save.setOnClickListener(v->{
            Calendar c=Calendar.getInstance();c.set(Calendar.HOUR_OF_DAY,picker.getHour());c.set(Calendar.MINUTE,picker.getMinute());c.set(Calendar.SECOND,0);c.set(Calendar.MILLISECOND,0);if(c.getTimeInMillis()<=System.currentTimeMillis())c.add(Calendar.DAY_OF_YEAR,1);
            getSharedPreferences("alarm",0).edit().putLong("time",c.getTimeInMillis()).putString("label",label.getText().toString()).putInt("level",level).putBoolean("progressive",progressive.isChecked()).putBoolean("repeat",repeat.isChecked()).putBoolean("math",math.isChecked()).putBoolean("steps",steps.isChecked()).putBoolean("confirm",confirm.isChecked()).putBoolean("all",mode.getCheckedRadioButtonId()==2).apply();
            AlarmScheduler.schedule(this,c.getTimeInMillis());status.setText("Alarm saved for "+c.getTime());Toast.makeText(this,"Alarm saved",Toast.LENGTH_LONG).show();
        });add(alarm,save);status=text("No alarm scheduled yet.",13);add(alarm,status);
        LinearLayout challenges=column();add(page,challenges);add(challenges,text("Wake-up challenges",21));
        math=check("Maths question");steps=check("Walking steps (30 steps)");confirm=check("I am awake confirmation");add(challenges,math);add(challenges,steps);add(challenges,confirm);math.setChecked(true);steps.setChecked(true);confirm.setChecked(true);
        mode=new RadioGroup(this);RadioButton any=new RadioButton(this);any.setText("Any one selected challenge");any.setTextColor(Color.WHITE);any.setId(1);RadioButton all=new RadioButton(this);all.setText("All selected challenges");all.setTextColor(Color.WHITE);all.setId(2);mode.addView(any);mode.addView(all);mode.check(2);add(challenges,mode);
        Button allow=button("Allow All – enable all challenges");allow.setOnClickListener(v->{math.setChecked(true);steps.setChecked(true);confirm.setChecked(true);mode.check(2);});add(challenges,allow);
        add(page,text("Note: Android may limit vibration strength. Allow exact alarms and notifications when prompted in system settings. Test your alarm before relying on it.",12));
        if(Build.VERSION.SDK_INT>=33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=android.content.pm.PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},9);
        if(Build.VERSION.SDK_INT>=29 && checkSelfPermission("android.permission.ACTIVITY_RECOGNITION")!=android.content.pm.PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{"android.permission.ACTIVITY_RECOGNITION"},10);
    }
    CheckBox check(String s){CheckBox c=new CheckBox(this);c.setText(s);c.setTextColor(Color.WHITE);return c;}
}
