package id.naufal.jamsholattv;
import android.os.*;
import android.service.dreams.DreamService;
public class Saver extends DreamService {
 final Handler handler=new Handler(Looper.getMainLooper()); Dashboard dash; int phase;
 final Runnable shift=new Runnable(){public void run(){if(dash==null)return;dash.setTranslationX((phase%3-1)*12);dash.setTranslationY((phase/3%3-1)*8);phase++;handler.postDelayed(this,45000);}};
 @Override public void onAttachedToWindow(){super.onAttachedToWindow();setInteractive(false);setFullscreen(true);setScreenBright(false);dash=new Dashboard(this,false);setContentView(dash);handler.post(shift);}
 @Override public void onDetachedFromWindow(){handler.removeCallbacks(shift);dash=null;super.onDetachedFromWindow();}
}