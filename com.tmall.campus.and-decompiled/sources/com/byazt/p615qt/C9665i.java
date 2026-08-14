package com.byazt.p615qt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.lrx.SSWebView;
import com.byazt.p429ia.C8227pw;
import com.byazt.p505ln.C8811fo;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p650sf.C9914vf;
import com.byazt.p650sf.InterfaceC9913t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.UiThread;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.qt.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 73})
public class C9665i {

    /* JADX INFO: renamed from: g */
    public static volatile C9665i f43325g = null;

    /* JADX INFO: renamed from: i */
    public static final byte[] f43326i = new byte[0];

    /* JADX INFO: renamed from: mj */
    public static int f43327mj = 10;

    /* JADX INFO: renamed from: w */
    public static int f43328w = 10;

    /* JADX INFO: renamed from: y */
    public final AtomicBoolean f43333y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public final List<SSWebView> f43332vf = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final List<SSWebView> f43329a = new ArrayList();

    /* JADX INFO: renamed from: t */
    public final WeakHashMap<InterfaceC9139dt, C9666t> f43331t = new WeakHashMap<>();

    /* JADX INFO: renamed from: dt */
    public final WeakHashMap<InterfaceC9139dt, C9664dt> f43330dt = new WeakHashMap<>();

    private C9665i() {
        InterfaceC9913t interfaceC9913tM47896t = C9914vf.m47892vf().m47896t();
        if (interfaceC9913tM47896t != null) {
            f43328w = interfaceC9913tM47896t.mo44672y();
            f43327mj = interfaceC9913tM47896t.mo44662g();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9665i m46183vf() {
        if (f43325g == null) {
            synchronized (C9665i.class) {
                try {
                    if (f43325g == null) {
                        f43325g = new C9665i();
                    }
                } finally {
                }
            }
        }
        return f43325g;
    }

    /* JADX INFO: renamed from: vf */
    public SSWebView m46194vf(Context context, String str) {
        SSWebView sSWebViewRemove;
        if (m46188dt() <= 0 || (sSWebViewRemove = this.f43329a.remove(0)) == null) {
            return null;
        }
        this.f43329a.size();
        return sSWebViewRemove;
    }

    /* JADX INFO: renamed from: vf */
    public void m46195vf(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.f43329a.size() >= f43327mj) {
            sSWebView.destroy();
        } else {
            if (this.f43329a.contains(sSWebView)) {
                return;
            }
            this.f43329a.add(sSWebView);
            this.f43329a.size();
        }
    }

    @UiThread
    /* JADX INFO: renamed from: a */
    public void m46187a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        sSWebView.mo41252M_();
        m46199w(sSWebView);
        m46195vf(sSWebView);
    }

    /* JADX INFO: renamed from: a */
    public SSWebView m46185a(Context context, String str) {
        SSWebView sSWebViewRemove;
        if (m46192t() <= 0 || (sSWebViewRemove = this.f43332vf.remove(0)) == null) {
            return null;
        }
        m46192t();
        return sSWebViewRemove;
    }

    @UiThread
    /* JADX INFO: renamed from: t */
    public void m46193t(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        sSWebView.mo41252M_();
        m46199w(sSWebView);
        m46189dt(sSWebView);
    }

    /* JADX INFO: renamed from: dt */
    public void m46189dt(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.f43332vf.size() >= f43328w) {
            sSWebView.destroy();
        } else {
            if (this.f43332vf.contains(sSWebView)) {
                return;
            }
            this.f43332vf.add(sSWebView);
            m46192t();
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m46191i(SSWebView sSWebView) {
        if (sSWebView == null) {
            return false;
        }
        sSWebView.destroy();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m46186a() {
        for (SSWebView sSWebView : this.f43332vf) {
            if (sSWebView != null) {
                sSWebView.destroy();
            }
        }
        this.f43332vf.clear();
        for (SSWebView sSWebView2 : this.f43329a) {
            if (sSWebView2 != null) {
                sSWebView2.destroy();
            }
        }
        this.f43329a.clear();
        synchronized (this.f43330dt) {
            this.f43330dt.clear();
        }
    }

    /* JADX INFO: renamed from: t */
    public int m46192t() {
        return this.f43332vf.size();
    }

    /* JADX INFO: renamed from: dt */
    public int m46188dt() {
        return this.f43329a.size();
    }

    /* JADX INFO: renamed from: i */
    public int m46190i() {
        return this.f43332vf.size() + m46188dt();
    }

    @SuppressLint({"JavascriptInterface"})
    /* JADX INFO: renamed from: vf */
    public void m46196vf(SSWebView sSWebView, InterfaceC9663a interfaceC9663a) {
        if (sSWebView == null || interfaceC9663a == null) {
            return;
        }
        C9666t c9666t = this.f43331t.get(sSWebView);
        if (c9666t != null) {
            c9666t.m46200vf(interfaceC9663a);
        } else {
            c9666t = new C9666t(interfaceC9663a);
            this.f43331t.put(sSWebView, c9666t);
        }
        sSWebView.addJavascriptInterface(c9666t, "SDK_INJECT_GLOBAL");
    }

    /* JADX INFO: renamed from: w */
    public void m46199w(SSWebView sSWebView) {
        C9666t c9666t;
        if (sSWebView == null || (c9666t = this.f43331t.get(sSWebView)) == null) {
            return;
        }
        c9666t.m46200vf(null);
    }

    /* JADX INFO: renamed from: vf */
    private static void m46184vf(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            C8811fo.m40998a().post(runnable);
        }
    }

    @SuppressLint({"JavascriptInterface"})
    /* JADX INFO: renamed from: vf */
    public void m46197vf(final InterfaceC9139dt interfaceC9139dt, C8227pw c8227pw, final String str) {
        final C9664dt c9664dt;
        if (interfaceC9139dt == null || c8227pw == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f43330dt) {
            try {
                c9664dt = this.f43330dt.get(interfaceC9139dt);
                if (c9664dt != null) {
                    c9664dt.m46182vf(c8227pw);
                } else {
                    c9664dt = new C9664dt(c8227pw);
                    this.f43330dt.put(interfaceC9139dt, c9664dt);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m46184vf(new Runnable() { // from class: com.byazt.qt.i.1
            @Override // java.lang.Runnable
            public void run() {
                interfaceC9139dt.addJavascriptInterface(c9664dt, str);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m46198vf(final InterfaceC9139dt interfaceC9139dt, final String str) {
        if (interfaceC9139dt == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f43330dt) {
            try {
                C9664dt c9664dt = this.f43330dt.get(interfaceC9139dt);
                if (c9664dt != null) {
                    c9664dt.m46182vf(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m46184vf(new Runnable() { // from class: com.byazt.qt.i.2
            @Override // java.lang.Runnable
            public void run() {
                interfaceC9139dt.removeJavascriptInterface(str);
            }
        });
    }
}
