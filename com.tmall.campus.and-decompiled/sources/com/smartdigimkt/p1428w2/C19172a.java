package com.smartdigimkt.p1428w2;

import android.text.TextUtils;
import android.webkit.WebView;
import com.smartdigimkt.p1403s2.AbstractC18846h;
import com.smartdigimkt.p1403s2.C18842d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: renamed from: com.smartdigimkt.w2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19172a {

    /* JADX INFO: renamed from: a */
    public static volatile C19172a f70605a;

    /* JADX INFO: renamed from: a */
    public static C19172a m78099a() {
        if (f70605a == null) {
            synchronized (C19172a.class) {
                try {
                    if (f70605a == null) {
                        f70605a = new C19172a();
                    }
                } finally {
                }
            }
        }
        return f70605a;
    }

    /* JADX INFO: renamed from: b */
    public final void m78104b(WebView webView, String str, String str2) {
        try {
            if ((webView instanceof WTWebView) && ((WTWebView) webView).isDestroyed()) {
                return;
            }
            webView.loadUrl(m78100a(str, str2));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m78106b(Object obj, String str) {
        final String str2;
        if (obj instanceof C18842d) {
            final C18842d c18842d = (C18842d) obj;
            if (TextUtils.isEmpty(str)) {
                str2 = "javascript:window.ATWebTPL.onSuccess('" + c18842d.f68832g + "','');";
            } else {
                String[] strArr = AbstractC18846h.f68839a;
                if (!TextUtils.isEmpty(str)) {
                    str = AbstractC19240d.m78249b(str);
                }
                str2 = "javascript:window.ATWebTPL.onSuccess('" + c18842d.f68832g + "','" + str + "');";
            }
            String str3 = c18842d.f68832g;
            C19202e.m78157a().m78162a(new Runnable() { // from class: com.smartdigimkt.w2.a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m78105b(c18842d, str2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m78100a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "javascript:window.ATWebTPL.fireEvent('" + str + "', '');";
        }
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str2)) {
            str2 = AbstractC19240d.m78249b(str2);
        }
        return "javascript:window.ATWebTPL.fireEvent('" + str + "','" + str2 + "');";
    }

    /* JADX INFO: renamed from: a */
    public final void m78101a(final WebView webView, final String str, final String str2) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        C19202e.m78157a().m78162a(new Runnable() { // from class: com.smartdigimkt.w2.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m78104b(webView, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m78105b(C18842d c18842d, String str) {
        WTWebView wTWebView = c18842d.f68826a;
        if (wTWebView == null || wTWebView.isDestroyed()) {
            return;
        }
        try {
            c18842d.f68826a.loadUrl(str);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78103a(Object obj, String str) {
        final String str2;
        if (obj instanceof C18842d) {
            final C18842d c18842d = (C18842d) obj;
            if (TextUtils.isEmpty(str)) {
                str2 = "javascript:window.ATWebTPL.onFailure('" + c18842d.f68832g + "','');";
            } else {
                String[] strArr = AbstractC18846h.f68839a;
                if (!TextUtils.isEmpty(str)) {
                    str = AbstractC19240d.m78249b(str);
                }
                str2 = "javascript:window.ATWebTPL.onFailure('" + c18842d.f68832g + "','" + str + "');";
            }
            String str3 = c18842d.f68832g;
            C19202e.m78157a().m78162a(new Runnable() { // from class: com.smartdigimkt.w2.a$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m78102a(c18842d, str2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78102a(C18842d c18842d, String str) {
        WTWebView wTWebView = c18842d.f68826a;
        if (wTWebView == null || wTWebView.isDestroyed()) {
            return;
        }
        try {
            c18842d.f68826a.loadUrl(str);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
