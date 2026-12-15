package id.naufal.jamsholattv;
import java.util.*;
class DisplayTest {
 public static void main(String[] a){
  if(Display.THEMES.length!=10 || Display.WALLS.length!=5)throw new AssertionError("choices");
  Set<Integer> layouts=new HashSet<>();for(int i=0;i<10;i++)layouts.add(Display.layout(i));
  if(layouts.size()!=5)throw new AssertionError("five compositions");
  if(Display.layout(-1)!=Display.layout(0)||Display.layout(99)!=Display.layout(0))throw new AssertionError("safe theme fallback");
  if(Readings.size(1)<10||Readings.size(2)<10||Readings.size(0)!=Readings.size(1)+Readings.size(2))throw new AssertionError("reading counts");
  for(int mode=0;mode<3;mode++){Set<String> refs=new HashSet<>();for(int i=0;i<Readings.size(mode);i++){Readings.Entry e=Readings.at(mode,i);if(!refs.add(e.ref)||e.text.isEmpty()||(mode==1&&e.verse)||(mode==2&&(!e.verse||e.arabic.isEmpty())))throw new AssertionError("reading selection");}if(Readings.at(mode,Readings.size(mode))!=Readings.at(mode,0))throw new AssertionError("rollover");}
  System.out.println("PASS: ten themes, five layouts, five backgrounds, filters and reading rotation");
 }
}
