package id.naufal.jamsholattv;
import java.util.*;
class PrayerTest {
 public static void main(String[] args){
 ZoneIdCheck();
 Calendar c=Calendar.getInstance(TimeZone.getTimeZone("Asia/Jakarta")); c.clear(); c.set(2026,11,13,12,0);
 Prayer.City s=Prayer.CITIES[0]; long[] t=Prayer.day(c.getTimeInMillis(),s);
 int[] expected={228,689,897,1066,1141};
 for(int i=0;i<5;i++){c.setTimeInMillis(t[i]); int m=c.get(Calendar.HOUR_OF_DAY)*60+c.get(Calendar.MINUTE); if(Math.abs(m-expected[i])>12) throw new AssertionError(i+" "+m);}
 if(Prayer.next(t[0]-1000,s).index!=0 || Prayer.next(t[0],s).index!=1)throw new AssertionError("boundary");
 Prayer.Event e=Prayer.next(t[4]+1000,s); if(e.index!=0 || e.time<=t[4])throw new AssertionError("tomorrow");
 if(!Prayer.clock(3661000).equals("01:01:01") || !Prayer.clock(-1).equals("00:00:00"))throw new AssertionError("countdown");
 if(Prayer.day(t[1],s)[1]==Prayer.day(t[1],Prayer.CITIES[1])[1])throw new AssertionError("city");
 System.out.println("PASS: reference times, exact boundary, tomorrow, countdown, different city");
 }
 static void ZoneIdCheck(){if(TimeZone.getTimeZone("Asia/Jakarta").getRawOffset()!=25200000)throw new AssertionError("timezone");}
}