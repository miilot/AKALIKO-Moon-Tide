package org.akaliko.moontide;
import android.appwidget.*; import android.content.*; import android.widget.*; import android.graphics.*;
public class Tide extends AppWidgetProvider {
public void onUpdate(Context c,AppWidgetManager m,int[] ids){for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget); Bitmap b=Bitmap.createBitmap(320,160,Bitmap.Config.ARGB_8888); Canvas cv=new Canvas(b); Paint p=new Paint(3);p.setColor(0xff888888);for(int x=20;x<310;x+=12)cv.drawCircle(x,80,2,p);v.setImageViewBitmap(R.id.graphic,b);v.setTextViewText(R.id.value,"TIDE\n— m\nNo verified station data\nHIGH —   LOW —");m.updateAppWidget(id,v);}}
public void onAppWidgetOptionsChanged(Context c,AppWidgetManager m,int id,android.os.Bundle b){onUpdate(c,m,new int[]{id});}
}