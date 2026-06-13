package com.fasttapper.app;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.view.accessibility.AccessibilityEvent;

/**
 * TapAccessibilityService
 *
 * Enables tap simulation on NON-ROOTED devices.
 * After enabling in Settings > Accessibility > FastTapper,
 * OverlayService can call TapAccessibilityService.tap(x, y).
 */
public class TapAccessibilityService extends AccessibilityService {

    public static TapAccessibilityService instance;

    @Override
    public void onServiceConnected() {
        instance = this;
    }

    /**
     * Performs a fast tap at the given screen coordinates.
     */
    public void performTap(float x, float y) {
        GestureDescription.Builder builder = new GestureDescription.Builder();
        Path path = new Path();
        path.moveTo(x, y);
        // Duration of 1ms = fastest possible tap
        builder.addStroke(new GestureDescription.StrokeDescription(path, 0, 1));
        dispatchGesture(builder.build(), null, null);
    }

    public static boolean isAvailable() {
        return instance != null;
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {}

    @Override
    public void onInterrupt() {
        instance = null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        instance = null;
    }
}
