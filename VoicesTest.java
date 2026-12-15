package id.naufal.jamsholattv;
import java.util.*;
class VoicesTest {
 public static void main(String[] args){
  if(Voices.LABELS.length!=7 || Voices.FILES.length!=7 || Voices.CREDITS.length!=7)throw new AssertionError("catalog alignment");
  if(!Voices.file(0).equals("adhan")||!Voices.file(1).equals("adhan_adam"))throw new AssertionError("preserve existing choices");
  if(!Voices.file(2).equals("adhan_nabawi")||!Voices.file(3).equals("adhan_haram"))throw new AssertionError("mosque audio mapping");
  if(!Voices.file(6).equals("adhan_alafasy"))throw new AssertionError("Al-Afasy audio mapping");
  if(!Voices.file(99).equals(Voices.file(0))||!Voices.file(-1).equals(Voices.file(0)))throw new AssertionError("safe fallback");
  if(new HashSet<>(Arrays.asList(Voices.FILES)).size()!=7)throw new AssertionError("duplicate assets");
  System.out.println("PASS: seven distinct audio choices, mosque mapping, old preferences and fallback");
 }
}