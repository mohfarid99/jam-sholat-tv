# Jam Sholat TV 3.7

Aplikasi native Android TV 8+ (diuji di TCL Android 9). Pilih lokasi, rekaman muazin, dan wallpaper dari menu Pengaturan. Bacaan berganti tiap 20 detik. Ada 10 tema, lima susunan jadwal, lima latar, dan mode campuran, hadis saja, atau ayat saja. Jam perangkat ditampilkan dalam zona kota terpilih. Jadwal salat diambil langsung dari [Bimas Islam Kemenag](https://bimasislam.kemenag.go.id/jadwalshalat), lalu cache bulan berjalan dan berikutnya untuk penggunaan offline. Jika data belum ada, aplikasi tidak menggantinya dengan perkiraan dan tidak menjadwalkan azan dari jadwal yang tidak tersedia. Syuruq (Terbit) dan Duha ditampilkan, tetapi bukan pemicu azan.

## Build dan tes
Jalankan `python build.py` dengan JDK, Android SDK platform 35 dan Build Tools 36.0.0. Hasil: `build/JamSholatTV.apk`. Versi sebelumnya tersimpan sebagai `build/JamSholatTV-v1.apk`.

Audio CC0: [Aishatu98](https://commons.wikimedia.org/wiki/File:Adhan.ogg) dan [Adam-synagda](https://commons.wikimedia.org/wiki/File:Beautiful_adhan.ogg) adalah nama akun kontributor rekaman. Terjemah makna hadis: [Al-Bukhari 1](https://sunnah.com/bukhari/1), [5027](https://sunnah.com/bukhari:5027), [6018](https://sunnah.com/bukhari:6018).

TV dapat memilih `id.naufal.jamsholattv/.Saver` sebagai screensaver. Pemutaran saat TV standby dan pengaktifan DreamService oleh timer TCL belum diverifikasi. Untuk kembali ke Google Backdrop: `adb shell settings put secure screensaver_components com.google.android.backdrop/.Backdrop`.

## Kredit bacaan dan foto
Teks Arab dan terjemahan ayat diambil dari [EQuran.id](https://equran.id/apidev) dan disertakan offline. Hadis tambahan merupakan petikan terjemah makna dengan nomor rujukan di UI; sumber [Sahih al-Bukhari](https://sunnah.com/bukhari) dan [Sahih Muslim](https://sunnah.com/muslim).

- Makkah: [The Kaaba during Hajj](https://commons.wikimedia.org/wiki/File:The_Kaaba_during_Hajj.jpg), Adli Wahid.
- Madinah: [Green Dome at the Prophet’s Mosque, Medina](https://commons.wikimedia.org/wiki/File:Green_Dome_at_the_Prophet%27s_Mosque,_Medina.jpg), Haseeb Malik 07.

Kedua foto berlisensi [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/), diperkecil, ditampilkan dengan crop dan lapisan gelap agar teks terbaca. Versi 2 tersedia di `build/JamSholatTV-v2.apk`.

## Rekaman azan tambahan
- Masjid Nabawi: ejaz215 ([CC BY 3.0](https://creativecommons.org/licenses/by/3.0/)) — [33937 ejaz215 call-to-prayer-from-the-prophet-s-mo.ogg](https://commons.wikimedia.org/wiki/File:33937_ejaz215_call-to-prayer-from-the-prophet-s-mo.ogg)
- Masjidil Haram: Seyfula Islam ([CC BY 3.0](https://creativecommons.org/licenses/by/3.0/)) — [Adhan, Great Mosque of Mecca - Jan 21, 2013.webm](https://commons.wikimedia.org/wiki/File:Adhan%2C_Great_Mosque_of_Mecca_-_Jan_21%2C_2013.webm)
- Andrewler ([CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/)) — [Azan.ogg](https://commons.wikimedia.org/wiki/File:Azan.ogg)
- Aaqib Azeez, diunggah Atcovi ([CC0](https://creativecommons.org/publicdomain/zero/1.0/)) — [The Adhan - Muslim Call to Prayer - Aaqib Azeez.mp3](https://commons.wikimedia.org/wiki/File:The_Adhan_-_Muslim_Call_to_Prayer_-_Aaqib_Azeez.mp3)
Audio tambahan dikonversi ke Ogg mono tanpa pemotongan; Masjidil Haram diambil hanya jalur audionya.

## Cuaca dan mode layar azan
Data Open-Meteo diminta untuk koordinat kota, maksimum sekali per 15 menit selama dashboard aktif. Jadwal bulanan Kemenag diperiksa berkala sekitar 30 menit, dan bisa diperbarui manual; cache resmi tetap digunakan jika jaringan putus. Mode "Buka layar saat azan" default nonaktif, membawa aplikasi ke depan tanpa force-stop aplikasi lain. Uji dari Home di TCL dengan alarm tes. Referensi Al-Afasy membuka tautan YouTube dengan `t=19s`; bukan suara azan offline.

Versi 3.3 menambahkan rekaman [Al-Afasy dari unggahan Dent Mage](https://www.youtube.com/watch?v=vxJudbf1oZA&t=19s) untuk penggunaan lokal: audio mulai 00:19, Ogg mono, sekitar 3:24. Hak atas rekaman tidak berubah. Nama penyedia cuaca tidak ditampilkan di dashboard; sumber tetap Open-Meteo.

Build 3.3.1 memakai SDK 35 (target Android 34) dengan izin alarm tepat waktu dan foreground service pemutaran media untuk Xiaomi Android 14.

Pada Xiaomi Android 14, `Buka layar saat azan` memerlukan izin `Tampil di atas aplikasi lain` untuk Jam Sholat TV. Tanpa izin, Android memblokir pembukaan layar dari latar; audio tetap berjalan. Opsi aplikasi dapat dimatikan tanpa mengubah jadwal azan; izin dapat dicabut dari pengaturan Android. Tes alarm delapan detik berhasil membawa layar dari Pengaturan Android ke Jam Sholat TV.

## Bangunkan TV sebelum azan
Opsi default nonaktif. Saat azan otomatis aktif dan izin buka layar tersedia, aplikasi menjadwalkan satu alarm layar tanpa suara pada T−60 detik, terpisah dari azan. Menu tes memakai jalur bangun yang sama setelah 18 detik. Pada Xiaomi, Power membawa sistem ke Asleep dan ADB Wi-Fi offline; bangun panel otomatis belum terverifikasi. Tidak berlaku untuk TV mati total.

Pengaturan Bahasa Indonesia/English mengubah label utama. Teks terjemah bacaan tetap dalam bahasa Indonesia. Pengingat salat opsional memakai ruang hitung mundur saat rekaman azan resmi diputar; pratinjau bertanda khusus berjalan tanpa suara selama 25 detik. Petikan [Sahih al-Bukhari 527](https://sunnah.com/bukhari:527).

## Repositori dan aset lokal
Mode Qur’an dengan audio belum diimplementasikan. Rekaman Al-Afasy dari YouTube (`res/raw/adhan_alafasy.ogg`) disimpan hanya di perangkat lokal dan tidak disertakan di Git. Tanpa file tersebut, pilihan Al-Afasy memakai rekaman azan bawaan. Build, APK dan signing key tidak disimpan di Git.

## Pembaruan dari GitHub
Menu **Perbarui dari GitHub** membaca GitHub Releases repo privat dengan fine-grained token `Contents: Read` yang dimasukkan sekali dan tidak disimpan. APK harus lebih baru, nama paket sama, dan sertifikat penandatangan sama; pemasangan dikonfirmasi oleh Android. APK rilis tidak memuat rekaman Al-Afasy yang belum berlisensi redistribusi. TV yang sudah menerima rekaman pribadi menyimpannya di penyimpanan aplikasi agar tetap tersedia setelah update. Versi lokal 3.7 memakai potongan 00:24.32–02:57.77 pada video sumber.
