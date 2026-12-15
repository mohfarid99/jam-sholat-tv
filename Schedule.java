package id.naufal.jamsholattv;
import java.time.*;
final class Schedule {
 static final String[] NAMES={"Subuh","Syuruq","Duha","Zuhur","Asar","Magrib","Isya"};
 static final String[] KEYS={"subuh","terbit","dhuha","dzuhur","ashar","maghrib","isya"};
 static final int[] OBLIGATORY={0,3,4,5,6};
 static long[] parse(LocalDate date,ZoneId zone,String[] values){long[] result=new long[7];for(int i=0;i<7;i++){result[i]=date.atTime(LocalTime.parse(values[i])).atZone(zone).toInstant().toEpochMilli();if(i>0 && result[i]<=result[i-1])throw new DateTimeException("Invalid order");}return result;}
 static Prayer.Event next(long now,long[] today,long[] tomorrow){if(today!=null)for(int i:OBLIGATORY)if(today[i]>now)return new Prayer.Event(i,today[i]);return tomorrow==null||tomorrow[0]<=now?null:new Prayer.Event(0,tomorrow[0]);}
}
