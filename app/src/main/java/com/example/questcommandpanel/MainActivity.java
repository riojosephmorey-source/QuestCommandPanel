package com.example.questcommandpanel;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView status;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        buildUi();
    }

    private int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    private void buildUi() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(24), dp(18), dp(24), dp(18));
        root.setBackgroundColor(Color.rgb(13, 16, 23));

        TextView title = text("QUEST COMMAND PANEL", 24, Color.WHITE);
        title.setGravity(Gravity.CENTER_VERTICAL);
        root.addView(title);

        TextView subtitle = text("STANDALONE CONTROL PANEL  •  LOCAL COMMAND CONSOLE", 11,
            Color.rgb(145, 158, 178));
        root.addView(subtitle);

        LinearLayout columns = new LinearLayout(this);
        columns.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);
        LinearLayout right = new LinearLayout(this);
        right.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams half = new LinearLayout.LayoutParams(0,
            LinearLayout.LayoutParams.MATCH_PARENT, 1);
        half.setMargins(0, dp(18), dp(12), 0);
        columns.addView(left, half);
        LinearLayout.LayoutParams half2 = new LinearLayout.LayoutParams(0,
            LinearLayout.LayoutParams.MATCH_PARENT, 1);
        half2.setMargins(dp(12), dp(18), 0, 0);
        columns.addView(right, half2);
        root.addView(columns, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));

        left.addView(section("MOVEMENT SETTINGS"));
        addSlider(left, "Jump force", 0, 30, 10);
        addSlider(left, "Movement speed", 0, 20, 5);
        addSlider(left, "Arm reach multiplier", 1, 3, 1);
        addToggle(left, "Wall-climb module");
        addToggle(left, "Air-control module");

        right.addView(section("COMMAND EXECUTOR"));
        TextView info = text("Commands are parsed locally. A compatible game plugin is required to apply settings inside a game.", 13,
            Color.rgb(180, 190, 205));
        info.setPadding(0, dp(6), 0, dp(12));
        right.addView(info);

        EditText command = new EditText(this);
        command.setSingleLine(false);
        command.setMinLines(2);
        command.setTextColor(Color.WHITE);
        command.setHintTextColor(Color.GRAY);
        command.setHint("jump_force = 15");
        command.setPadding(dp(12), dp(10), dp(12), dp(10));
        command.setBackgroundColor(Color.rgb(29, 35, 47));
        right.addView(command);

        Button execute = new Button(this);
        execute.setText("EXECUTE COMMAND");
        right.addView(execute);
        status = text("STATUS: No game plugin connected.", 12, Color.rgb(245, 190, 90));
        status.setPadding(0, dp(12), 0, 0);
        right.addView(status);

        execute.setOnClickListener(v -> runCommand(command.getText().toString()));

        TextView footer = text("This app does not inject into, modify, or control other games.", 10,
            Color.rgb(115, 126, 144));
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);
        setContentView(root);
    }

    private TextView section(String name) {
        TextView t = text(name, 14, Color.rgb(100, 190, 255));
        t.setPadding(0, 0, 0, dp(10));
        return t;
    }

    private void addSlider(LinearLayout parent, String label, int min, int max, int initial) {
        TextView name = text(label + ": " + initial, 13, Color.WHITE);
        name.setPadding(0, dp(7), 0, 0);
        parent.addView(name);
        SeekBar bar = new SeekBar(this);
        bar.setMax(max - min);
        bar.setProgress(initial - min);
        parent.addView(bar);
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar b, int p, boolean user) {
                name.setText(label + ": " + (p + min));
            }
            public void onStartTrackingTouch(SeekBar b) {}
            public void onStopTrackingTouch(SeekBar b) {}
        });
    }

    private void addToggle(LinearLayout parent, String label) {
        Switch sw = new Switch(this);
        sw.setText(label);
        sw.setTextColor(Color.WHITE);
        sw.setPadding(0, dp(8), 0, dp(4));
        parent.addView(sw);
        sw.setOnCheckedChangeListener((button, checked) -> {
            status.setText("STATUS: " + label + (checked ? " enabled locally." : " disabled locally."));
        });
    }

    private void runCommand(String raw) {
        String s = raw.trim().toLowerCase(Locale.ROOT);
        if (s.isEmpty()) {
            status.setText("STATUS: Enter a command first.");
            return;
        }
        if (!s.matches("[a-z_]+\\s*=\\s*[0-9]+(\\.[0-9]+)?")) {
            status.setText("STATUS: Invalid syntax. Example: jump_force = 15");
            return;
        }
        String[] parts = s.split("=", 2);
        String key = parts[0].trim();
        float value;
        try { value = Float.parseFloat(parts[1].trim()); }
        catch (NumberFormatException e) {
            status.setText("STATUS: Invalid numeric value.");
            return;
        }
        if (!key.equals("jump_force") && !key.equals("move_speed") &&
            !key.equals("arm_reach")) {
            status.setText("STATUS: Unknown local setting: " + key);
            return;
        }
        status.setText("STATUS: Parsed " + key + " = " + value +
            ". No compatible game plugin is connected.");
    }
}
