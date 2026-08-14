package p007cj.mobile.p013jt.core.interfaces;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.p1574uc.webview.export.media.MessageID;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2288b;
import p007cj.mobile.p013jt.common.track.event.C2292f;
import p007cj.mobile.p013jt.common.utils.AbstractC2338o;
import p007cj.mobile.p013jt.common.utils.C2308e;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2340p;
import p007cj.mobile.p013jt.common.utils.C2356x;
import p007cj.mobile.p013jt.common.utils.C2358y;
import p007cj.mobile.p013jt.common.utils.RunnableC2346s;
import p007cj.mobile.p013jt.common.utils.RunnableC2352v;
import p007cj.mobile.p013jt.common.utils.ViewTreeObserverOnGlobalLayoutListenerC2331l1;
import p007cj.mobile.p013jt.common.video.cache.C2370c;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.C2455a;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2470h0;
import p007cj.mobile.p013jt.core.modle.C2500s;
import p007cj.mobile.p013jt.core.modle.C2501t;
import p007cj.mobile.p013jt.core.modle.C2505x;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;
import p007cj.mobile.p013jt.core.utils.C2640h;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2437m {

    /* JADX INFO: renamed from: a */
    public final C2468g0 f3577a;

    /* JADX INFO: renamed from: b */
    public AbstractC2438n f3578b;

    /* JADX INFO: renamed from: c */
    public InterfaceC2426b f3579c;

    /* JADX INFO: renamed from: d */
    public C2458b0 f3580d;

    /* JADX INFO: renamed from: e */
    public final JuTuiAdSlot f3581e;

    /* JADX INFO: renamed from: j */
    public final C2640h f3586j;

    /* JADX INFO: renamed from: k */
    public InterfaceC2425a f3587k;

    /* JADX INFO: renamed from: m */
    public C2435k f3589m;

    /* JADX INFO: renamed from: n */
    public ViewTreeObserverOnGlobalLayoutListenerC2331l1 f3590n;

    /* JADX INFO: renamed from: f */
    public volatile boolean f3582f = false;

    /* JADX INFO: renamed from: g */
    public volatile boolean f3583g = false;

    /* JADX INFO: renamed from: h */
    public volatile boolean f3584h = false;

    /* JADX INFO: renamed from: i */
    public volatile boolean f3585i = false;

    /* JADX INFO: renamed from: l */
    public volatile boolean f3588l = false;

    /* JADX INFO: renamed from: o */
    public final C2428d f3591o = new C2428d(this);

    /* JADX INFO: renamed from: p */
    public final C2429e f3592p = new C2429e(this);

    public AbstractC2437m(C2468g0 c2468g0, int i, JuTuiAdSlot juTuiAdSlot) {
        this.f3577a = c2468g0;
        this.f3581e = juTuiAdSlot;
        m1648a(c2468g0);
        if (m1653f()) {
            this.f3586j = new C2640h();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo1642a(Activity activity) {
    }

    /* JADX INFO: renamed from: a */
    public void mo1643a(Activity activity, String str) {
    }

    /* JADX INFO: renamed from: a */
    public void mo1645a(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public void mo1647a(C2436l c2436l) {
    }

    /* JADX INFO: renamed from: b */
    public final void m1649b() {
        C2468g0 c2468g0 = this.f3577a;
        if (c2468g0 == null) {
            m1650c();
            return;
        }
        C2455a c2455a = c2468g0.f3685b;
        String str = c2455a.f3650k;
        String str2 = c2455a.f3651l;
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
            m1651d();
        } else if (this.f3580d != null) {
            C2324j0.m1511a().m1515a(this.f3580d.f3660d, new C2434j(this));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1650c() {
        InterfaceC2426b interfaceC2426b = this.f3579c;
        if (interfaceC2426b != null) {
            interfaceC2426b.mo1637a(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_FAIL).build());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1651d() {
        C2468g0 c2468g0;
        InterfaceC2426b interfaceC2426b = this.f3579c;
        if (interfaceC2426b == null || (c2468g0 = this.f3577a) == null) {
            return;
        }
        long j = c2468g0.f3685b.f3643d;
        C2501t c2501t = c2468g0.f3687d;
        interfaceC2426b.mo1638a(new C2470h0(j, c2501t.f3773a, c2501t.f3774b, c2468g0.f3684a));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1652e() {
        C2500s c2500s;
        C2468g0 c2468g0 = this.f3577a;
        return c2468g0 == null || (c2500s = c2468g0.f3686c) == null || c2500s.f3765n == 1;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1653f() {
        C2458b0 c2458b0 = this.f3580d;
        if (c2458b0 != null) {
            return c2458b0.f3658b;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void mo1654g() {
        AbstractC2438n abstractC2438n;
        C2288b c2288b;
        boolean zM1652e = m1652e();
        AbstractC2438n abstractC2438n2 = this.f3578b;
        if (abstractC2438n2 != null && (c2288b = abstractC2438n2.f3593a) != null) {
            c2288b.f3217p = zM1652e ? 1 : 0;
        }
        if (abstractC2438n2 != null && this.f3577a != null) {
            C2308e.m1472a(JuTuiAdSdk.getAppContext(), this.f3577a, this.f3578b.f3593a, (!zM1652e || this.f3587k == null) ? null : new C2431g(this));
        }
        if (this.f3579c == null || this.f3583g) {
            return;
        }
        if (zM1652e) {
            this.f3579c.onAdClicked();
        }
        this.f3583g = true;
        C2640h c2640h = this.f3586j;
        if (c2640h != null) {
            c2640h.f4208c = true;
        }
        C2468g0 c2468g0 = this.f3577a;
        if (c2468g0 == null || (abstractC2438n = this.f3578b) == null) {
            return;
        }
        C2283b.m1456a(c2468g0.f3687d.f3778f, abstractC2438n.f3593a);
    }

    /* JADX INFO: renamed from: h */
    public final void m1655h() {
        if (this.f3577a == null || this.f3579c == null || this.f3582f) {
            return;
        }
        this.f3582f = true;
        C2430f c2430f = new C2430f(this);
        C2455a c2455a = this.f3577a.f3685b;
        String str = c2455a.f3650k;
        String str2 = c2455a.f3651l;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            String str3 = this.f3577a.f3685b.f3647h;
            if (C2324j0.m1511a().m1516a(str3)) {
                c2430f.mo1501a(true);
            } else {
                C2432h c2432h = new C2432h(this, c2430f);
                int i = C2356x.f3344a;
                int i2 = C2340p.f3319b;
                AbstractC2338o.f3314a.f3322a.execute(new RunnableC2352v(str3, c2432h));
            }
        } else {
            C2370c c2370cM1570a = C2370c.m1570a();
            c2370cM1570a.getClass();
            boolean z = false;
            if (C2310e1.m1476a(str)) {
                C2168a.m1341c("VideoCacheManager", "Invalid parameters for hadInDisk");
            } else if (c2370cM1570a.f3370a.m1577a(str) != null) {
                C2168a.m1336a("VideoCacheManager", "Video found in disk cache: " + str);
                z = true;
            }
            boolean zM1516a = C2324j0.m1511a().m1516a(str2);
            C2168a.m1335a("disk had video " + z + "; had img " + zM1516a);
            if (z || zM1516a) {
                c2430f.mo1501a(true);
            } else {
                String[] strArr = {str, str2};
                C2433i c2433i = new C2433i(this, c2430f);
                int i3 = C2356x.f3344a;
                int i4 = C2340p.f3319b;
                AbstractC2338o.f3314a.f3322a.execute(new RunnableC2346s(2, strArr, c2433i));
            }
        }
        mo1640a();
    }

    /* JADX INFO: renamed from: i */
    public void mo1656i() {
        InterfaceC2571a interfaceC2571a;
        if (this.f3584h) {
            return;
        }
        C2168a.m1335a(MessageID.onDestroy);
        this.f3584h = true;
        C2167f c2167fM1329a = C2167f.m1329a();
        C2428d c2428d = this.f3591o;
        if (c2428d != null) {
            c2167fM1329a.f3050d.remove(c2428d);
        } else {
            c2167fM1329a.getClass();
        }
        C2640h c2640h = this.f3586j;
        if (c2640h != null) {
            c2640h.m1810a();
        }
        C2435k c2435k = this.f3589m;
        if (c2435k != null) {
            C2358y.f3345a.removeCallbacks(c2435k);
            this.f3589m = null;
        }
        AbstractC2438n abstractC2438n = this.f3578b;
        if (abstractC2438n != null && (interfaceC2571a = abstractC2438n.f3598f) != null && interfaceC2571a.getVideoView() != null) {
            this.f3578b.f3598f.getVideoView().m1597f();
        }
        ViewTreeObserverOnGlobalLayoutListenerC2331l1 viewTreeObserverOnGlobalLayoutListenerC2331l1 = this.f3590n;
        if (viewTreeObserverOnGlobalLayoutListenerC2331l1 != null) {
            viewTreeObserverOnGlobalLayoutListenerC2331l1.m1532b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo1646a(C2411b c2411b, InterfaceC2426b interfaceC2426b) {
        Context context = c2411b.f3525a;
        mo1647a(new C2436l(this, interfaceC2426b));
    }

    /* JADX INFO: renamed from: a */
    public final void m1648a(C2468g0 c2468g0) {
        C2500s c2500s;
        int i;
        boolean zIsShakeAble = this.f3581e.getAdType() == 5 ? this.f3581e.isShakeAble() : true;
        C2505x c2505x = new C2505x();
        C2455a c2455a = c2468g0.f3685b;
        c2505x.f3797b = c2455a != null && (c2500s = c2468g0.f3686c) != null && ((i = c2455a.f3641b) != 2 ? (i == 5 || i == 18) && c2500s.f3755d == 1 : c2500s.f3762k == 1) && zIsShakeAble;
        c2505x.f3798c = c2468g0.f3684a;
        C2500s c2500s2 = c2468g0.f3686c;
        c2505x.f3796a = c2500s2.f3756e * 1000;
        c2505x.f3799d = c2455a.f3647h;
        c2505x.f3800e = c2500s2.f3770s;
        c2505x.f3801f = c2500s2.f3771t;
        c2505x.f3802g = c2455a.f3640a;
        this.f3580d = new C2458b0(c2505x);
        c2468g0.f3685b.getClass();
    }

    /* JADX INFO: renamed from: a */
    public void mo1641a(float f, float f2, float f3) {
        C2288b c2288b;
        if (this.f3585i) {
            return;
        }
        AbstractC2438n abstractC2438n = this.f3578b;
        if (abstractC2438n != null && (c2288b = abstractC2438n.f3593a) != null) {
            c2288b.m1459b();
            c2288b.f3216o = 1;
            c2288b.f3218q = f;
            c2288b.f3219r = f2;
            c2288b.f3220s = f3;
        }
        mo1654g();
    }

    /* JADX INFO: renamed from: a */
    public void mo1640a() {
        C2500s c2500s;
        C2468g0 c2468g0 = this.f3577a;
        if (c2468g0 == null || (c2500s = c2468g0.f3686c) == null) {
            return;
        }
        int iMax = Math.max(0, c2500s.f3767p);
        if ((this.f3577a.f3686c.f3766o & 1) != 0) {
            C2435k c2435k = new C2435k(this);
            this.f3589m = c2435k;
            long j = iMax;
            if (j > 0) {
                C2358y.f3345a.postDelayed(c2435k, j);
            } else {
                C2358y.f3345a.post(c2435k);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1644a(View view) {
        if (view == null) {
            return;
        }
        try {
            C2468g0 c2468g0 = this.f3577a;
            C2292f c2292f = new C2292f(c2468g0.f3684a, c2468g0.f3685b.f3643d);
            c2292f.f3189d = view.getWidth();
            c2292f.f3190e = view.getHeight();
            view.getLocationOnScreen(new int[2]);
            C2283b.m1456a(this.f3577a.f3687d.f3775c, c2292f);
        } catch (Exception unused) {
        }
    }
}
