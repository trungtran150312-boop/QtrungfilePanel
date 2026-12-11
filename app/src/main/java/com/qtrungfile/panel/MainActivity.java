
package com.qtrungfile.panel;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import android.content.SharedPreferences;

public class MainActivity extends Activity {

    private EditText keyInput;
    private SharedPreferences prefs;

    private static final String ACCESS_KEY = "NOX-CLIENT";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("QtrungPrefs", MODE_PRIVATE);

        if (prefs.getBoolean("logged_in", false)) {
            showPanel();
        } else {
            showLogin();
        }
    }

    private void showLogin() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.rgb(12, 15, 30));

        TextView title = new TextView(this);
        title.setText("NOX-CLIENT");
        title.setTextColor(Color.CYAN);
        title.setTextSize(28);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        keyInput = new EditText(this);
        keyInput.setSingleLine(true);
        keyInput.setHint("Enter access key");
        keyInput.setTextColor(Color.WHITE);
        keyInput.setHintTextColor(Color.GRAY);

        Button login = new Button(this);
        login.setText("LOGIN");

        login.setOnClickListener(v -> {
            String key = keyInput.getText().toString().trim();

            if (ACCESS_KEY.equals(key)) {
                prefs.edit().putBoolean("logged_in", true).apply();
                showPanel();
            } else {
                Toast.makeText(
                    this,
                    "Sai Key",
                    Toast.LENGTH_SHORT
                ).show();
            }
        });

        layout.addView(title);
        layout.addView(keyInput);
        layout.addView(login);

        setContentView(layout);
    }

    private void showPanel() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.rgb(12, 15, 30));

        TextView title = new TextView(this);
        title.setText("QTRUNGFILE PANEL");
        title.setTextColor(Color.CYAN);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        TextView info = new TextView(this);
        info.setText("Panel started successfully");
        info.setTextColor(Color.WHITE);
        info.setTextSize(16);
        info.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(info);

        setContentView(layout);
    }
}
