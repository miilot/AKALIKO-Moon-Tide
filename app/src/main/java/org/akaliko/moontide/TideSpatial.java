package org.akaliko.moontide;
import java.util.*;
public final class TideSpatial {
 public static final class Station {
  public final String code, basin, datum; public final double lat,lon,value;
  public Station(String code,String basin,String datum,double lat,double lon,double value){this.code=code;this.basin=basin;this.datum=datum;this.lat=lat;this.lon=lon;this.value=value;}
 }
 public static double km(double a,double b,double c,double d){
  double x=Math.toRadians(c-a),y=Math.toRadians(d-b);
  double q=Math.pow(Math.sin(x/2),2)+Math.cos(Math.toRadians(a))*Math.cos(Math.toRadians(c))*Math.pow(Math.sin(y/2),2);
  return 6371*2*Math.asin(Math.sqrt(Math.max(0,Math.min(1,q))));
 }
 public static List<Station> nearest(double lat,double lon,String basin,String datum,List<Station> stations,double maxKm){
  if(basin==null||basin.isEmpty()||datum==null||datum.isEmpty()||!Double.isFinite(maxKm)||maxKm<=0)throw new IllegalArgumentException("Verified basin, datum and radius required");
  List<Station> out=new ArrayList<>();
  for(Station s:stations)if(basin.equals(s.basin)&&datum.equals(s.datum)&&Double.isFinite(s.value)&&km(lat,lon,s.lat,s.lon)<=maxKm)out.add(s);
  out.sort(Comparator.comparingDouble(s->km(lat,lon,s.lat,s.lon)));
  List<Station> unique=new ArrayList<>();Set<String> seen=new HashSet<>();
  for(Station s:out)if(seen.add(s.code)){unique.add(s);if(unique.size()==3)break;}
  return unique;
 }
 public static double estimate(double lat,double lon,List<Station> three){
  if(three.size()!=3)throw new IllegalArgumentException("Three compatible stations required");
  double sum=0,weights=0;
  for(Station s:three){double d=km(lat,lon,s.lat,s.lon);if(d<0.001)return s.value;double w=1/(d*d);sum+=w*s.value;weights+=w;}
  return sum/weights;
 }
}
