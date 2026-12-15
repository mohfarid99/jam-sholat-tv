package id.naufal.jamsholattv;
import java.util.*;
final class Prayer {
 static final String[] NAMES={"Subuh","Zuhur","Asar","Magrib","Isya"};
 static class City {final String name,zone; final double lat,lon; City(String n,double a,double o,String z){name=n;lat=a;lon=o;zone="Asia/"+z;} TimeZone tz(){return TimeZone.getTimeZone(zone);} public String toString(){return name;}}
 static final City[] CITIES={new City("Surabaya",-7.25,112.75,"Jakarta"),new City("Jakarta",-6.21,106.85,"Jakarta"),new City("Bandung",-6.92,107.62,"Jakarta"),new City("Yogyakarta",-7.80,110.36,"Jakarta"),new City("Malang",-7.98,112.63,"Jakarta"),new City("Semarang",-6.97,110.42,"Jakarta"),new City("Sidoarjo",-7.45,112.72,"Jakarta"),new City("Medan",3.59,98.67,"Jakarta"),new City("Denpasar",-8.65,115.22,"Makassar"),new City("Makassar",-5.15,119.43,"Makassar"),new City("Balikpapan",-1.24,116.85,"Makassar"),new City("Jayapura",-2.53,140.72,"Jayapura")};
 static long[] day(long when,City city){Calendar c=Calendar.getInstance(city.tz());c.setTimeInMillis(when); int days=c.getActualMaximum(Calendar.DAY_OF_YEAR); double g=2*Math.PI/days*(c.get(Calendar.DAY_OF_YEAR)-1); int offset=(c.get(Calendar.ZONE_OFFSET)+c.get(Calendar.DST_OFFSET))/60000; for(int i : new int[]{Calendar.HOUR_OF_DAY,Calendar.MINUTE,Calendar.SECOND,Calendar.MILLISECOND})c.set(i,0);
 double eq=229.18*(.000075+.001868*Math.cos(g)-.032077*Math.sin(g)-.014615*Math.cos(2*g)-.040849*Math.sin(2*g));
 double d=.006918-.399912*Math.cos(g)+.070257*Math.sin(g)-.006758*Math.cos(2*g)+.000907*Math.sin(2*g)-.002697*Math.cos(3*g)+.00148*Math.sin(3*g);
 double lat=Math.toRadians(city.lat), noon=720-4*city.lon-eq+offset;
 double[] m={noon-angle(lat,d,-20),noon,noon+angle(lat,d,Math.toDegrees(Math.atan(1/(1+Math.tan(Math.abs(lat-d)))))),noon+angle(lat,d,-.833),noon+angle(lat,d,-18)};
 long[] out=new long[5];for(int i=0;i<5;i++)out[i]=c.getTimeInMillis()+(Math.round(m[i])+2)*60000;return out;}
 private static double angle(double l,double d,double h){return 4*Math.toDegrees(Math.acos((Math.sin(Math.toRadians(h))-Math.sin(l)*Math.sin(d))/(Math.cos(l)*Math.cos(d))));}
 static class Event{final int index;final long time; Event(int i,long t){index=i;time=t;}}
 static Event next(long now,City c){long[] t=day(now,c);for(int i=0;i<t.length;i++)if(t[i]>now)return new Event(i,t[i]);Calendar d=Calendar.getInstance(c.tz());d.setTimeInMillis(now);d.add(Calendar.DATE,1);return new Event(0,day(d.getTimeInMillis(),c)[0]);}
 static String clock(long ms){long s=Math.max(0,(ms+999)/1000);return String.format(Locale.US,"%02d:%02d:%02d",s/3600,s/60%60,s%60);}
}