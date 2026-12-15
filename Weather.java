package id.naufal.jamsholattv;
import android.content.*;import android.util.Log;import org.json.*;import java.util.*;import java.time.*;import java.time.format.*;import java.util.concurrent.*;
final class Weather {
 static final ExecutorService IO=Executors.newSingleThreadExecutor();
 static final long PERIOD=900000L;
 static final long[] attempts=new long[Prayer.CITIES.length];
 static SharedPreferences store(Context c){return c.getSharedPreferences("weather",0);}
 static void refresh(Context c,int i){long now=System.currentTimeMillis();if(!Live.due(now,attempts[i],120000L)||!Live.due(now,store(c).getLong("f"+i,0),PERIOD))return; attempts[i]=now; Context app=c.getApplicationContext();IO.execute(()->{
 try{Prayer.City city=Prayer.CITIES[i];String url="https://api.open-meteo.com/v1/forecast?latitude="+city.lat+"&longitude="+city.lon+"&current=temperature_2m,weather_code&timezone="+Kemenag.enc(city.zone);JSONObject w=Kemenag.getUrl(url).getJSONObject("current");long stamp=LocalDateTime.parse(w.getString("time")).atZone(Kemenag.zone(i)).toInstant().toEpochMilli();double temp=w.getDouble("temperature_2m");int code=w.getInt("weather_code");if(!Double.isFinite(temp)||temp < -90||temp>65)throw new IllegalArgumentException("invalid weather");store(app).edit().putLong("f"+i,System.currentTimeMillis()).putLong("t"+i,stamp).putString("w"+i,Math.round(temp)+"°C · "+Live.weather(code)).apply();Log.i("JamSholat","Cuaca "+city.name+": "+Math.round(temp)+" C, WMO "+code+", "+w.getString("time"));}catch(Exception e){Log.w("JamSholat","Cuaca belum bisa diperbarui untuk "+Prayer.CITIES[i].name);}});}
 static String label(Context c,int i,long now){SharedPreferences s=store(c);long stamp=s.getLong("t"+i,0);if(stamp==0||now-stamp>21600000L||stamp-now>3600000L)return "Cuaca belum tersedia";String time=Instant.ofEpochMilli(stamp).atZone(Kemenag.zone(i)).format(DateTimeFormatter.ofPattern("HH:mm"));return s.getString("w"+i,"")+" · "+time+(now-stamp>3600000L?" (tersimpan)":"");}
}
