package com.smartdigimkt.p1438y0;

import android.webkit.WebView;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y0.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19214a {
    /* JADX INFO: renamed from: a */
    public static void m78197a(MraidBaseWebView mraidBaseWebView, HashMap map) {
        if (map.size() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String string = jSONObject.toString();
        try {
            string = URLEncoder.encode(string, "UTF-8");
        } catch (Throwable unused) {
        }
        m78196a(mraidBaseWebView, "javascript:window.mraidbridge.fireChangeEvent(" + string + ");");
    }

    /* JADX INFO: renamed from: a */
    public static void m78196a(WebView webView, String str) {
        if (webView != null) {
            try {
                webView.loadUrl(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
