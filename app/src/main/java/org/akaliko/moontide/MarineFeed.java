package org.akaliko.moontide;
import java.net.*;import java.io.*;import java.nio.charset.StandardCharsets;import org.json.*;
public final class MarineFeed {
 public static JSONObject fetch(double lat,double lon)throws Exception{
 if(!Double.isFinite(lat)||!Double.isFinite(lon)||Math.abs(lat)>90||Math.abs(lon)>180)throw new IllegalArgumentException("Invalid coordinates");
 URL u=new URL("https://marine-api.open-meteo.com/v1/marine?latitude="+lat+"&longitude="+lon+"&hourly=sea_level_height_msl&timezone=Asia%2FBangkok&forecast_days=2");
 HttpURLConnection c=(HttpURLConnection)u.openConnection();c.setConnectTimeout(10000);c.setReadTimeout(10000);
 try{if(c.getResponseCode()!=200)throw new IOException("Marine HTTP "+c.getResponseCode());
 ByteArrayOutputStream b=new ByteArrayOutputStream();try(InputStream in=c.getInputStream()){byte[] buf=new byte[4096];int n;while((n=in.read(buf))!=-1){b.write(buf,0,n);if(b.size()>1000000)throw new IOException("Oversize response");}}
 JSONObject j=new JSONObject(new String(b.toByteArray(),StandardCharsets.UTF_8));JSONObject h=j.getJSONObject("hourly");if(h.getJSONArray("time").length()!=h.getJSONArray("sea_level_height_msl").length())throw new IOException("Invalid series");return j;
 }finally{c.disconnect();}
 }
}
