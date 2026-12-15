package id.naufal.jamsholattv;
import java.time.*;
class ScheduleTest {
 public static void main(String[] args){
  LocalDate day=LocalDate.of(2026,12,13); ZoneId zone=ZoneId.of("Asia/Jakarta");
  long[] a=Schedule.parse(day,zone,new String[]{"03:44","05:04","05:33","11:27","14:53","17:43","18:59"});
  long[] b=Schedule.parse(day.plusDays(1),zone,new String[]{"03:44","05:04","05:33","11:27","14:53","17:43","18:59"});
  if(Schedule.next(a[0],a,b).index!=3||Schedule.next(a[6],a,b).time!=b[0]||Schedule.next(a[6],a,null)!=null)throw new AssertionError("skip non-obligatory, roll date, absent tomorrow");
  if(Instant.ofEpochMilli(a[1]).atZone(zone).getHour()!=5||Instant.ofEpochMilli(a[2]).atZone(zone).getMinute()!=33)throw new AssertionError("official sunrise and duha");
  try{Schedule.parse(day,zone,new String[]{"03:44","25:04","05:33","11:27","14:53","17:43","18:59"});throw new AssertionError("invalid time accepted");}catch(DateTimeException good){}
  System.out.println("PASS: Kemenag schedule parsing, Syuruq/duha display, no adhan on either, tomorrow rollover, invalid times rejected");
 }
}