package com.miragetv.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

public class MainActivity extends Activity {
    private final String[] labels = {"DTV • ANTENNE", "ATV", "HDMI 1", "HDMI 2", "AV", "APPLICATIONS"};
    private final String[] codes = {"DTV", "ATV", "HDMI 1", "HDMI 2", "AV", "APPS"};
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(34), dp(24), dp(34), dp(20));
        root.setBackgroundResource(R.drawable.manga_background);

        TextView brand = new TextView(this);
        brand.setText("MIRAGE TV");
        brand.setTextColor(Color.WHITE);
        brand.setTextSize(30);
        brand.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(brand);

        TextView subtitle = new TextView(this);
        subtitle.setText("MANGA EDITION  •  CHOOSE YOUR WORLD");
        subtitle.setTextColor(Color.rgb(160, 220, 255));
        subtitle.setTextSize(12);
        subtitle.setPadding(0, dp(2), 0, dp(14));
        root.addView(subtitle);

        TextView hero = new TextView(this);
        hero.setText("YOUR WORLD.\\nYOUR SCREEN.");
        hero.setTextColor(Color.WHITE);
        hero.setTextSize(25);
        hero.setTypeface(Typeface.DEFAULT_BOLD);
        hero.setGravity(Gravity.CENTER_VERTICAL);
        hero.setPadding(dp(18), dp(10), dp(18), dp(10));
        hero.setBackgroundColor(Color.argb(175, 18, 28, 55));
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1, dp(88));
        hp.bottomMargin = dp(16);
        root.addView(hero, hp);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(3);
        for (int i = 0; i < labels.length; i++) {
            final int index = i;
            Button b = new Button(this);
            b.setText(labels[i]);
            b.setAllCaps(false);
            b.setTextColor(Color.WHITE);
            b.setTextSize(14);
            b.setTypeface(Typeface.DEFAULT_BOLD);
            b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(34, 48, 78)));
            b.setFocusable(true);
            b.setOnClickListener(v -> onTile(index));
            GridLayout.LayoutParams p = new GridLayout.LayoutParams();
            p.width = 0;
            p.height = dp(76);
            p.columnSpec = GridLayout.spec(i % 3, 1f);
            p.rowSpec = GridLayout.spec(i / 3);
            p.setMargins(dp(5), dp(5), dp(5), dp(5));
            grid.addView(b, p);
        }
        root.addView(grid, new LinearLayout.LayoutParams(-1, dp(172)));

        TextView note = new TextView(this);
        note.setText("Prototype 0.1 • Les commandes des sources seront activées après vérification du firmware HiSilicon.");
        note.setTextColor(Color.WHITE);
        note.setTextSize(10);
        note.setPadding(0, dp(12), 0, 0);
        root.addView(note);
        setContentView(root);
        grid.getChildAt(0).requestFocus();
    }

    private void onTile(int index) {
        if (index == 5) { openApps(); return; }
        Toast.makeText(this, codes[index] + " : commande de source à identifier sur le firmware HiSilicon.", Toast.LENGTH_LONG).show();
    }

    private void openApps() {
        PackageManager pm = getPackageManager();
        Intent query = new Intent(Intent.ACTION_MAIN);
        query.addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER);
        List<ResolveInfo> apps = pm.queryIntentActivities(query, 0);
        StringBuilder names = new StringBuilder("Applications TV détectées :\\n");
        int count = 0;
        for (ResolveInfo ri : apps) {
            if (ri.activityInfo.packageName.equals(getPackageName())) continue;
            names.append("• ").append(ri.loadLabel(pm)).append("\\n");
            if (++count >= 12) break;
        }
        if (count == 0) names.append("Aucune application TV détectée.");
        new android.app.AlertDialog.Builder(this).setTitle("Applications").setMessage(names.toString()).setPositiveButton("OK", null).show();
    }
}
