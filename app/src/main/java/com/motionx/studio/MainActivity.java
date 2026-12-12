package com.motionx.studio;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends Activity {
    private EditorView editor;
    private LinearLayout layerContainer;
    private TextView timeLabel;
    private Button playButton;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final ArrayList<String> layerNames = new ArrayList<>();
    private boolean playing = false;
    private long startedAt;
    private float playhead = 0f;
    private final Runnable ticker = new Runnable() {
        @Override public void run() {
            if (!playing) return;
            playhead = Math.min(10f, (System.currentTimeMillis() - startedAt) / 1000f);
            updateTime();
            editor.setPlayhead(playhead);
            if (playhead >= 10f) {
                playing = false;
                playButton.setText("▶");
            } else handler.postDelayed(this, 33);
        }
    };

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        editor = findViewById(R.id.editorView);
        layerContainer = findViewById(R.id.layerContainer);
        timeLabel = findViewById(R.id.timeLabel);
        playButton = findViewById(R.id.playButton);

        addLayer("Text 01", true);
        findViewById(R.id.addTextButton).setOnClickListener(v -> addLayer("Text " + (layerNames.size() + 1), true));
        findViewById(R.id.addShapeButton).setOnClickListener(v -> addLayer("Shape " + (layerNames.size() + 1), false));
        playButton.setOnClickListener(v -> togglePlayback());
        findViewById(R.id.resetButton).setOnClickListener(v -> {
            playing = false; handler.removeCallbacks(ticker); playhead = 0f;
            playButton.setText("▶"); updateTime(); editor.setPlayhead(0f);
        });
    }

    private void addLayer(String name, boolean text) {
        layerNames.add(name);
        editor.addObject(name, text);
        TextView row = new TextView(this);
        row.setText("▰   " + name + "        ●");
        row.setTextColor(0xFFE4DAF8);
        row.setTextSize(12);
        row.setPadding(12, 12, 24, 12);
        row.setBackgroundColor(layerNames.size() % 2 == 0 ? 0xFF211B2D : 0xFF191522);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(190, 42);
        lp.bottomMargin = 4;
        layerContainer.addView(row, lp);
        row.setOnClickListener(v -> {
            for (int i = 0; i < layerContainer.getChildCount(); i++)
                layerContainer.getChildAt(i).setBackgroundColor(0xFF191522);
            row.setBackgroundColor(0xFF382852);
            editor.selectObject(layerNames.indexOf(name));
        });
        editor.selectObject(layerNames.size() - 1);
    }

    private void togglePlayback() {
        if (playing) {
            playing = false; handler.removeCallbacks(ticker); playButton.setText("▶");
        } else {
            if (playhead >= 10f) playhead = 0f;
            playing = true;
            startedAt = System.currentTimeMillis() - (long)(playhead * 1000);
            playButton.setText("Ⅱ");
            handler.post(ticker);
        }
    }

    private void updateTime() {
        int sec = (int) playhead;
        int cs = (int)((playhead - sec) * 100);
        timeLabel.setText(String.format(Locale.US, "00:%02d.%02d / 00:10.00", sec, cs));
    }

    @Override protected void onDestroy() {
        super.onDestroy();
        playing = false;
        handler.removeCallbacks(ticker);
    }
}
