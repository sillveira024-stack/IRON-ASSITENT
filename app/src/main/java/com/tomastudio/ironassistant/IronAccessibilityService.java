package com.tomastudio.ironassistant;
import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
public class IronAccessibilityService extends AccessibilityService {
 @Override public void onAccessibilityEvent(AccessibilityEvent e){/* Não lê nem registra conteúdo das telas. */}
 @Override public void onInterrupt(){}
}
