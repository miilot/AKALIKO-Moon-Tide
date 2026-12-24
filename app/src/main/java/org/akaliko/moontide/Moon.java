package org.akaliko.moontide;
import android.graphics.*;import android.appwidget.*;import android.content.*;import android.widget.*;import android.os.Bundle;
public class Moon extends AppWidgetProvider {
public void onUpdate(Context c,AppWidgetManager m,int[] ids){for(int id:ids){
Bundle o=m.getAppWidgetOptions(id);int w=Math.max(80,Math.min(600,o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH,150))),h=Math.max(80,Math.min(600,o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT,240)));
Bitmap b=Bitmap.createBitmap(w*2,h*2,Bitmap.Config.ARGB_8888);Canvas cv=new Canvas(b);cv.scale(2,2);Paint p=new Paint(3);p.setColor((c.getSharedPreferences("widget",0).getInt("alpha"+id,255)<<24)|0x191919);cv.drawRoundRect(0,0,w,h,Math.min(w,h)*.14f,Math.min(w,h)*.14f,p);
double age=((System.currentTimeMillis()/86400000.0-10962.7597)%29.530588853+29.530588853)%29.530588853,phase=2*Math.PI*age/29.530588853;int pct=(int)Math.round(50*(1-Math.cos(phase)));
String[] names={"New Moon","Waxing Crescent","First Quarter","Waxing Gibbous","Full Moon","Waning Gibbous","Last Quarter","Waning Crescent"};String name=names[(int)Math.round(age/29.530588853*8)%8];
float s=Math.min(w,h);p.setTextAlign(Paint.Align.CENTER);p.setColor(0xffbbbbbb);p.setTextSize(Math.min(s*.085f,h*.09f));cv.drawText("MOON PHASE",w/2f,h*.12f,p);
float radius=Math.min(w*.27f,h*.18f);for(int y=-10;y<=10;y++)for(int x=-10;x<=10;x++){if(x*x+y*y>100)continue;double z=Math.sqrt(100-x*x-y*y);p.setColor(x*Math.sin(phase)-z*Math.cos(phase)>0?Color.WHITE:0xff454545);cv.drawCircle(w/2f+x*radius/10,h*.37f+y*radius/10,radius*.036f,p);}
p.setColor(Color.WHITE);p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));p.setTextSize(Math.min(s*.13f,h*.12f));if(p.measureText(name)>w*.84f)p.setTextSize(p.getTextSize()*w*.84f/p.measureText(name));cv.drawText(name,w/2f,h*.73f,p);p.setTypeface(Typeface.DEFAULT);p.setColor(0xffbbbbbb);p.setTextSize(Math.min(s*.085f,h*.09f));cv.drawText("Illumination "+pct+"%",w/2f,h*.90f,p);
RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);v.setImageViewBitmap(R.id.graphic,b);v.setViewVisibility(R.id.value,8);Intent i=new Intent(c,Settings.class);i.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,id);v.setOnClickPendingIntent(R.id.graphic,android.app.PendingIntent.getActivity(c,id,i,android.app.PendingIntent.FLAG_UPDATE_CURRENT|android.app.PendingIntent.FLAG_IMMUTABLE));m.updateAppWidget(id,v);}}
public void onAppWidgetOptionsChanged(Context c,AppWidgetManager m,int id,Bundle b){onUpdate(c,m,new int[]{id});}
}