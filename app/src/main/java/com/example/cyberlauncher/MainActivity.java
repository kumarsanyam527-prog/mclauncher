package com.example.cyberlauncher;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.AlarmClock;
import android.provider.MediaStore;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#24245C"));
        root.setPadding(48, 80, 48, 48);

        // Pixel-style Clock
        TextClock clock = new TextClock(this);
        clock.setFormat12Hour("hh:mm");
        clock.setFormat24Hour("HH:mm");
        clock.setTextColor(Color.WHITE);
        clock.setTextSize(56);
        clock.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        root.addView(clock);

        // Date
        TextClock date = new TextClock(this);
        date.setFormat12Hour("EEEE, dd MMMM");
        date.setFormat24Hour("EEEE, dd MMMM");
        date.setTextColor(Color.parseColor("#D0D0FF"));
        date.setTextSize(18);
        date.setTypeface(Typeface.MONOSPACE);
        date.setPadding(0, 8, 0, 40);
        root.addView(date);

        // "Search the world..." Bar
        EditText search = new EditText(this);
        search.setHint("Search the world...");
        search.setHintTextColor(Color.parseColor("#AAAAAA"));
        search.setTextColor(Color.WHITE);
        search.setTypeface(Typeface.MONOSPACE);
        search.setPadding(32, 24, 32, 24);
        GradientDrawable searchBg = new GradientDrawable();
        searchBg.setColor(Color.parseColor("#1A1A3A"));
        searchBg.setStroke(4, Color.parseColor("#6E6E9E"));
        search.setBackground(searchBg);
        root.addView(search);

        // 8 Blocky App Icons Grid (2 rows x 4 cols)
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);
        grid.setRowCount(2);
        LinearLayout.LayoutParams gridParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        gridParams.setMargins(0, 48, 0, 24);
        grid.setLayoutParams(gridParams);

        addBlockIcon(grid, "Camera", "#6B7280", () -> startActivity(new Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)));
        addBlockIcon(grid, "Photos", "#2E9E66", () -> startActivity(Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_GALLERY)));
        addBlockIcon(grid, "Maps", "#C47D3B", () -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0"))));
        addBlockIcon(grid, "Music", "#8B5CF6", () -> startActivity(Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_MUSIC)));
        addBlockIcon(grid, "Clock", "#C04A3A", () -> startActivity(new Intent(AlarmClock.ACTION_SHOW_ALARMS)));
        addBlockIcon(grid, "Settings", "#6B7280", () -> startActivity(new Intent(Settings.ACTION_SETTINGS)));
        addBlockIcon(grid, "Chat", "#3B82C4", () -> startActivity(Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_MESSAGING)));
        addBlockIcon(grid, "Browser", "#D49B2A", () -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))));
        root.addView(grid);

        // Bottom Minecraft Hotbar Dock
        LinearLayout dock = new LinearLayout(this);
        dock.setOrientation(LinearLayout.HORIZONTAL);
        dock.setGravity(Gravity.CENTER);
        dock.setPadding(16, 16, 16, 16);
        GradientDrawable dockBg = new GradientDrawable();
        dockBg.setColor(Color.parseColor("#3A3A4A"));
        dockBg.setStroke(6, Color.parseColor("#CCCCCC"));
        dock.setBackground(dockBg);

        addDockIcon(dock, "Call", "#2E9E66", () -> startActivity(new Intent(Intent.ACTION_DIAL)));
        addDockIcon(dock, "Chat", "#3B82C4", () -> startActivity(Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_MESSAGING)));
        addDockIcon(dock, "Web", "#D49B2A", () -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))));
        addDockIcon(dock, "Cam", "#6B7280", () -> startActivity(new Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)));
        root.addView(dock);

        setContentView(root);
    }

    private void addBlockIcon(GridLayout parent, String label, String colorHex, Runnable action) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);
        GridLayout.LayoutParams p = new GridLayout.LayoutParams();
        p.width = 0;
        p.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        p.setMargins(8, 16, 8, 16);
        item.setLayoutParams(p);

        View box = new View(this);
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(130, 130);
        box.setLayoutParams(bp);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.parseColor(colorHex));
        bg.setStroke(6, Color.parseColor("#FFFFFF"));
        box.setBackground(bg);

        TextView tv = new TextView(this);
        tv.setText(label);
        tv.setTextColor(Color.WHITE);
        tv.setTextSize(12);
        tv.setTypeface(Typeface.MONOSPACE);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(0, 8, 0, 0);

        item.addView(box);
        item.addView(tv);
        item.setOnClickListener(v -> { try { action.run(); } catch (Exception ignored) {} });
        parent.addView(item);
    }

    private void addDockIcon(LinearLayout parent, String label, String colorHex, Runnable action) {
        TextView btn = new TextView(this);
        btn.setText(label);
        btn.setTextColor(Color.WHITE);
        btn.setTextSize(12);
        btn.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        btn.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, 130, 1f);
        p.setMargins(10, 0, 10, 0);
        btn.setLayoutParams(p);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.parseColor(colorHex));
        bg.setStroke(4, Color.parseColor("#222222"));
        btn.setBackground(bg);
        btn.setOnClickListener(v -> { try { action.run(); } catch (Exception ignored) {} });
        parent.addView(btn);
    }
}
