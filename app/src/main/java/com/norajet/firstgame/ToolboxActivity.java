package com.norajet.firstgame;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.ComponentActivity;

// 实验4-2：用隐式 Intent 调用系统应用
public class ToolboxActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab4_toolbox);

        findViewById(R.id.lab4_btn_web).setOnClickListener(v ->
                open(new Intent(Intent.ACTION_VIEW, Uri.parse("https://developer.android.com"))));

        findViewById(R.id.lab4_btn_dial).setOnClickListener(v ->
                open(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:10086"))));

        findViewById(R.id.lab4_btn_sms).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:10086"));
            intent.putExtra("sms_body", "你好，这是一条测试短信");
            open(intent);
        });

        findViewById(R.id.lab4_btn_map).setOnClickListener(v ->
                open(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("geo:0,0?q=" + Uri.encode("福州大学")))));

        findViewById(R.id.lab4_btn_email).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:test@example.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "实验4：Intent 测试");
            intent.putExtra(Intent.EXTRA_TEXT, "这是一封用于测试的邮件。");
            open(intent);
        });

        findViewById(R.id.lab4_btn_share).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "我正在完成 Android Intent 实验。");
            open(Intent.createChooser(intent, getString(R.string.lab4_share_text)));
        });

        findViewById(R.id.lab4_btn_settings).setOnClickListener(v ->
                open(new Intent(android.provider.Settings.ACTION_SETTINGS)));
    }

    // 统一启动：目标应用不存在时提示而不是崩溃
    private void open(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.lab4_no_app, Toast.LENGTH_SHORT).show();
        }
    }
}
