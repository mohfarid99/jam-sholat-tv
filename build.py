from pathlib import Path
import os, re, subprocess, zipfile
root=Path(__file__).resolve().parent
os.chdir(root)
sdk=Path.home()/'AppData/Local/Android/Sdk'
bt=sdk/'build-tools/36.0.0'
jar=sdk/'platforms/android-35/android.jar'
out=root/'build'
for d in ['classes','gen','dex','test']:(out/d).mkdir(parents=True,exist_ok=True)
def run(*args):subprocess.run([str(x) for x in args],check=True)
run('javac','-d',out/'test','Prayer.java','PrayerTest.java')
run('java','-cp',out/'test','id.naufal.jamsholattv.PrayerTest')
run('javac','-d',out/'test','Prayer.java','Schedule.java','ScheduleTest.java')
run('java','-cp',out/'test','id.naufal.jamsholattv.ScheduleTest')
run('javac','-encoding','UTF-8','-d',out/'test','Display.java','Readings.java','DisplayTest.java')
run('java','-cp',out/'test','id.naufal.jamsholattv.DisplayTest')
run('javac','-encoding','UTF-8','-d',out/'test','Voices.java','VoicesTest.java')
run('java','-cp',out/'test','id.naufal.jamsholattv.VoicesTest')
run('javac','-encoding','UTF-8','-d',out/'test','Live.java','LiveTest.java')
run('java','-cp',out/'test','id.naufal.jamsholattv.LiveTest')
run('javac','-encoding','UTF-8','-d',out/'test','Notice.java','NoticeTest.java','Schedule.java','Prayer.java')
run('java','-cp',out/'test','id.naufal.jamsholattv.NoticeTest')
run('javac','-d',out/'test','UpdateRules.java','UpdateTest.java')
run('java','-cp',out/'test','id.naufal.jamsholattv.UpdateTest')
run(bt/'aapt2.exe','compile','--dir','res','-o',out/'res.zip')
run(bt/'aapt2.exe','link','-I',jar,'--manifest','AndroidManifest.xml','--java',out/'gen','-o',out/'base.apk',out/'res.zip')
run('javac','--release','8','-encoding','UTF-8','-cp',jar,'-d',out/'classes',*[n for n in root.glob('*.java') if not n.name.endswith('Test.java')],*list((out/'gen').rglob('R.java')))
run(bt/'d8.bat','--min-api','26','--lib',jar,'--output',out/'dex',*list((out/'classes').rglob('*.class')))
with zipfile.ZipFile(out/'base.apk','a',zipfile.ZIP_DEFLATED) as z:z.write(out/'dex/classes.dex','classes.dex')
run(bt/'zipalign.exe','-f','4',out/'base.apk',out/'aligned.apk')
java=subprocess.run(['java','-XshowSettings:properties','-version'],text=True,capture_output=True,check=True)
java_home=Path(re.search(r'java.home = (.+)',java.stderr)[1].strip())
key=Path.home()/'.android/jam-sholat-tv-dev.jks'; key.parent.mkdir(exist_ok=True)
if not key.exists():run(java_home/'bin/keytool.exe','-genkeypair','-keystore',key,'-storepass','android','-keypass','android','-alias','jamsholat','-dname','CN=Jam Sholat TV Local Development','-keyalg','RSA','-validity','10000')
run(bt/'apksigner.bat','sign','--ks',key,'--ks-key-alias','jamsholat','--ks-pass','pass:android','--out',out/'JamSholatTV.apk',out/'aligned.apk')
run(bt/'apksigner.bat','verify','--verbose',out/'JamSholatTV.apk')