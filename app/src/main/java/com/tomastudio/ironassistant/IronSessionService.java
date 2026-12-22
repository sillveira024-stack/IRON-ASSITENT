package com.tomastudio.ironassistant;
import android.os.Bundle;
import android.service.voice.VoiceInteractionSession;
import android.service.voice.VoiceInteractionSessionService;
public class IronSessionService extends VoiceInteractionSessionService {
 @Override public VoiceInteractionSession onNewSession(Bundle args){return new IronSession(this);}
}
