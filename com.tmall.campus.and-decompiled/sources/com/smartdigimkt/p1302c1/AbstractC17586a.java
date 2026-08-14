package com.smartdigimkt.p1302c1;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.alipay.sdk.p048m.p079p.AbstractC3753e;
import com.smartdigimkt.p1432x0.AbstractC19191d;
import com.smartdigimkt.sdk.basead.express.web.BaseWebView;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c1.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17586a {
    /* JADX INFO: renamed from: a */
    public static void m76563a(WebView webView, String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = "javascript:window.WindVane.fireEvent('" + str + "', '');";
        } else {
            str3 = "javascript:window.WindVane.fireEvent('" + str + "','" + AbstractC17588c.m76566a(str2) + "');";
        }
        if (webView != null) {
            if ((webView instanceof BaseWebView) && ((BaseWebView) webView).isDestroyed()) {
                return;
            }
            try {
                webView.loadUrl(str3);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76562a(WebView webView) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC3753e.f5414l, "1.0.0");
            m76563a(webView, AbstractC19191d.f70766a, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception unused) {
            m76563a(webView, AbstractC19191d.f70766a, "");
        } catch (Throwable unused2) {
            m76563a(webView, AbstractC19191d.f70766a, "");
        }
    }
}
