package id.naufal.jamsholattv;
class LiveTest {public static void main(String[] args){long h=3600000L;
 if(!Live.due(5*h,0,h)||Live.due(5*h,4500*h/1000,h)||Live.due(5*h,6*h,h)||!Live.due(5*h,4*h,h))throw new AssertionError("cache freshness");
 if(!Live.deliver(1000,1000,true,2,2)||Live.deliver(121000,1000,true,2,2)||Live.deliver(100,1000,true,2,2)||Live.deliver(1000,1000,true,2,1)||Live.deliver(1000,1000,false,2,2))throw new AssertionError("safe alarms");
 if(!Live.weather(95).equals("Badai petir") || !Live.weather(51).equals("Gerimis"))throw new AssertionError("WMO");
 if(Live.wakeAt(1000,121000,true)!=61000||Live.wakeAt(61000,121000,true)!=0||Live.wakeAt(1000,121000,false)!=0)throw new AssertionError("wake 60 seconds before prayer, no expired or disabled wake");
 if(Live.font(40,80)!=32||Live.font(40,120)!=48||Live.font(40,155)!=40)throw new AssertionError("font presets and fallback");
 System.out.println("PASS: refresh policy, alarm guard, WMO labels");}}