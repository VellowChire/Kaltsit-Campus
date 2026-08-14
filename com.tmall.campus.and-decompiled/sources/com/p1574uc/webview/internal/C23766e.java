package com.p1574uc.webview.internal;

import android.content.Context;
import android.util.AttributeSet;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.C23689c;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.klog.C23705a;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.base.timing.TraceEvent;
import com.p1574uc.webview.export.WebSettings;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.extension.UCClient;
import com.p1574uc.webview.export.extension.UCExtension;
import com.p1574uc.webview.internal.android.WebViewAndroid;
import com.p1574uc.webview.internal.interfaces.IWebView;
import com.p1574uc.webview.internal.setup.C23811o;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.uc.webview.internal.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23766e {

    /* JADX INFO: renamed from: a */
    private static boolean f74321a = false;

    /* JADX INFO: renamed from: b */
    private static final AtomicInteger f74322b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    private static final AtomicInteger f74323c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d */
    private static final AtomicInteger f74324d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    private static final a f74325e = new a(0);

    /* JADX INFO: renamed from: com.uc.webview.internal.e$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f74327a;

        /* JADX INFO: renamed from: b */
        public final IWebView f74328b;

        /* JADX INFO: renamed from: c */
        public final C23767f f74329c;

        /* JADX INFO: renamed from: d */
        public final WebSettings f74330d;

        /* JADX INFO: renamed from: e */
        public final UCExtension f74331e;

        public /* synthetic */ b(int i, IWebView iWebView, C23767f c23767f, WebSettings webSettings, UCExtension uCExtension, byte b) {
            this(i, iWebView, c23767f, webSettings, uCExtension);
        }

        private b(int i, IWebView iWebView, C23767f c23767f, WebSettings webSettings, UCExtension uCExtension) {
            this.f74327a = i;
            this.f74328b = iWebView;
            this.f74329c = c23767f;
            this.f74330d = webSettings;
            this.f74331e = uCExtension;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81799b() {
        f74325e.m81808b();
    }

    /* JADX INFO: renamed from: c */
    public static int m81800c() {
        return f74322b.get();
    }

    /* JADX INFO: renamed from: d */
    public static int m81801d() {
        return f74323c.get();
    }

    /* JADX INFO: renamed from: a */
    public static void m81797a(int i, int i2) {
        if (i != 0) {
            String str = String.valueOf(i) + "(" + i2 + ")";
            Log.rInfo("WebViewFactory", "setCoreType:".concat(String.valueOf(str)));
            C23688b.m81545a("wk_ucbsCoreType" + f74324d.getAndIncrement(), str);
            f74322b.set(i);
            f74323c.set(i2);
            a aVar = f74325e;
            synchronized (aVar.f74326a) {
                try {
                    aVar.f74326a.notifyAll();
                } catch (Exception e) {
                    Log.m81520i("WebViewFactory", "lock", e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81802e() {
        return m81795a() == 2;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m81803f() {
        return f74322b.get() != 0;
    }

    /* JADX INFO: renamed from: a */
    public static void m81798a(boolean z) {
        f74321a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b m81796a(Context context, WebView webView, AttributeSet attributeSet, boolean z, boolean z2, Map<String, Object> map) {
        int i;
        IWebView iWebViewM81777a;
        TraceEvent traceEventScoped = TraceEvent.scoped("WebViewFactory.createWebView");
        try {
            if (f74321a || z) {
                i = 2;
            } else {
                if (!z2) {
                    a aVar = f74325e;
                    if (!a.m81805a()) {
                        if (!C23811o.m82213b().m82223f()) {
                            Log.rInfo("WebViewFactory", "no init task fallback to system", new Throwable());
                            m81797a(2, 5);
                        } else {
                            TraceEvent traceEventScoped2 = TraceEvent.scoped(StartupTimingKeys.FIRST_EXPORT_WEBVIEW_WAIT);
                            try {
                                aVar.m81809c();
                                if (traceEventScoped2 != null) {
                                    traceEventScoped2.close();
                                }
                            } finally {
                            }
                        }
                    }
                }
                i = f74322b.get();
                if (i == 0) {
                }
            }
            boolean z3 = 2 == i;
            Log.m81515d("WebViewFactory", "createWebView(forceSys=" + z + ", creatingSysWin=" + f74321a + ", useSys=" + z3 + ")=" + i);
            if (z3) {
                iWebViewM81777a = WebViewAndroid.create(context, attributeSet, webView);
            } else {
                iWebViewM81777a = C23763b.m81777a(context, attributeSet, map);
            }
            iWebViewM81777a.setOverrideObject(webView);
            if (iWebViewM81777a.getExtension() != null) {
                iWebViewM81777a.getExtension().setClient(new UCClient());
            }
            WebSettings settingsInner = iWebViewM81777a.getSettingsInner();
            settingsInner.setMixedContentMode(0);
            b bVar = new b(i, iWebViewM81777a, new C23767f(context.getApplicationContext(), iWebViewM81777a), settingsInner, z3 ? null : new UCExtension(iWebViewM81777a), (byte) 0);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return bVar;
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.e$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {

        /* JADX INFO: renamed from: a */
        final Object f74326a;

        private a() {
            this.f74326a = new Object();
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static boolean m81805a() {
            return C23766e.m81803f();
        }

        /* JADX INFO: renamed from: c */
        public final void m81809c() {
            int intValue = GlobalSettings.getIntValue(160);
            boolean boolValue = GlobalSettings.getBoolValue(95);
            boolean z = intValue < 0;
            String str = String.format("maxWaitMillis:%d, untilFinished:%b, canFallbackSystem:%b", Integer.valueOf(intValue), Boolean.valueOf(z), Boolean.valueOf(boolValue));
            Log.m81521w("WebViewFactory", "waitForInit ".concat(str));
            long j = intValue;
            C23688b.m81545a("ucbsInitWait", String.format("%s, ts:%s", str, C23705a.m81662b(j)));
            C23689c c23689c = new C23689c();
            while (!m81806d()) {
                m81807e();
                if (!z && c23689c.m81553a() >= j) {
                    break;
                }
            }
            long jM81553a = c23689c.m81553a();
            synchronized (a.class) {
                try {
                    if (!C23766e.m81803f()) {
                        if (boolValue) {
                            Log.m81521w("WebViewFactory", "waitForInit timeout fallback to system");
                            C23766e.m81797a(2, 4);
                        } else {
                            Log.m81521w("WebViewFactory", String.format("Thread [%s] waitting for init is up to [%s] milis.", Thread.currentThread().getName(), String.valueOf(intValue)));
                            ErrorCode.INIT_WAIT_TIMEOUT.report();
                        }
                    }
                    Log.m81515d("WebViewFactory", "waitForInit(untilFinished:" + z + ", maxWaitMillis:" + intValue + ", realWaiMillist:" + jM81553a + ")=" + C23766e.f74322b.get());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private void m81807e() {
            synchronized (this.f74326a) {
                try {
                    this.f74326a.wait(200L);
                } catch (Exception e) {
                    Log.m81520i("WebViewFactory", "lock", e);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        private static boolean m81806d() {
            if (C23766e.m81803f()) {
                return true;
            }
            C23811o c23811oM82213b = C23811o.m82213b();
            return c23811oM82213b.f74770a.m82123a(4096) || c23811oM82213b.f74770a.m82123a(8192);
        }

        /* JADX INFO: renamed from: b */
        public final void m81808b() {
            if (C23766e.m81803f()) {
                return;
            }
            m81809c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81795a() {
        f74325e.m81808b();
        return f74322b.get();
    }
}
