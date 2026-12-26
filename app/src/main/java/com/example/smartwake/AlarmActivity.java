package com.example.smartwake;
import android.app.*;import android.os.*;import android.content.*;import android.graphics.Color;import android.view.*;import android.widget.*;
public class AlarmActivity extends Activity {
 CheckBox math,steps,confirm;RadioGroup mode;TextView msg;Vibrator vibrator;int done=0;long stepStart=0;
 int dp(int x){return (int)(x*getResources().getDisplayMetrics().density);}
 void add(LinearLayout l,View v){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(12);l.addView(v,p);}
 Button btn(String s){Button b=new Button(this);b.setText(s);b.setAllCaps(false);return b;}
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags( android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON|android.view.WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED|android.view.WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
  getWindow().setStatusBarColor(Color.rgb(11,16,32));LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(22),dp(36),dp(22),dp(24));root.setBackgroundColor(Color.rgb(11,16,32));setContentView(root);
  TextView title=new TextView(this);title.setText("TIME TO WAKE UP");title.setTextSize(27);title.setTextColor(Color.WHITE);add(root,title);
  msg=new TextView(this);msg.setText("Complete your wake-up challenge.");msg.setTextColor(0xffaab6d5);add(root,msg);
  android.content.SharedPreferences p=getSharedPreferences("alarm",0);boolean m=p.getBoolean("math",true),s=p.getBoolean("steps",true),c=p.getBoolean("confirm",true);
  math=new CheckBox(this);math.setText("Maths challenge");math.setTextColor(Color.WHITE);math.setChecked(m);add(root,math);
  steps=new CheckBox(this);steps.setText("Walking steps challenge");steps.setTextColor(Color.WHITE);steps.setChecked(s);add(root,steps);
  confirm=new CheckBox(this);confirm.setText("Confirmation challenge");confirm.setTextColor(Color.WHITE);confirm.setChecked(c);add(root,confirm);
  mode=new RadioGroup(this);RadioButton any=new RadioButton(this);any.setText("Any one");any.setTextColor(Color.WHITE);any.setId(1);RadioButton all=new RadioButton(this);all.setText("All selected");all.setTextColor(Color.WHITE);all.setId(2);mode.addView(any);mode.addView(all);mode.check(p.getBoolean("all",true)?2:1);add(root,mode);
  if(m){Button q=btn("Solve: 8 × 7 = ?");q.setOnClickListener(v->{EditText e=new EditText(this);e.setInputType(2);new AlertDialog.Builder(this).setTitle("Maths challenge").setView(e).setPositiveButton("Check",(d,w)->{if("56".equals(e.getText().toString())){math.setChecked(false);checkDone();}else Toast.makeText(this,"Try again",0).show();}).show();});add(root,q);}
  if(s){Button walk=btn("Complete 30-second walking challenge");walk.setOnClickListener(v->{walk.setEnabled(false);msg.setText("Walk for 30 seconds, then tap confirmation.");new Handler().postDelayed(()->{steps.setChecked(false);walk.setText("Walking challenge complete");walk.setEnabled(true);checkDone();},30000);});add(root,walk);}
  if(c){Button yes=btn("I am awake");yes.setOnClickListener(v->{confirm.setChecked(false);checkDone();});add(root,yes);}
  Button stop=btn("Dismiss alarm");stop.setOnClickListener(v->{if(allowed()){if(vibrator!=null)vibrator.cancel();finish();}else Toast.makeText(this,"Complete the required challenges first.",Toast.LENGTH_SHORT).show();});add(root,stop);
  vibrator=(Vibrator)getSystemService(VIBRATOR_SERVICE);int level=p.getInt("level",3);Vibration.play(this,level,p.getBoolean("progressive",true));
  new Handler().postDelayed(new Runnable(){public void run(){if(!isFinishing()&&p.getBoolean("repeat",true)){Vibration.play(AlarmActivity.this,level,p.getBoolean("progressive",true));new Handler().postDelayed(this,12000);}}},12000);
 }
 boolean allowed(){boolean a=math.isChecked()||steps.isChecked()||confirm.isChecked();boolean all=mode.getCheckedRadioButtonId()==2;return all?!a:a;}
 void checkDone(){msg.setText(allowed()?"Challenges complete. You can dismiss the alarm.":"Keep going — finish the selected challenges.");}
 @Override protected void onDestroy(){if(vibrator!=null)vibrator.cancel();super.onDestroy();}
}
