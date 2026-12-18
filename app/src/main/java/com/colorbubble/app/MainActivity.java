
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
        layout.setPadding(40, 40, 40, 40);
        layout.setGravity(Gravity.CENTER);

        TextView title = new TextView(this);
        title.setText("ColorBubble");
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("ระบบแตะลูกบอลสีแดงและสีม่วงอัตโนมัติ");
        info.setTextSize(16);
        info.setGravity(Gravity.CENTER);
        layout.addView(info);

        Button permission = new Button(this);
        permission.setText("เปิดสิทธิ์ Overlay");
        permission.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });
        layout.addView(permission);

        TextView status = new TextView(this);
        status.setText("สถานะ: รอเปิดใช้งาน");
        status.setTextSize(18);
        status.setGravity(Gravity.CENTER);
        layout.addView(status);

        setContentView(layout);
    }
}
