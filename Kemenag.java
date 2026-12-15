package id.naufal.jamsholattv;
import android.content.*;
import android.util.Log;
import org.json.*;
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.util.concurrent.*;
final class Kemenag {
 static final String BASE="https://bimasislam.kemenag.go.id/api/sihat/";
 static final String[] PROV={"JAWA TIMUR","DKI JAKARTA","JAWA BARAT","D.I. YOGYAKARTA","JAWA TIMUR","JAWA TENGAH","JAWA TIMUR","SUMATERA UTARA","BALI","SULAWESI SELATAN","KALIMANTAN TIMUR","PAPUA"};
 static final String[] REGION={"KOTA SURABAYA","KOTA JAKARTA","KOTA BANDUNG","KOTA YOGYAKARTA","KOTA MALANG","KOTA SEMARANG","KAB. SIDOARJO","KOTA MEDAN","KOTA DENPASAR","KOTA MAKASSAR","KOTA BALIKPAPAN","KOTA JAYAPURA"};
 static final ExecutorService IO=Executors.newSingleThreadExecutor();
 static String key(int i,YearMonth ym){return i+":"+ym;}
 static SharedPreferences cache(Context c){return c.getSharedPreferences("kemenag_months",0);}
 static long[] times(Context c,int i,LocalDate date){try{JSONObject row=new JSONObject(cache(c).getString(key(i,YearMonth.from(date)),"{}")).getJSONObject(date.toString());return parse(row,date,zone(i));}catch(Exception e){return null;}}
 static ZoneId zone(int i){return ZoneId.of(Prayer.CITIES[i].zone);}
 static long[] parse(JSONObject row, LocalDate day,ZoneId z)throws Exception{String[] s=new String[7];for(int k=0;k<s.length;k++)s[k]=row.getString(Schedule.KEYS[k]);return Schedule.parse(day,z,s);}
 static Prayer.Event next(Context c,int i,long now){LocalDate t=Instant.ofEpochMilli(now).atZone(zone(i)).toLocalDate();return Schedule.next(now,times(c,i,t),times(c,i,t.plusDays(1)));}
 static final long PERIOD=1800000L;
 static long updated(Context c,int i,YearMonth month){return cache(c).getLong("updated:"+key(i,month),0);}
 static void sync(Context c,int i,boolean force,Runnable end){Context a=c.getApplicationContext();IO.execute(()->{try{LocalDate now=LocalDate.now(zone(i));YearMonth thisMonth=YearMonth.from(now);YearMonth following=thisMonth.plusMonths(1);long stamp=System.currentTimeMillis();boolean have=!force&&!Live.due(stamp,updated(a,i,thisMonth),PERIOD),ahead=!force&&!Live.due(stamp,updated(a,i,following),86400000L);if(have&&ahead)return;
  JSONArray provinces=get("provinsi").getJSONArray("data");String prov=find(provinces,PROV[i],i==1?"DAERAH KHUSUS IBUKOTA JAKARTA":i==3?"DAERAH ISTIMEWA YOGYAKARTA":null);
  String kab=find(get("kabko?prov="+enc(prov)).getJSONArray("data"),REGION[i],i==1?"KOTA ADM. JAKARTA PUSAT":null);
  if(!have)month(a,i,thisMonth,prov,kab);if(!ahead)month(a,i,following,prov,kab);
 }catch(Exception e){Log.w("JamSholat", "Sinkronisasi Kemenag gagal untuk "+REGION[i],e);}finally{end.run();}});}
 static void month(Context c,int i,YearMonth ym,String prov,String kab)throws Exception{JSONObject response=get("jadwal?prov="+enc(prov)+"&kabko="+enc(kab)+"&bln="+String.format(java.util.Locale.ROOT,"%02d",ym.getMonthValue())+"&thn="+ym.getYear());if(response.getInt("status")!=1)throw new IOException("Kemenag status");if(!REGION[i].equalsIgnoreCase(response.getString("kabko").trim()))throw new IOException("Wilayah jawaban berbeda");JSONObject rows=response.getJSONObject("data");for(int d=1;d<=ym.lengthOfMonth();d++){LocalDate date=ym.atDay(d);parse(rows.getJSONObject(date.toString()),date,zone(i));} cache(c).edit().putString(key(i,ym),rows.toString()).putLong("updated:"+key(i,ym),System.currentTimeMillis()).apply();Log.i("JamSholat","Kemenag: "+response.getString("kabko")+" "+ym+" ("+rows.length()+" hari)");}
 static String find(JSONArray list,String name,String alias)throws Exception{for(int j=0;j<list.length();j++){JSONObject x=list.getJSONObject(j);String n=x.getString("name").trim();if(n.equalsIgnoreCase(name)||n.equalsIgnoreCase(alias))return x.getString("id");}throw new IOException("Wilayah tidak ditemukan: "+name);}
 static String enc(String v)throws Exception{return URLEncoder.encode(v,"UTF-8");}
 static JSONObject get(String path)throws Exception{return getUrl(BASE+path);}
 static JSONObject getUrl(String path)throws Exception{HttpURLConnection c=(HttpURLConnection)new URL(path).openConnection();c.setConnectTimeout(4500);c.setReadTimeout(4500);c.setRequestProperty("Accept","application/json");try(InputStream s=c.getInputStream();ByteArrayOutputStream bytes=new ByteArrayOutputStream()){byte[] b=new byte[4096];for(int n;(n=s.read(b))!=-1;){if(bytes.size()+n>262144)throw new IOException("Response too large");bytes.write(b,0,n);}return new JSONObject(new String(bytes.toByteArray(),StandardCharsets.UTF_8));}finally{c.disconnect();}}
}
