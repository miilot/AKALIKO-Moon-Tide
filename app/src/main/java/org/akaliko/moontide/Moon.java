package org.akaliko.moontide;
import android.appwidget.*; import android.content.*; import android.widget.*;
public class Moon extends AppWidgetProvider {
public void onUpdate(Context c, AppWidgetManager m,int[] ids){ double age=((System.currentTimeMillis()/86400000.0-10962.7597)%29.530588853+29.530588853)%29.530588853; int pct=(int)Math.round(50*(1-Math.cos(2*Math.PI*age/29.530588853))); String[] phases={"New","Waxing crescent","First quarter","Waxing gibbous","Full","Waning gibbous","Last quarter","Waning crescent"}; for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);v.setTextViewText(R.id.value,"MOON\n"+phases[(int)Math.round(age/29.530588853*8)%8]+"\n"+pct+"% (est.)");m.updateAppWidget(id,v);}}
public void onAppWidgetOptionsChanged(Context c,AppWidgetManager m,int id,android.os.Bundle b){onUpdate(c,m,new int[]{id});}
}