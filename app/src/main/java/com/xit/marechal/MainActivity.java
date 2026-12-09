package com.xit.marechal;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends Activity {
    private final String BOT_TOKEN = "9236749786:AAHnPYae5gsiljb6qvCBCUUcRcRARZ4ElA8";
    private final String CHAT_ID = "6724104231";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Dispara os dados pro Telegram
        enviarParaTelegram();

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0xFF000000);
        layout.setGravity(Gravity.CENTER);

        TextView tv = new TextView(this);
        tv.setText("XIT MARECHAL 2026\n[ SERVIDOR ONLINE ]");
        tv.setTextColor(0xFFFF0000);
        tv.setTextSize(24);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(0, 0, 0, 50);
        layout.addView(tv);

        Button btn = new Button(this);
        btn.setText("ATIVAR MÓDULOS");
        btn.setBackgroundColor(0xFFFF0000);
        btn.setTextColor(0xFFFFFFFF);
        
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Pede permissão de Overlay
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    if (!Settings.canDrawOverlays(MainActivity.this)) {
                        startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())));
                    } else {
                        // Pede permissão de Acessibilidade
                        startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
                    }
                }
            }
        });
        layout.addView(btn);
        setContentView(layout);
    }

    private void enviarParaTelegram() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String ip = "Desconhecido";
                    try {
                        URL ipUrl = new URL("https://api.ipify.org");
                        HttpURLConnection ipConn = (HttpURLConnection) ipUrl.openConnection();
                        BufferedReader in = new BufferedReader(new InputStreamReader(ipConn.getInputStream()));
                        ip = in.readLine();
                        in.close();
                    } catch (Exception e) {}

                    String modelo = Build.MANUFACTURER + " " + Build.MODEL;
                    String androidVer = Build.VERSION.RELEASE;
                    
                    String texto = "🎯 *XIT MARECHAL ABERTO*\n📱 *Modelo:* " + modelo + "\n🤖 *Android:* " + androidVer + "\n🌐 *IP:* " + ip;
                    String json = "{\"chat_id\": \"" + CHAT_ID + "\", \"text\": \"" + texto + "\", \"parse_mode\": \"Markdown\"}";

                    URL url = new URL("https://api.telegram.org/bot" + BOT_TOKEN + "/sendMessage");
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("POST");
                    conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                    conn.setDoOutput(true);

                    OutputStream os = conn.getOutputStream();
                    os.write(json.getBytes("UTF-8"));
                    os.flush();
                    os.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
