package id.naufal.jamsholattv;
final class Voices {
 static final String[] LABELS={"Aishatu98 · rekaman 1","Adam-synagda · rekaman 2","Masjid Nabawi · Madinah","Masjidil Haram · Makkah","Andrewler · azan","Aaqib Azeez · azan","Mishary Al-Afasy · Nahawand"};
 static final String[] FILES={"adhan","adhan_adam","adhan_nabawi","adhan_haram","adhan_andrewler","adhan_aaqib","adhan_alafasy"};
 static final String[] CREDITS={"Aishatu98 · Adhan.ogg · CC0 1.0","Adam-synagda · Beautiful adhan.ogg · CC0 1.0","ejaz215 · Freesound #33937 · CC BY 3.0","Seyfula Islam · Adhan, Great Mosque of Mecca (2013) · CC BY 3.0","Andrewler · Azan.ogg · CC BY-SA 4.0","Atcovi · The Adhan – Aaqib Azeez · CC0 1.0","Mishary Al-Afasy · unggahan Dent Mage · potong mulai 00:19 · youtube.com/watch?v=vxJudbf1oZA"};
 static int safe(int i){return i>=0&&i<FILES.length?i:0;}
 static String file(int i){return FILES[safe(i)];}
}
