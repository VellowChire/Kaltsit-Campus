package com.smartdigimkt.p1378o2;

import android.webkit.WebView;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.o2.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18398c {

    /* JADX INFO: renamed from: a */
    public final JSONObject f68094a;

    /* JADX INFO: renamed from: b */
    public final HashMap f68095b = new HashMap(3);

    public C18398c(AbstractC18074c abstractC18074c) {
        JSONObject jSONObject;
        if (abstractC18074c != null) {
            try {
                jSONObject = new JSONObject(abstractC18074c.f66793y);
            } catch (Throwable unused) {
                return;
            }
        } else {
            jSONObject = null;
        }
        this.f68094a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m77393a(WebView webView, String str) {
        JSONObject jSONObject = this.f68094a;
        if (jSONObject == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && str != null && str.contains(next) && this.f68095b.get(next) == null) {
                    this.f68095b.put(next, Boolean.TRUE);
                    webView.loadUrl(this.f68094a.optString(next));
                }
            }
        } catch (Throwable unused) {
        }
    }
}
