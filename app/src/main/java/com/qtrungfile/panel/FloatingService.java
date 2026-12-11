
package com.qtrungfile.panel;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class FloatingService extends Service {

    private WindowManager windowManager;
    private LinearLayout panel;

    @Override
    public void onCreate() {
        super.onCreate();

        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this,
                "Please enable overlay permission",
                Toast.LENGTH_LONG).show();
            stopSelf();
            return;
        }

        windowManager = (WindowManager)
            getSystemService(WINDOW_SERVICE);

        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(24, 18, 24, 18);
        panel.setBackgroundColor(Color.rgb(15, 20, 40));

        TextView title = new TextView(this);
        title.setText("QTRUNGFILE PANEL");
        title.setTextColor(Color.CYAN);
        title.setTextSize(18);
        title.setPadding(8, 8, 8, 16);

        TextView status = new TextView(this);
        status.setText("Panel running");
        status.setTextColor(Color.WHITE);
        status.setTextSize(14);

        panel.addView(title);
        panel.addView(status);

        int type = Build.VERSION.SDK_INT >= 26
            ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            : WindowManager.LayoutParams.TYPE_PHONE;

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                type,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 30;
        params.y = 150;

        windowManager.addView(panel, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        if (windowManager != null && panel != null) {
            windowManager.removeView(panel);
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
