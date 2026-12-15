package id.naufal.jamsholattv;
final class Live {
 static boolean due(long now,long previous,long period){return previous==0 || (now>=previous && now-previous>=period);}
 static float font(int base,int percent){return base*(percent==80||percent==90||percent==110||percent==120?percent:100)/100f;}
 static long wakeAt(long now,long prayer,boolean enabled){long wake=prayer-60000L;return enabled&&wake>now?wake:0;}
 static boolean deliver(long now,long time,boolean enabled,int selected,int scheduled){return enabled&&selected==scheduled&&time>0&&now>=time&&now-time<120000;}
 static String weather(int code){switch(code){case 0:return "Cerah";case 1:return "Cerah berawan";case 2:return "Berawan sebagian";case 3:return "Mendung";case 45:case 48:return "Berkabut";case 51:case 53:case 55:case 56:case 57:return "Gerimis";case 61:case 63:case 65:case 66:case 67:case 80:case 81:case 82:return "Hujan";case 95:case 96:case 99:return "Badai petir";case 71:case 73:case 75:case 77:case 85:case 86:return "Salju";default:return "Cuaca";}}
}
