package id.naufal.jamsholattv;
final class Notice {
 static long until; static int prayer=-1;
 static final String[] EN={"Fajr","Sunrise","Duha","Dhuhr","Asr","Maghrib","Isha"};
 static boolean active(long now,long end,boolean enabled){return enabled&&now<end;}
 static String title(boolean en,int p){return (en?"It is time for ":"Saatnya salat ")+(en?EN[p]:Schedule.NAMES[p]);}
 static void show(int p,long duration){if(p>=0&&p<7){prayer=p;until=androidFreeNow()+duration;}}
 private static long androidFreeNow(){return System.currentTimeMillis();}
 static void clear(){until=0;}
}
