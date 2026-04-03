package com.example.blavknotch;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button toggleButton;
    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toggleButton = findViewById(R.id.toggleButton);
        statusText = findViewById(R.id.statusText);

        toggleButton.setOnClickListener(v -> handleToggle());
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateUI();
    }

    private void handleToggle() {
        if (!isAccessibilityEnabled()) {
            // Send user to accessibility settings to enable the service
            Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            startActivity(intent);
            return;
        }

        if (AccessibilityOverlayService.instance != null) {
            if (AccessibilityOverlayService.isRunning) {
                AccessibilityOverlayService.instance.removeOverlay();
                AccessibilityOverlayService.isRunning = false;
            } else {
                AccessibilityOverlayService.instance.addOverlay();
                AccessibilityOverlayService.isRunning = true;
            }
        }

        updateUI();
    }

    private boolean isAccessibilityEnabled() {
        int enabled = 0;
        try {
            enabled = Settings.Secure.getInt(
                    getContentResolver(),
                    Settings.Secure.ACCESSIBILITY_ENABLED
            );
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }

        if (enabled == 1) {
            String services = Settings.Secure.getString(
                    getContentResolver(),
                    Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            );
            if (services != null) {
                return services.contains(getPackageName());
            }
        }
        return false;
    }

    private void updateUI() {
        if (!isAccessibilityEnabled()) {
            statusText.setText("Accessibility not enabled");
            toggleButton.setText("Enable Accessibility");
        } else if (AccessibilityOverlayService.isRunning) {
            statusText.setText("Overlay is ON ✅");
            toggleButton.setText("Turn Off");
        } else {
            statusText.setText("Overlay is OFF");
            toggleButton.setText("Turn On");
        }
    }
}