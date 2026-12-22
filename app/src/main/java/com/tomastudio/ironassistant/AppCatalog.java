package com.tomastudio.ironassistant;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;
public final class AppCatalog {
 private static final Map<String,String>A=new HashMap<>();
 static{A.put("youtube","com.google.android.youtube");A.put("instagram","com.instagram.android");A.put("whatsapp","com.whatsapp");A.put("facebook","com.facebook.katana");A.put("chrome","com.android.chrome");A.put("spotify","com.spotify.music");A.put("tiktok","com.zhiliaoapp.musically");A.put("gmail","com.google.android.gm");A.put("google maps","com.google.android.apps.maps");A.put("configuracoes","com.android.settings");}
 public static String findPackage(Context c,String n){String p=A.get(n);if(p==null)return null;try{c.getPackageManager().getPackageInfo(p,0);return p;}catch(Exception e){return null;}}
}
