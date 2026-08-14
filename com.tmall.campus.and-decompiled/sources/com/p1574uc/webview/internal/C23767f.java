package com.p1574uc.webview.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.export.media.MessageID;
import com.p1574uc.webview.internal.C23764c;
import com.p1574uc.webview.internal.interfaces.IPlatformPort;
import com.p1574uc.webview.internal.interfaces.IWebView;
import com.p1574uc.webview.internal.stats.C23829i;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.uc.webview.internal.f */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23767f {

    /* JADX INFO: renamed from: j */
    private static C23764c f74338j;

    /* JADX INFO: renamed from: c */
    public boolean f74340c;

    /* JADX INFO: renamed from: d */
    public int f74341d = -1;

    /* JADX INFO: renamed from: e */
    public int f74342e = -1;

    /* JADX INFO: renamed from: k */
    private Context f74343k;

    /* JADX INFO: renamed from: g */
    private static final Handler f74335g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h */
    private static final LinkedHashSet<IWebView> f74336h = new LinkedHashSet<>();

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f74332a = new AtomicInteger();

    /* JADX INFO: renamed from: b */
    public static final AtomicInteger f74333b = new AtomicInteger();

    /* JADX INFO: renamed from: i */
    private static boolean f74337i = false;

    /* JADX INFO: renamed from: l */
    private static final Runnable f74339l = new Runnable() { // from class: com.uc.webview.internal.f.1
        @Override // java.lang.Runnable
        public final void run() {
            try {
                Iterator it = C23767f.f74336h.iterator();
                while (it.hasNext()) {
                    if (((IWebView) it.next()).getView().getWindowVisibility() == 0) {
                        return;
                    }
                }
                if (C23767f.f74337i) {
                    C23767f.m81818e();
                    Log.m81515d("WebViewStatusMonitor", MessageID.onPause);
                    IPlatformPort iPlatformPort = IPlatformPort.Instance.get();
                    if (iPlatformPort != null) {
                        iPlatformPort.onPause();
                    }
                    C23829i.m82347a().m82364a(false);
                }
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: f */
    public static final a f74334f = new a(0);

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m81818e() {
        f74337i = false;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m81811a(IWebView iWebView) {
        String url = iWebView.getUrl();
        if (url == null || url.isEmpty()) {
            return Integer.toHexString(iWebView.hashCode());
        }
        if (url.length() > 40) {
            return url.substring(0, 40) + "...@" + Integer.toHexString(iWebView.hashCode());
        }
        return url + DinamicConstant.DINAMIC_PREFIX_AT + Integer.toHexString(iWebView.hashCode());
    }

    public C23767f(Context context, IWebView iWebView) {
        this.f74343k = context;
        boolean z = iWebView.getExtension() != null;
        this.f74340c = z;
        if (z && f74338j == null) {
            C23764c c23764c = new C23764c(context);
            f74338j = c23764c;
            c23764c.f74314b = new b(context);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            c23764c.f74313a.registerReceiver(c23764c, intentFilter);
            if (C23764c.m81789a((PowerManager) c23764c.f74313a.getSystemService("power"))) {
                C23764c.a aVar = c23764c.f74314b;
                if (aVar != null) {
                    aVar.mo81790a();
                    return;
                }
                return;
            }
            C23764c.a aVar2 = c23764c.f74314b;
            if (aVar2 != null) {
                aVar2.mo81791b();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81814b(IWebView iWebView) {
        Log.m81515d("WebViewStatusMonitor", "onAttachedToWindow webview: " + m81811a(iWebView));
        f74336h.add(iWebView);
    }

    /* JADX INFO: renamed from: c */
    public static void m81816c(IWebView iWebView) {
        Log.m81515d("WebViewStatusMonitor", "onDetachedFromWindow webview: " + m81811a(iWebView));
        LinkedHashSet<IWebView> linkedHashSet = f74336h;
        linkedHashSet.remove(iWebView);
        if (linkedHashSet.isEmpty()) {
            C23829i.m82347a().m82364a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81812a(IWebView iWebView, int i) {
        Log.m81515d("WebViewStatusMonitor", "onWindowVisibilityChanged webview: " + m81811a(iWebView) + ", visibility: " + i);
        if (i == 0) {
            if (f74337i) {
                return;
            }
            f74337i = true;
            Log.m81515d("WebViewStatusMonitor", "onResume, " + m81811a(iWebView));
            IPlatformPort iPlatformPort = IPlatformPort.Instance.get();
            if (iPlatformPort != null) {
                iPlatformPort.onResume();
                return;
            }
            return;
        }
        if (f74337i) {
            Handler handler = f74335g;
            Runnable runnable = f74339l;
            handler.removeCallbacks(runnable);
            handler.post(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static IPlatformPort m81810a() {
        return IPlatformPort.Instance.get();
    }

    /* JADX INFO: renamed from: b */
    public static void m81813b() {
        int i = f74333b.get();
        int i2 = f74332a.get();
        C23688b.m81545a("wk_exportWebview", String.format(Locale.CHINA, "total:%d, u4:%d, system:%d", Integer.valueOf(i + i2), Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.f$b */
    /* JADX INFO: compiled from: U4Source */
    public class b implements C23764c.a {

        /* JADX INFO: renamed from: b */
        private Context f74347b;

        public b(Context context) {
            this.f74347b = context.getApplicationContext();
        }

        @Override // com.p1574uc.webview.internal.C23764c.a
        /* JADX INFO: renamed from: a */
        public final void mo81790a() {
            Log.m81515d("WebViewStatusMonitor", "onScreenOn");
            C23764c unused = C23767f.f74338j;
            if (C23764c.m81788a(this.f74347b)) {
                return;
            }
            m81821d();
        }

        @Override // com.p1574uc.webview.internal.C23764c.a
        /* JADX INFO: renamed from: b */
        public final void mo81791b() {
            Log.m81515d("WebViewStatusMonitor", "onScreenOff");
            Log.m81515d("WebViewStatusMonitor", "onScreenLock");
            IPlatformPort iPlatformPort = IPlatformPort.Instance.get();
            if (iPlatformPort != null) {
                iPlatformPort.onScreenLock();
                iPlatformPort.onPause();
            }
        }

        @Override // com.p1574uc.webview.internal.C23764c.a
        /* JADX INFO: renamed from: c */
        public final void mo81792c() {
            Log.m81515d("WebViewStatusMonitor", "onUserPresent");
            m81821d();
        }

        /* JADX INFO: renamed from: d */
        private static void m81821d() {
            Log.m81515d("WebViewStatusMonitor", "onScreenUnLock");
            IPlatformPort iPlatformPort = IPlatformPort.Instance.get();
            if (iPlatformPort != null) {
                iPlatformPort.onScreenUnLock();
                iPlatformPort.onResume();
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.f$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f74344a;

        private a() {
            this.f74344a = new AtomicBoolean(false);
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }
}
