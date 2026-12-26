package com.nex.broadcast;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 30, 24, 24);
        layout.setBackgroundColor(Color.rgb(8, 15, 28));

        TextView title = new TextView(this);
        title.setText("NEX AI BROADCAST");
        title.setTextColor(Color.rgb(0, 230, 170));
        title.setTextSize(27);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 10);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("ONE PHONE ESPORTS CONTROL SYSTEM");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(12);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        addSpace();

        addButton("🎮  OPEN FREE FIRE MAX", v -> openGame());

        addButton("📊  TEAM SCOREBOARD", v ->
            showMessage("Team Scoreboard")
        );

        addButton("💀  KILL FEED", v ->
            showMessage("Kill Feed")
        );

        addButton("🎙  CASTER DESK", v ->
            showMessage("Caster Desk")
        );

        addButton("🎥  START SCREEN BROADCAST", v ->
            showMessage("Broadcast system will be configured next.")
        );

        addButton("⚙  SETTINGS", v ->
            showMessage("Settings")
        );

        TextView footer = new TextView(this);
        footer.setText("NEXT ERA • POWERED BY NEX");
        footer.setTextColor(Color.LTGRAY);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 35, 0, 0);
        layout.addView(footer);

        setContentView(layout);
    }

    void addSpace() {
        TextView space = new TextView(this);
        space.setHeight(25);
        layout.addView(space);
    }

    void addButton(String name, View.OnClickListener listener) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextColor(Color.WHITE);
        button.setTextSize(14);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(20, 65, 75)
            )
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 62
            );

        params.setMargins(0, 8, 0, 8);
        layout.addView(button, params);
        button.setOnClickListener(listener);
    }

    void openGame() {
        Intent intent = getPackageManager()
            .getLaunchIntentForPackage("com.dts.freefiremax");

        if (intent != null) {
            startActivity(intent);
        } else {
            showMessage("Free Fire MAX পাওয়া যায়নি।");
        }
    }

    void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
