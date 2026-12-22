package com.tomastudio.ironassistant;
import android.app.*;
import android.content.Intent;
import android.os.IBinder;
public class VoiceService extends Service {
 private static final String CHANNEL="iron_voice_channel";
 @Override public void onCreate(){super.onCreate();NotificationManager nm=getSystemService(NotificationManager.class);nm.createNotificationChannel(new NotificationChannel(CHANNEL,"IRON Assistant",NotificationManager.IMPORTANCE_LOW));Intent open=new Intent(this,MainActivity.class);PendingIntent pi=PendingIntent.getActivity(this,1,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);Notification n=new Notification.Builder(this,CHANNEL).setContentTitle("IRON ASSISTANT ativo").setContentText("Toque para abrir o painel e iniciar um comando de voz.").setSmallIcon(android.R.drawable.ic_btn_speak_now).setContentIntent(pi).setOngoing(true).build();startForeground(1,n);}
 @Override public int onStartCommand(Intent i,int f,int id){return START_STICKY;}
 @Override public IBinder onBind(Intent i){return null;}
}
