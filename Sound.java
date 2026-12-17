package id.naufal.jamsholattv;
import android.app.*;
import android.content.*;
import android.media.*;
import android.os.*;
public class Sound extends Service {
 static boolean playing; AudioFocusRequest focus; MediaPlayer player; final Handler handler=new Handler(Looper.getMainLooper());
 @Override public IBinder onBind(Intent i){return null;}
 @Override public int onStartCommand(Intent i,int flags,int id){if(i==null){stopSelf();return START_NOT_STICKY;}
 NotificationManager nm=getSystemService(NotificationManager.class);nm.createNotificationChannel(new NotificationChannel("adhan","Azan",NotificationManager.IMPORTANCE_LOW));
 startForeground(410,new Notification.Builder(this,"adhan").setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle(i.getStringExtra("title")).setContentText("Jam Sholat TV").build());
 if(player==null){try{String file=Voices.file(Cities.voice(this));int raw=getResources().getIdentifier(file,"raw",getPackageName());if(raw==0){file="adhan";raw=R.raw.adhan;}player=Updates.localVoice(this,Cities.voice(this));if(player==null)player=MediaPlayer.create(this,raw);else file="adhan_alafasy";if(player==null){stopSelf();return START_NOT_STICKY;}player.setOnCompletionListener(p->stopSelf());player.setOnErrorListener((p,a,b)->{stopSelf();return true;});focus=new AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT).setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build()).setOnAudioFocusChangeListener(change->{if(change==AudioManager.AUDIOFOCUS_LOSS)stopSelf();}).build();getSystemService(AudioManager.class).requestAudioFocus(focus);player.start(); playing=true;Notice.show(i.getIntExtra("prayer_index",-1),player.getDuration());android.util.Log.i("JamSholat", "Azan dimulai: "+file+" ("+player.getDuration()+" ms)");handler.postDelayed(()->stopSelf(),Math.min(600000L,Math.max(30000L,player.getDuration()+10000L)));}catch(RuntimeException e){stopSelf();}}
 return START_NOT_STICKY;}
 @Override public void onDestroy(){handler.removeCallbacksAndMessages(null);playing=false;Notice.clear();if(focus!=null){getSystemService(AudioManager.class).abandonAudioFocusRequest(focus);focus=null;}if(player!=null){player.release();player=null;}stopForeground(true);super.onDestroy();}
}