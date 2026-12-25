package com.tanvir.routermanager;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.JavascriptInterface;
import android.content.SharedPreferences;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends Activity {
    private WebView web;
    private SharedPreferences prefs;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("router", MODE_PRIVATE);
        web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        web.addJavascriptInterface(new Bridge(), "Android");
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    private String address() {
        String a = prefs.getString("address", "192.168.1.1").trim();
        if (a.startsWith("http://") || a.startsWith("https://")) return a;
        return "http://" + a;
    }

    public class Bridge {
        @JavascriptInterface public String getAddress() {
            return prefs.getString("address", "192.168.1.1");
        }
        @JavascriptInterface public void saveAddress(String a) {
            if (a == null) return;
            a = a.trim().replace("http://", "").replace("https://", "");
            if (a.contains("/") || a.contains(" ")) return;
            prefs.edit().putString("address", a).apply();
        }
        @JavascriptInterface public void openAdmin() {
            handler.post(() -> web.loadUrl(address()));
        }
        @JavascriptInterface public void checkRouter() {
            final String target = address();
            new Thread(() -> {
                boolean ok = false;
                HttpURLConnection c = null;
                try {
                    c = (HttpURLConnection) new URL(target).openConnection();
                    c.setConnectTimeout(3500);
                    c.setReadTimeout(3500);
                    c.setInstanceFollowRedirects(true);
                    c.setRequestMethod("GET");
                    int code = c.getResponseCode();
                    ok = code >= 200 && code < 500;
                } catch (Exception ignored) {
                } finally {
                    if (c != null) c.disconnect();
                }
                final boolean result = ok;
                handler.post(() -> web.evaluateJavascript("setRouterStatus(" + result + ")", null));
            }).start();
        }
        @JavascriptInterface public void showDashboard() {
            handler.post(() -> web.loadUrl("file:///android_asset/index.html"));
        }
        @JavascriptInterface public void openExternalHelp() {
            handler.post(() -> {
                Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.mercusys.com/"));
                startActivity(i);
            });
        }
    }

    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
