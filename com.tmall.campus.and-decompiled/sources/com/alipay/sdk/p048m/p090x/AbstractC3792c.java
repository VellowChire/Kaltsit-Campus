package com.alipay.sdk.p048m.p090x;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.alipay.sdk.m.x.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3792c extends FrameLayout {

    /* JADX INFO: renamed from: c */
    public static final String f5671c = "v1";

    /* JADX INFO: renamed from: d */
    public static final String f5672d = "v2";

    /* JADX INFO: renamed from: a */
    public Activity f5673a;

    /* JADX INFO: renamed from: b */
    public final String f5674b;

    public AbstractC3792c(Activity activity, String str) {
        super(activity);
        this.f5673a = activity;
        this.f5674b = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo3084a(String str);

    /* JADX INFO: renamed from: a */
    public void m3085a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        CookieSyncManager.createInstance(this.f5673a.getApplicationContext()).sync();
        CookieManager.getInstance().setCookie(str, str2);
        CookieSyncManager.getInstance().sync();
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo3087b();

    /* JADX INFO: renamed from: c */
    public abstract void mo3088c();

    /* JADX INFO: renamed from: a */
    public boolean m3086a() {
        return f5671c.equals(this.f5674b);
    }

    /* JADX INFO: renamed from: a */
    public static void m3083a(WebView webView) {
        if (webView != null) {
            try {
                webView.resumeTimers();
            } catch (Throwable unused) {
            }
        }
    }
}
