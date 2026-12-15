package id.naufal.jamsholattv;
final class Display {
 static final String[] THEMES={"01 · Zamrud — Vertikal kanan","02 · Safir — Vertikal kiri","03 · Fajar — Horizontal bawah","04 · Purnama — Horizontal atas","05 · Mihrab — Dua kolom jadwal","06 · Zaitun — Vertikal kanan","07 · Langit — Vertikal kiri","08 · Kurma — Horizontal bawah","09 · Dataran — Horizontal atas","10 · Andalusia — Dua kolom jadwal"};
 static final String[] WALLS={"Zamrud","Langit Malam","Senja Gurun","Makkah · Masjidil Haram","Madinah · Masjid Nabawi"};
 static final String[] MODES={"Hadis dan ayat bergantian","Hadis saja","Ayat saja"};
 static final int[] ACCENT={0xfff3c983,0xffb6d7ff,0xffffd1ad,0xffffdfa2,0xffc1e7cc,0xffdfdf9a,0xffade8e9,0xffffb49e,0xffebd6f4,0xffffe1b5};
 static int safe(int pos,int len){return pos<0||pos>=len?0:pos;}
 static int layout(int pos){return safe(pos,10)%5;}
 static int accent(int pos){return ACCENT[safe(pos,ACCENT.length)];}
}
