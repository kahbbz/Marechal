package com.xit.marechal;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;

public class MyAccessibilityService extends AccessibilityService {
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // O código pra ler a tela e auto-clicar nas permissões entra aqui.
        // Deixei vazio pra garantir que o build não falhe por erro de sintaxe.
    }

    @Override
    public void onInterrupt() {
    }
}
