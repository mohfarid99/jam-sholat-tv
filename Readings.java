package id.naufal.jamsholattv;
final class Readings {
 static final class Entry {final String arabic,text,ref;final boolean verse;Entry(String a,String t,String r){arabic=a;text=t;ref=r;verse=!a.isEmpty();}}
 static final Entry[] H={
  new Entry("","Amal bergantung pada niat, dan setiap orang mendapat sesuai yang ia niatkan.","Al-Bukhari 1"),
  new Entry("","Sebaik-baik kalian adalah orang yang belajar Al-Qur’an dan mengajarkannya.","Al-Bukhari 5027"),
  new Entry("","Siapa yang beriman kepada Allah dan hari akhir, hendaklah berkata baik atau diam.","Al-Bukhari 6018"),
  new Entry("","Muslim adalah orang yang kaum muslimin selamat dari lisan dan tangannya.","Al-Bukhari 10"),
  new Entry("","Amal yang paling dicintai Allah adalah yang terus-menerus, meskipun sedikit.","Al-Bukhari 6464"),
  new Entry("","Kelembutan menghiasi sesuatu; hilangnya kelembutan membuatnya buruk.","Muslim 2594a"),
  new Entry("","Seorang muslim adalah saudara muslim lainnya; ia tidak menzalimi atau merendahkannya.","Muslim 2564a"),
  new Entry("","Siapa yang memenuhi kebutuhan saudaranya, Allah akan memenuhi kebutuhannya.","Muslim 2589"),
  new Entry("","Siapa yang tidak diberi kelembutan, ia tidak diberi kebaikan.","Muslim 2592b"),
  new Entry("","Siapa yang menempuh jalan untuk mencari ilmu, Allah memudahkan baginya jalan menuju surga.","Muslim 2699a"),
 };
 static final Entry[] Q={
  new Entry("الَّذِيْنَ اٰمَنُوْا وَتَطْمَىِٕنُّ قُلُوْبُهُمْ بِذِكْرِ اللّٰهِ ۗ اَلَا بِذِكْرِ اللّٰهِ تَطْمَىِٕنُّ الْقُلُوْبُ ۗ   ","(Yaitu) orang-orang yang beriman dan hati mereka menjadi tenteram dengan mengingat Allah. Ingatlah, bahwa hanya dengan mengingat Allah hati akan selalu tenteram.","QS Ar-Ra'd 13:28"),
  new Entry("فَاِنَّ مَعَ الْعُسْرِ يُسْرًاۙ","Maka, sesungguhnya beserta kesulitan ada kemudahan.","QS Al-Insyirah 94:5"),
  new Entry("وَاَمَّا بِنِعْمَةِ رَبِّكَ فَحَدِّثْ ࣖ","Terhadap nikmat Tuhanmu, nyatakanlah (dengan bersyukur).","QS Ad-Duha 93:11"),
  new Entry("اَللّٰهُ الصَّمَدُۚ","Allah tempat meminta segala sesuatu.","QS Al-Ikhlas 112:2"),
  new Entry("يٰٓاَيُّهَا الَّذِيْنَ اٰمَنُوا اسْتَعِيْنُوْا بِالصَّبْرِ وَالصَّلٰوةِ ۗ اِنَّ اللّٰهَ مَعَ الصّٰبِرِيْنَ","Wahai orang-orang yang beriman, mohonlah pertolongan (kepada Allah) dengan sabar dan salat. Sesungguhnya Allah beserta orang-orang yang sabar.","QS Al-Baqarah 2:153"),
  new Entry("فَاذْكُرُوْنِيْٓ اَذْكُرْكُمْ وَاشْكُرُوْا لِيْ وَلَا تَكْفُرُوْنِ ࣖ ","Maka, ingatlah kepada-Ku, Aku pun akan ingat kepadamu. Bersyukurlah kepada-Ku dan janganlah kamu ingkar kepada-Ku.","QS Al-Baqarah 2:152"),
  new Entry("فَبِاَيِّ اٰلَاۤءِ رَبِّكُمَا تُكَذِّبٰنِ ","Maka, nikmat Tuhanmu manakah yang kamu dustakan (wahai jin dan manusia)?","QS Ar-Rahman 55:13"),
  new Entry("وَلَسَوْفَ يُعْطِيْكَ رَبُّكَ فَتَرْضٰىۗ","Sungguh, kelak (di akhirat nanti) Tuhanmu pasti memberikan karunia-Nya kepadamu sehingga engkau rida.","QS Ad-Duha 93:5"),
  new Entry("قُلْ هُوَ اللّٰهُ اَحَدٌۚ","Katakanlah (Nabi Muhammad), “Dialah Allah Yang Maha Esa.","QS Al-Ikhlas 112:1"),
  new Entry("وَاِلٰى رَبِّكَ فَارْغَبْ ࣖ","dan hanya kepada Tuhanmu berharaplah!","QS Al-Insyirah 94:8"),
 };
 static int size(int mode){return mode==1?H.length:mode==2?Q.length:H.length+Q.length;}
 static Entry at(int mode,int i){i=Math.floorMod(i,size(mode));if(mode==1)return H[i];if(mode==2)return Q[i];return i%2==0?H[i/2]:Q[i/2];}
}
