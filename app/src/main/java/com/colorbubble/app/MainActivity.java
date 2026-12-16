package com.colorbubble.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.net.Uri;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 60, 40, 40);
        layout.setGravity(Gravity.CENTER);

        TextView title = new TextView(this);
        title.setText("Color Bubble");
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("ระบบตรวจจับบับเบิ้ลสีแดงและสีม่วง\nไม่กดบับเบิ้ลสีรุ้ง");
        info.setTextSize(16);
        info.setGravity(Gravity.CENTER);
        info.setPadding(0, 30, 0, 30);
        layout.addView(info);

        Button permission = new Button(this);
        permission.setText("อนุญาตให้แสดงทับหน้าจอ");
        permission.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        });
        layout.addView(permission);

        TextView status = new TextView(this);
        status.setText("สถานะ: ยังไม่ได้เริ่มระบบตรวจจับสี");
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 30, 0, 0);
        layout.addView(status);

        setContentView(layout);
    }
}
