package com.wormgpt.aimbot;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    static {
        System.loadLibrary("aimbot");
    }

    private native void startBot();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("WormGPT Aim Trainer");
        title.setTextColor(Color.GREEN);
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);

        Button start = new Button(this);
        start.setText("START TRAINING");

        layout.addView(title);
        layout.addView(start);

        setContentView(layout);
    }
}
