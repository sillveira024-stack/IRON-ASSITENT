package com.tomastudio.ironassistant;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public class CommandEngine {
 public String execute(Context c,String raw){
  String s=Normalizer.normalize(raw.toLowerCase(new Locale("pt","BR")),Normalizer.Form.NFD).replaceAll("\\p{M}","").trim();
  if(s.contains("hora"))return "Agora são "+new SimpleDateFormat("HH:mm",new Locale("pt","BR")).format(new Date())+".";
  if(s.contains("abrir configuracoes")||s.contains("abrir ajustes")){c.startActivity(new Intent(Settings.ACTION_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));return "Abrindo as configurações.";}
  if(s.contains("voltar para inicio")||s.equals("inicio")||s.contains("tela inicial")){Intent i=new Intent(Intent.ACTION_MAIN);i.addCategory(Intent.CATEGORY_HOME);i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);c.startActivity(i);return "Voltando para a tela inicial.";}
  if(s.contains("abrir youtube na roku"))return RokuClient.launchYouTube()?"Comando enviado para a Roku.":"Nenhuma Roku selecionada.";
  if(s.startsWith("abrir ")){String app=s.substring(6).trim();String p=AppCatalog.findPackage(c,app);if(p!=null){Intent i=c.getPackageManager().getLaunchIntentForPackage(p);if(i!=null){i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);c.startActivity(i);return "Abrindo "+app+".";}}return "Não encontrei esse aplicativo instalado.";}
  return "Ainda não reconheço esse comando. Tente abrir um app, abrir configurações ou voltar ao início.";
 }
}
