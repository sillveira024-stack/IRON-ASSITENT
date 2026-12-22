package com.tomastudio.ironassistant;
import android.Manifest;
import android.app.Activity;
import android.app.role.RoleManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.speech.tts.TextToSpeech;
import android.view.Gravity;
import android.widget.*;
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends Activity {
 private TextView status; private TextToSpeech tts; private final CommandEngine engine=new CommandEngine();
 private static final int SPEECH_REQUEST=41;
 @Override public void onCreate(Bundle b){ super.onCreate(b);
  tts=new TextToSpeech(this,r->{if(r==TextToSpeech.SUCCESS)tts.setLanguage(new Locale("pt","BR"));});
  buildUi(); requestPermissionsIfNeeded();
 }
 private void buildUi(){
  LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(24,28,24,24); root.setGravity(Gravity.CENTER_HORIZONTAL); root.setBackgroundColor(0xFF081321);
  ImageView logo=new ImageView(this); logo.setImageResource(R.drawable.iron_logo); logo.setAdjustViewBounds(true); logo.setMaxHeight(145); root.addView(logo,new LinearLayout.LayoutParams(-1,145));
  TextView title=new TextView(this); title.setText("IRON ASSISTANT"); title.setTextColor(0xFFE5F3FF); title.setTextSize(25); title.setGravity(Gravity.CENTER); root.addView(title);
  status=new TextView(this); status.setText("Assistente pronto"); status.setTextColor(0xFF7EDBFF); status.setGravity(Gravity.CENTER); status.setPadding(0,16,0,16); root.addView(status);
  add(root,"FALAR COM O IRON",this::listenOnce);
  add(root,"Ativar serviço em segundo plano",()->startForegroundService(new Intent(this,VoiceService.class)));
  add(root,"Configurar acessibilidade",()->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
  add(root,"Definir como assistente padrão",this::requestAssistantRole);
  add(root,"Permitir sobreposição",()->startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:"+getPackageName()))));
  add(root,"Configurações de permissões",()->startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,Uri.parse("package:"+getPackageName()))));
  add(root,"Procurar Roku na rede",this::findRoku); setContentView(root);
 }
 private void add(LinearLayout l,String label,Runnable a){Button b=new Button(this);b.setText(label);b.setOnClickListener(v->a.run());l.addView(b,new LinearLayout.LayoutParams(-1,-2));}
 private void requestPermissionsIfNeeded(){
  if(Build.VERSION.SDK_INT>=23&&checkSelfPermission(Manifest.permission.RECORD_AUDIO)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO},12);
  if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},13);
 }
 private void listenOnce(){
  if(!SpeechRecognizer.isRecognitionAvailable(this)){speak("Reconhecimento de voz indisponível.");return;}
  Intent i=new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);i.putExtra(RecognizerIntent.EXTRA_LANGUAGE,"pt-BR");i.putExtra(RecognizerIntent.EXTRA_PROMPT,"Pode falar");
  try{startActivityForResult(i,SPEECH_REQUEST);}catch(Exception e){status.setText("Não foi possível iniciar o reconhecimento.");}
 }
 @Override protected void onActivityResult(int req,int res,Intent data){super.onActivityResult(req,res,data);if(req==SPEECH_REQUEST&&res==RESULT_OK&&data!=null){ArrayList<String>a=data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);if(a!=null&&!a.isEmpty()){String phrase=a.get(0);status.setText("Você: "+phrase);String answer=engine.execute(this,phrase);status.append("\nIRON: "+answer);speak(answer);}}}
 private void speak(String s){if(tts!=null)tts.speak(s,TextToSpeech.QUEUE_FLUSH,null,"iron_reply");}
 private void requestAssistantRole(){if(Build.VERSION.SDK_INT>=29){RoleManager rm=getSystemService(RoleManager.class);if(rm.isRoleAvailable(RoleManager.ROLE_ASSISTANT)&&!rm.isRoleHeld(RoleManager.ROLE_ASSISTANT))startActivityForResult(rm.createRequestRoleIntent(RoleManager.ROLE_ASSISTANT),77);else status.setText("Papel de assistente indisponível ou já ativo.");}else status.setText("Recurso depende da versão do Android.");}
 private void findRoku(){status.setText("Procurando Roku...");new Thread(()->{java.util.List<String>d=RokuClient.discover();runOnUiThread(()->status.setText(d.isEmpty()?"Nenhum Roku encontrado. Confira o mesmo Wi-Fi.":"Roku encontrado: "+android.text.TextUtils.join(", ",d)));}).start();}
 @Override protected void onDestroy(){if(tts!=null){tts.stop();tts.shutdown();}super.onDestroy();}
}
