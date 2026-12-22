package com.tomastudio.ironassistant;
import java.io.*;
import java.net.*;
public final class AssistantApi {
 private AssistantApi(){}
 public static String ask(String endpoint,String message)throws IOException{
  if(!endpoint.startsWith("https://"))throw new IOException("O servidor precisa usar HTTPS.");
  HttpURLConnection c=(HttpURLConnection)new URL(endpoint).openConnection();c.setRequestMethod("POST");c.setConnectTimeout(12000);c.setReadTimeout(30000);c.setDoOutput(true);c.setRequestProperty("Content-Type","application/json; charset=utf-8");
  String body="{\"message\":\""+message.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n")+"\"}";
  try(OutputStream o=c.getOutputStream()){o.write(body.getBytes("UTF-8"));}
  int code=c.getResponseCode();InputStream in=code>=200&&code<300?c.getInputStream():c.getErrorStream();
  try(BufferedReader r=new BufferedReader(new InputStreamReader(in,"UTF-8"))){StringBuilder b=new StringBuilder();String line;while((line=r.readLine())!=null)b.append(line);if(code<200||code>=300)throw new IOException("Erro HTTP "+code);return b.toString();}finally{c.disconnect();}
 }
}
