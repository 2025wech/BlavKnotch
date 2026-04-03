package com.example.blavknotch;

import android.accessibilityservice.AccessibilityService;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.content.res.Resources;

public class AccessibilityOverlayService extends AccessibilityService {

    public static AccessibilityOverlayService instance;
    public static boolean isRunning = false;

    private WindowManager windowManager;
    private View overlayView;

    @Override
    public void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
        isRunning = true;
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        addOverlay();
    }

    public void addOverlay() {
        if (overlayView != null) return;

        overlayView = new View(this) {
            private final android.graphics.Paint paint = new android.graphics.Paint();
            {
                paint.setColor(0xFF000000);
                paint.setStyle(android.graphics.Paint.Style.FILL);
                paint.setAntiAlias(false);
            }
            @Override
            protected void onDraw(android.graphics.Canvas canvas) {
                canvas.drawRect(0, 0, getWidth(), getHeight(), paint);
            }
        };
        overlayView.setWillNotDraw(false);
        overlayView.setLayerType(View.LAYER_TYPE_HARDWARE, null);

        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.MATCH_PARENT,
                getStatusBarHeight(),
                WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
                        | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.RGBX_8888
        );

        params.gravity = Gravity.TOP | Gravity.START;
        windowManager.addView(overlayView, params);
    }

    public void removeOverlay() {
        if (overlayView != null && windowManager != null) {
            windowManager.removeView(overlayView);
            overlayView = null;
        }
    }

    private int getStatusBarHeight() {
        int resId = Resources.getSystem().getIdentifier("status_bar_height", "dimen", "android");
        if (resId > 0) {
            return Resources.getSystem().getDimensionPixelSize(resId);
        }
        return Math.round(28 * Resources.getSystem().getDisplayMetrics().density);
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {}

    @Override
    public void onInterrupt() {}

    @Override
    public void onDestroy() {
        super.onDestroy();
        instance = null;
        isRunning = false;
        removeOverlay();
    }
}