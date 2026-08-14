package com.p1574uc.webview.internal;

import android.content.Context;
import android.util.AttributeSet;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.timing.TraceEvent;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.internal.android.C23749b;
import com.p1574uc.webview.internal.android.C23753f;
import com.p1574uc.webview.internal.android.C23760m;
import com.p1574uc.webview.internal.android.C23762o;
import com.p1574uc.webview.internal.android.CookieManagerAndroid;
import com.p1574uc.webview.internal.interfaces.ICookieManager;
import com.p1574uc.webview.internal.interfaces.ICoreFactory;
import com.p1574uc.webview.internal.interfaces.IGeolocationPermissions;
import com.p1574uc.webview.internal.interfaces.IMimeTypeMap;
import com.p1574uc.webview.internal.interfaces.ISdk2Core;
import com.p1574uc.webview.internal.interfaces.IServiceWorkerController;
import com.p1574uc.webview.internal.interfaces.IWebStorage;
import com.p1574uc.webview.internal.interfaces.IWebView;
import com.p1574uc.webview.internal.interfaces.IWebViewDatabase;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.webview.internal.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23763b {

    /* JADX INFO: renamed from: a */
    private static volatile ICoreFactory f74311a;

    /* JADX INFO: renamed from: d */
    private static ICoreFactory m81784d() {
        if (f74311a != null) {
            return f74311a;
        }
        synchronized (C23763b.class) {
            try {
                if (f74311a != null) {
                    return f74311a;
                }
                TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.INIT_CORE_FACTORY);
                try {
                    f74311a = (ICoreFactory) C23693f.m81569b("com.uc.sdk_glue.extension.CoreFactoryImpl", MUSConfig.INSTANCE);
                } finally {
                    try {
                    } finally {
                    }
                }
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
                return f74311a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81779a() {
        return m81784d() != null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81781b() {
        return WebView.getCoreType() == 3 && m81784d() != null;
    }

    /* JADX INFO: renamed from: a */
    public static ICookieManager m81776a(int i) {
        if (m81787f(i)) {
            return new CookieManagerAndroid();
        }
        return m81784d().getCookieManager();
    }

    /* JADX INFO: renamed from: b */
    public static IServiceWorkerController m81780b(int i) {
        if (m81787f(i)) {
            return null;
        }
        return m81784d().getServiceWorkerController();
    }

    /* JADX INFO: renamed from: c */
    public static IGeolocationPermissions m81782c(int i) {
        if (m81787f(i)) {
            return new C23749b();
        }
        return m81784d().getGeolocationPermissions();
    }

    /* JADX INFO: renamed from: d */
    public static IWebStorage m81785d(int i) {
        if (m81787f(i)) {
            return new C23760m();
        }
        return m81784d().getWebStorage();
    }

    /* JADX INFO: renamed from: e */
    public static IMimeTypeMap m81786e(int i) {
        if (m81787f(i)) {
            return new C23753f();
        }
        return m81784d().getMimeTypeMap();
    }

    /* JADX INFO: renamed from: f */
    private static boolean m81787f(int i) {
        C23766e.m81795a();
        return i == 2;
    }

    /* JADX INFO: renamed from: a */
    public static IWebView m81777a(Context context, AttributeSet attributeSet, Map<String, Object> map) {
        return m81784d().createWebView(context, attributeSet, map);
    }

    /* JADX INFO: renamed from: c */
    public static ISdk2Core m81783c() {
        if (m81781b()) {
            return m81784d().getSdk2CoreHost();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static IWebViewDatabase m81778a(Context context, int i) {
        if (m81787f(i)) {
            return new C23762o(context);
        }
        return m81784d().getWebViewDatabase(context);
    }
}
