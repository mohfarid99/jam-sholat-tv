package id.naufal.jamsholattv;
import android.app.*;import android.content.*;import android.os.*;import android.graphics.*;import android.graphics.drawable.*;import android.view.*;import android.widget.*;import java.time.*;import java.time.format.*;import java.util.*;
public class Main extends Activity {
 public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags(128);wakeIntent(getIntent());getWindow().getDecorView().setSystemUiVisibility(5894);show();Updates.WORK.execute(()->Updates.keepVoice(getApplicationContext()));Alarm.refresh(this);}
 @Override protected void onNewIntent(Intent i){super.onNewIntent(i);setIntent(i);wakeIntent(i);}
 void wakeIntent(Intent i){if(i!=null&&i.getBooleanExtra("wake_tv",false)){setTurnScreenOn(true);i.removeExtra("wake_tv");}}
 @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==Updates.SELECT&&result==RESULT_OK&&data!=null&&data.getData()!=null)Updates.load(this,data.getData());if(request==Updates.PERMIT&&getPackageManager().canRequestPackageInstalls())Updates.resume(this);}
 void show(){setContentView(new Dashboard(this,true));}
}
final class Dashboard extends LinearLayout {
 static final int INK=0xfff9f1de,SUB=0xffc4cfca,GOLD=0xfff3c983;
 static final DateTimeFormatter HM=DateTimeFormatter.ofPattern("HH:mm"), DATE=DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy",new Locale("id","ID"));
 final Context c;final boolean en;final TextView location,date,now,next,count,status,weather,quote,ref,arabic,readingTitle;final TextView[] times=new TextView[7]; final LinearLayout[] rows=new LinearLayout[7];
 final Handler h=new Handler(Looper.getMainLooper());long start,reload;int wall=-1,last=-1,city=-1,shownMode=-1; final int theme,accent,layout;LocalDate day;long[] today,tomorrow;
 final Runnable pulse=new Runnable(){public void run(){draw();h.postDelayed(this,1000);}};
 Dashboard(Context c,boolean interactive){super(c);this.c=c;en=Cities.en(c);theme=Display.safe(Cities.p(c).getInt("theme",0),Display.THEMES.length);accent=Display.accent(theme);layout=Display.layout(theme);setOrientation(VERTICAL);setPadding(dp(46),dp(22),dp(46),dp(22));
 LinearLayout head=new LinearLayout(c);head.setGravity(Gravity.CENTER_VERTICAL);location=text(16,accent,"sans-serif-medium");head.addView(location,new LayoutParams(0,-2,1));if(interactive){Button s=new Button(c);s.setText(tr("Pengaturan"));s.setAllCaps(false);s.setTextColor(INK);s.setOnClickListener(v->settings());head.addView(s,new LayoutParams(dp(120),dp(43)));s.requestFocus();}addView(head,new LayoutParams(-1,dp(43)));
 LinearLayout center=new LinearLayout(c);boolean landscape=layout==2||layout==3;center.setOrientation(landscape?VERTICAL:HORIZONTAL);center.setGravity(Gravity.CENTER);addView(center,new LayoutParams(-1,0,1));
 LinearLayout l=col(),r=col();l.setGravity(Gravity.CENTER_VERTICAL);if(landscape){l.setGravity(Gravity.CENTER);if(layout==3)center.addView(r,new LayoutParams(-1,-2));center.addView(l,new LayoutParams(-1,0,1));if(layout==2)center.addView(r,new LayoutParams(-1,-2));}else{if(layout==1)center.addView(r,new LayoutParams(0,-2,1));center.addView(l,new LayoutParams(0,-1,layout==4?0.8f:1.12f));if(layout!=1)center.addView(r,new LayoutParams(0,-2,1));else l.setPadding(dp(32),0,0,0);}
 date=add(l,15,SUB,"sans-serif");now=sized(add(l,landscape?63:82,INK,theme>=5?"sans-serif-condensed":"sans-serif-light"),landscape?63:82,0);next=add(l,19,SUB,"sans-serif-medium");count=add(l,landscape?35:44,accent,"sans-serif-condensed");status=add(l,12,SUB,"sans-serif");weather=add(l,14,INK,"sans-serif-medium");sized(weather,14,3);sized(status,12,3);sized(date,15,3);
 r.setPadding(dp(10),dp(6),dp(10),dp(6));r.setBackground(panel(theme>=5?0xef172225:0xe0293833,theme>=5?6:16));TextView title=add(r,12,accent,"sans-serif-medium");title.setText(tr("JADWAL HARI INI"));title.setPadding(dp(8),0,0,dp(3));
 LinearLayout strip=new LinearLayout(c),pair=new LinearLayout(c),r1=col(),r2=col();if(landscape)r.addView(strip);if(layout==4){r.addView(pair);pair.addView(r1,new LayoutParams(0,-2,1));pair.addView(r2,new LayoutParams(0,-2,1));}
 for(int j=0;j<7;j++){LinearLayout row=new LinearLayout(c);rows[j]=row;row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(dp(7),0,dp(7),0);TextView label=text(landscape?14:16,j==1||j==2?SUB:INK,"sans-serif");sized(label,landscape?14:16,1);label.setText(name(j));times[j]=sized(text(landscape?19:18,INK,"sans-serif-medium"),landscape?19:18,1);if(landscape){row.setOrientation(VERTICAL);row.setGravity(Gravity.CENTER);row.addView(label);row.addView(times[j]);strip.addView(row,new LayoutParams(0,dp(scale(1)>110?50:44),1));}else{row.addView(label,new LayoutParams(0,-2,1));row.addView(times[j]);(layout==4?(j<4?r1:r2):r).addView(row,new LayoutParams(-1,dp(layout==4?44:scale(1)>110?29:26)));}}
 LinearLayout foot=col();foot.setBackground(panel(0xee172622,13));foot.setPadding(dp(13),dp(6),dp(13),dp(5));readingTitle=add(foot,10,accent,"sans-serif-medium");arabic=add(foot,20,INK,"serif");arabic.setIncludeFontPadding(true);arabic.setGravity(Gravity.RIGHT);arabic.setMaxLines(2);quote=add(foot,15,INK,"serif");sized(quote,15,2);sized(arabic,20,2);quote.setMaxLines(3);ref=add(foot,11,SUB,"sans-serif");LayoutParams fp=new LayoutParams(-1,-2);fp.topMargin=dp(6);addView(foot,fp);draw();}
 void settings(){String[] menu={tr("Lokasi: ")+Cities.city(c).name,tr("Muazin: ")+Voices.LABELS[Cities.voice(c)],tr("Wallpaper: ")+Display.WALLS[Cities.wall(c)],tr("Azan otomatis: ")+(Cities.enabled(c)?tr("aktif"):tr("nonaktif")),tr("Tes / stop azan"),tr("Periksa jadwal Kemenag"),tr("Tema: ")+Display.THEMES[theme],tr("Bacaan: ")+Display.MODES[Cities.mode(c)],tr("Kredit foto"),tr("Kredit rekaman azan"),tr("Buka layar saat azan: ")+(Cities.front(c)?(Cities.canFront(c)?tr("aktif"):tr("perlu izin")):tr("nonaktif")),tr("Tes buka layar + azan (8 detik)"),tr("Putar referensi Al-Afasy · YouTube 0:19"),tr("Bangunkan TV 1 menit sebelum azan: ")+(Cities.wake(c)?(Cities.canFront(c)?tr("aktif"):tr("perlu izin")):tr("nonaktif")),tr("Tes bangunkan TV (18 detik)"),tr("Bahasa: ")+(en?"English":"Indonesia"),tr("Pengingat salat saat azan: ")+(Cities.remind(c)?tr("aktif"):tr("nonaktif")),tr("Pratinjau pengingat salat"),en?"Font size for this theme":"Ukuran huruf tema ini",en?"Update from GitHub":"Perbarui dari GitHub"};new AlertDialog.Builder(c).setTitle(tr("Pengaturan Jam Sholat TV")).setItems(menu,(d,n)->{switch(n){
 case 0:choose(tr("Pilih lokasi"),Cities.labels(),Cities.idx(c),x->{Cities.p(c).edit().putInt("city",x).apply();Alarm.refresh(c);draw();});break;
 case 1:choose(tr("Pilih rekaman muazin"),Voices.LABELS,Cities.voice(c),x->{Cities.p(c).edit().putInt("voice",x).apply();c.stopService(new Intent(c,Sound.class));});break;
 case 2:choose(tr("Pilih wallpaper"),Display.WALLS,Cities.wall(c),x->{Cities.p(c).edit().putInt("wall",x).apply();draw();});break;
 case 3:boolean on=!Cities.enabled(c);Cities.p(c).edit().putBoolean("enabled",on).apply();if(!on)c.stopService(new Intent(c,Sound.class));Alarm.schedule(c);break;
 case 4:Intent a=new Intent(c,Sound.class);if(Sound.playing)c.stopService(a);else c.startForegroundService(a.putExtra("title","Tes azan"));break;
 case 5:Alarm.refreshNow(c);Toast.makeText(c,tr("Memeriksa jadwal Kemenag…"),Toast.LENGTH_SHORT).show();break;
 case 6:choose(tr("Pilih salah satu dari 10 tema"),Display.THEMES,theme,x->{Cities.p(c).edit().putInt("theme",x).apply();((Main)c).show();});break;
 case 7:choose(tr("Tampilkan bacaan"),Display.MODES,Cities.mode(c),x->{Cities.p(c).edit().putInt("reading",x).apply();start=SystemClock.elapsedRealtime();draw();});break;
 case 8:new AlertDialog.Builder(c).setTitle(tr("Kredit wallpaper")).setMessage("Makkah: The Kaaba during Hajj — Adli Wahid.\nMadinah: Green Dome at the Prophet’s Mosque, Medina — Haseeb Malik 07.\nWikimedia Commons • CC BY-SA 4.0 • ukuran disesuaikan.\nhttps://creativecommons.org/licenses/by-sa/4.0/").setPositiveButton(tr("Tutup"),null).show();break; case 9:new AlertDialog.Builder(c).setTitle(tr("Kredit rekaman azan")).setMessage(android.text.TextUtils.join("\n\n",Voices.CREDITS)+"\n\nSumber: Wikimedia Commons dan YouTube (Al-Afasy). Audio tambahan dikonversi ke Ogg mono.\nhttps://creativecommons.org/licenses/by/3.0/\nhttps://creativecommons.org/licenses/by-sa/4.0/").setPositiveButton(tr("Tutup"),null).show();break;
case 10:boolean needsPermission=Cities.front(c)&&!Cities.canFront(c);boolean enable=needsPermission||!Cities.front(c);Cities.p(c).edit().putBoolean("front",enable).apply();if(enable&&!Cities.canFront(c)){new AlertDialog.Builder(c).setTitle(tr("Izinkan membuka layar saat azan")).setMessage("Android 10 ke atas membatasi pembukaan aplikasi dari latar belakang. Berikan izin Tampil di atas aplikasi lain hanya untuk Jam Sholat TV. Aplikasi lain tidak ditutup.").setPositiveButton(tr("Buka pengaturan"),(dialog,b)->{try{c.startActivity(new Intent(android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION,android.net.Uri.parse("package:"+c.getPackageName())));}catch(ActivityNotFoundException e){Toast.makeText(c,"Menu izin tidak tersedia di TV ini",Toast.LENGTH_LONG).show();}}).setNegativeButton(tr("Nanti"),null).show();}else Toast.makeText(c,"Buka layar azan: "+(enable?tr("aktif"):tr("nonaktif")),Toast.LENGTH_SHORT).show();break;
 case 11:Alarm.test(c);Toast.makeText(c,"Tes dalam 8 detik. Tekan Home untuk mencoba.",Toast.LENGTH_LONG).show();break;
 case 12:Intent yt=new Intent(Intent.ACTION_VIEW,android.net.Uri.parse("https://www.youtube.com/watch?v=vxJudbf1oZA&t=19s"));try{c.startActivity(yt);}catch(ActivityNotFoundException ex){Toast.makeText(c,"Pemutar YouTube tidak tersedia",Toast.LENGTH_SHORT).show();}break;
case 13:boolean wake=!Cities.wake(c);Cities.p(c).edit().putBoolean("wake",wake).apply();Alarm.schedule(c);Toast.makeText(c,wake&&!Cities.canFront(c)?tr("Aktifkan izin tampil di atas aplikasi lain"):(wake?tr("Bangun TV aktif"):tr("Bangun TV nonaktif")),Toast.LENGTH_LONG).show();break;
 case 14:if(Cities.canFront(c)){Alarm.testWake(c);Toast.makeText(c,"Tekan Power untuk standby. Tes dalam 18 detik tanpa suara.",Toast.LENGTH_LONG).show();}else Toast.makeText(c,tr("Aktifkan izin tampil di atas aplikasi lain"),Toast.LENGTH_LONG).show();break;
case 15:choose(tr("Pilih bahasa"),new String[]{"Bahasa Indonesia","English"},en?1:0,k->{Cities.p(c).edit().putBoolean("english",k==1).apply();((Main)c).show();});break;
 case 16:Cities.p(c).edit().putBoolean("reminder",!Cities.remind(c)).apply();draw();break;
 case 17:Prayer.Event upcoming=Kemenag.next(c,Cities.idx(c),System.currentTimeMillis());Notice.show(upcoming==null?5:upcoming.index,25000L);preview=true;draw();break;
 case 18:fontMenu();break;
 case 19:Updates.menu((Main)c);break;
 }}).setNegativeButton(tr("Tutup"),null).show();}
 static final int[] SIZE={80,90,100,110,120};
 int scale(int group){return Cities.p(c).getInt("font:"+theme+":"+group,100);}
 void fontMenu(){String[] names=en?new String[]{"Clock & countdown","Prayer schedule","Readings & reminder","Supporting text"}:new String[]{"Jam & hitung mundur","Jadwal salat","Bacaan & pengingat","Teks pendukung"};for(int i=0;i<names.length;i++)names[i]+="  ·  "+scale(i)+"%";
 new AlertDialog.Builder(c).setTitle(en?"Font size for this theme":"Ukuran huruf tema ini").setItems(names,(d,g)->{String[] options={"80%","90%","100%","110%","120%"};int active=2;for(int k=0;k<SIZE.length;k++)if(SIZE[k]==scale(g))active=k;choose(names[g],options,active,k->{Cities.p(c).edit().putInt("font:"+theme+":"+g,SIZE[k]).apply();((Main)c).show();});}).setNegativeButton(tr("Tutup"),null).show();}
 TextView sized(TextView v,int base,int group){v.setTextSize(Live.font(base,scale(group)));return v;}
 boolean preview;
 String tr(String s){return en?Language.en(s):s;}
 String name(int i){return en?Notice.EN[i]:Schedule.NAMES[i];}
 void choose(String s,String[] a,int n,java.util.function.IntConsumer f){new AlertDialog.Builder(c).setTitle(s).setSingleChoiceItems(a,n,(d,i)->{f.accept(i);d.dismiss();}).setNegativeButton(tr("Batal"),null).show();}
 int dp(int a){return Math.round(a*getResources().getDisplayMetrics().density);}
 LinearLayout col(){LinearLayout x=new LinearLayout(c);x.setOrientation(VERTICAL);return x;}
 TextView text(int s,int i,String f){TextView t=new TextView(c);t.setTextSize(s);t.setTextColor(i);t.setTypeface(Typeface.create(f,0));t.setIncludeFontPadding(false);return t;}
 TextView add(LinearLayout l,int s,int i,String f){TextView t=text(s,i,f);l.addView(t);return t;}
 GradientDrawable panel(int i,int r){GradientDrawable d=new GradientDrawable();d.setColor(i);d.setCornerRadius(dp(r));return d;}
 void set(TextView t,String s){if(!s.contentEquals(t.getText()))t.setText(s);}
 protected void onAttachedToWindow(){super.onAttachedToWindow();start=SystemClock.elapsedRealtime();h.post(pulse);}
 protected void onDetachedFromWindow(){h.removeCallbacks(pulse);super.onDetachedFromWindow();}
 void draw(){long ms=System.currentTimeMillis();int i=Cities.idx(c);ZoneId z=Kemenag.zone(i);ZonedDateTime t=Instant.ofEpochMilli(ms).atZone(z);LocalDate td=t.toLocalDate();
 if(city!=i||!td.equals(day)||ms>=reload){city=i;day=td;reload=ms+2500;Weather.refresh(c,i);today=Kemenag.times(c,i,td);tomorrow=Kemenag.times(c,i,td.plusDays(1));}
 if(wall!=Cities.wall(c)){wall=Cities.wall(c);int[][] colors={{0xff203e34,0xff0a1411},{0xff252d54,0xff0c101f},{0xff653e2b,0xff231416}};if(wall<3)setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,colors[wall]));else setBackground(new Photo(c,wall==3?R.drawable.makkah:R.drawable.madinah));}
 int o=t.getOffset().getTotalSeconds();set(location,"JAM SHOLAT TV   /   "+Cities.city(c).name.toUpperCase(Locale.ROOT)+"  ·  "+(o==25200?"WIB":o==28800?"WITA":"WIT"));set(date,t.format(en?DateTimeFormatter.ofPattern("EEE, dd MMM yyyy",Locale.ENGLISH):DATE));set(now,t.format(HM));
 Prayer.Event e=Schedule.next(ms,today,tomorrow);set(next,e==null?tr("Menunggu jadwal berikutnya"):tr("Menuju ")+name(e.index)+"  ·  "+fmt(e.time,z));set(count,e==null?"— : — : —":Prayer.clock(e.time-ms));long upd=Kemenag.updated(c,i,YearMonth.from(td));set(status,today==null?tr("Jadwal belum tersedia · Cek koneksi"):"Kemenag · "+(upd==0?tr("jadwal tersimpan"):(ms-upd>2*Kemenag.PERIOD?tr("tersimpan "):tr("sinkron "))+Instant.ofEpochMilli(upd).atZone(z).format(DateTimeFormatter.ofPattern("dd/MM HH:mm"))));set(weather,Weather.label(c,i,ms));
 boolean alert=Notice.prayer>=0&&Notice.active(ms,Notice.until,Cities.remind(c)||preview);
 float countSize=Live.font(alert?17:((layout==2||layout==3)?35:44),scale(alert?2:0));if(count.getTextSize()!=countSize*getResources().getDisplayMetrics().scaledDensity)count.setTextSize(countSize);
 if(alert){set(next,(preview?(en?"Preview · ":"Pratinjau · "):"")+Notice.title(en,Notice.prayer));set(count,en?"The deed most beloved to Allah: prayer at its proper time.":"Amal yang paling dicintai Allah: salat pada waktunya.");set(status,en?"Sahih al-Bukhari 527 · excerpt":"HR. Al-Bukhari no. 527 · petikan makna");}else preview=false;
 for(int j=0;j<7;j++){set(times[j],today==null?"—":fmt(today[j],z));boolean hot=e!=null&&today!=null&&e.time==today[j];if(hot!=Boolean.TRUE.equals(rows[j].getTag())){rows[j].setTag(hot);rows[j].setBackground(hot?panel(0xff4b574b,7):null);times[j].setTextColor(hot?accent:INK);}}
 int mode=Cities.mode(c),duration=20,max=Readings.size(mode);int k=(int)(Math.max(0,SystemClock.elapsedRealtime()-start)/1000/duration%max);if(last!=k||shownMode!=mode){last=k;shownMode=mode;Readings.Entry e2=Readings.at(mode,k);set(readingTitle,e2.verse?tr("AYAT AL-QUR’AN  /  ARAB & TERJEMAH"):tr("HADIS SAHIH  /  PETIKAN TERJEMAH MAKNA"));arabic.setVisibility(e2.verse?VISIBLE:GONE);set(arabic,e2.arabic);set(quote,e2.text);set(ref,e2.ref+"   ·   "+(k+1)+"/"+max);}}

 String fmt(long x,ZoneId z){return Instant.ofEpochMilli(x).atZone(z).format(HM);}
}
final class Cities {
 static SharedPreferences p(Context c){return c.getSharedPreferences("prayer",0);}
 static int idx(Context c){return p(c).getInt("city",0);}static Prayer.City city(Context c){return Prayer.CITIES[idx(c)];}
 static int wall(Context c){return Display.safe(p(c).getInt("wall",0),Display.WALLS.length);}static int voice(Context c){return Voices.safe(p(c).getInt("voice",0));}
 static int mode(Context c){return Display.safe(p(c).getInt("reading",0),Display.MODES.length);}
 static boolean canFront(Context c){return Build.VERSION.SDK_INT<29||android.provider.Settings.canDrawOverlays(c);}
 static boolean en(Context c){return p(c).getBoolean("english",false);}
 static boolean remind(Context c){return p(c).getBoolean("reminder",false);}
 static boolean wake(Context c){return p(c).getBoolean("wake",false);}
 static boolean front(Context c){return p(c).getBoolean("front",false);}
 static boolean enabled(Context c){return p(c).getBoolean("enabled",true);}static String[] labels(){String[] a=new String[Prayer.CITIES.length];for(int i=0;i<a.length;i++)a[i]=Prayer.CITIES[i].name;return a;}
}

final class Photo extends Drawable {
 final Bitmap image; final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);final Rect src=new Rect();
 Photo(Context c,int id){BitmapFactory.Options o=new BitmapFactory.Options();o.inScaled=false;image=BitmapFactory.decodeResource(c.getResources(),id,o);}
 public void draw(Canvas canvas){Rect b=getBounds();if(b.isEmpty()||image==null)return;int w=image.getWidth(),h=image.getHeight();float scale=Math.max((float)b.width()/w,(float)b.height()/h);int sw=(int)(b.width()/scale),sh=(int)(b.height()/scale);src.set((w-sw)/2,(h-sh)/2,(w+sw)/2,(h+sh)/2);canvas.drawBitmap(image,src,b,paint);canvas.drawColor(0xa500100e);}
 public void setAlpha(int a){}public void setColorFilter(ColorFilter cf){}public int getOpacity(){return PixelFormat.OPAQUE;}
}
