package com.tomastudio.ironassistant;
import java.net.*;
import java.util.*;
public final class RokuClient {
 private static volatile String selectedIp;
 public static List<String> discover(){
  LinkedHashSet<String> ips=new LinkedHashSet<>();
  try{
   byte[] q=("M-SEARCH * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nMAN: \"ssdp:discover\"\r\nMX: 2\r\nST: roku:ecp\r\n\r\n").getBytes("UTF-8");
   try(DatagramSocket s=new DatagramSocket()){s.setSoTimeout(450);s.send(new DatagramPacket(q,q.length,InetAddress.getByName("239.255.255.250"),1900));long end=System.currentTimeMillis()+2500;byte[]b=new byte[4096];while(System.currentTimeMillis()<end){try{DatagramPacket p=new DatagramPacket(b,b.length);s.receive(p);String v=new String(p.getData(),0,p.getLength(),"UTF-8");if(v.toLowerCase(Locale.ROOT).contains("roku"))ips.add(p.getAddress().getHostAddress());}catch(SocketTimeoutException ignored){}}}
  }catch(Exception ignored){}
  if(!ips.isEmpty())selectedIp=ips.iterator().next();return new ArrayList<>(ips);
 }
 public static boolean launchYouTube(){String ip=selectedIp;if(ip==null)return false;new Thread(()->post(ip,"/launch/837")).start();return true;}
 public static boolean keypress(String key){String ip=selectedIp;if(ip==null||!key.matches("[A-Za-z]+"))return false;new Thread(()->post(ip,"/keypress/"+key)).start();return true;}
 private static void post(String ip,String path){HttpURLConnection c=null;try{c=(HttpURLConnection)new URL("http://"+ip+":8060"+path).openConnection();c.setRequestMethod("POST");c.setConnectTimeout(3000);c.setReadTimeout(3000);c.getResponseCode();}catch(Exception ignored){}finally{if(c!=null)c.disconnect();}}
}
