package com.lingautocombo

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.util.Log

class LingAccessibilityService : AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.d("LingAutoCombo", "Accessibility Service connected")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Menerima event aksesibilitas yang diizinkan.
    }

    override fun onInterrupt() {
        Log.d("LingAutoCombo", "Accessibility Service interrupted")
    }
}
