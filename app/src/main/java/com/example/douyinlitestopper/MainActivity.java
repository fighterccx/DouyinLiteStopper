package com.example.douyinlitestopper;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    // Douyin Lite (China mainland) package name
    private static final String DOUYIN_LITE_PACKAGE = "com.ss.android.ugc.aweme.lite";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(28), dp(28), dp(28), dp(28));
        root.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("抖音極速版");
        title.setTextColor(Color.rgb(25, 25, 25));
        title.setTextSize(26);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView hint = new TextView(this);
        hint.setText("點擊下方按鈕，前往系統應用程式資訊頁");
        hint.setTextColor(Color.GRAY);
        hint.setTextSize(14);
        hint.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams hintParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        hintParams.topMargin = dp(14);
        root.addView(hint, hintParams);

        Button stopButton = new Button(this);
        stopButton.setText("強制停止");
        stopButton.setTextSize(18);
        stopButton.setTextColor(Color.WHITE);
        stopButton.setAllCaps(false);
        stopButton.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(217, 45, 32)));
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(58));
        buttonParams.topMargin = dp(36);
        root.addView(stopButton, buttonParams);

        TextView note = new TextView(this);
        note.setText("接著請在 Android 系統頁面再按一次「強制停止」。\n本工具不會自行關閉或清除抖音資料。");
        note.setTextColor(Color.DKGRAY);
        note.setTextSize(13);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        noteParams.topMargin = dp(22);
        root.addView(note, noteParams);

        stopButton.setOnClickListener(v -> openAppSettings());
        setContentView(root);
    }

    private void openAppSettings() {
        try {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            intent.setData(Uri.parse("package:" + DOUYIN_LITE_PACKAGE));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this,
                    "無法開啟抖音極速版資訊頁，請確認已安裝中國大陸版抖音極速版。",
                    Toast.LENGTH_LONG).show();
        }
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
