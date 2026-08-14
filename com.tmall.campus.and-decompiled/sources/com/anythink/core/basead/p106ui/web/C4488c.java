package com.anythink.core.basead.p106ui.web;

import android.webkit.WebView;
import com.anythink.core.common.p121h.AbstractC4681w;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.basead.ui.web.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4488c {

    /* JADX INFO: renamed from: a */
    AbstractC4681w f10523a;

    /* JADX INFO: renamed from: b */
    JSONObject f10524b;

    /* JADX INFO: renamed from: c */
    HashMap<String, Boolean> f10525c = new HashMap<>(3);

    public C4488c(AbstractC4681w abstractC4681w) {
        JSONObject jSONObject;
        this.f10523a = abstractC4681w;
        if (abstractC4681w != null) {
            try {
                jSONObject = new JSONObject(abstractC4681w.m10452F());
            } catch (Throwable unused) {
                return;
            }
        } else {
            jSONObject = null;
        }
        this.f10524b = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m7530a(WebView webView, String str) {
        JSONObject jSONObject = this.f10524b;
        if (jSONObject == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && str != null && str.contains(next) && this.f10525c.get(next) == null) {
                    this.f10525c.put(next, Boolean.TRUE);
                    webView.loadUrl(this.f10524b.optString(next));
                }
            }
        } catch (Throwable unused) {
        }
    }
}
