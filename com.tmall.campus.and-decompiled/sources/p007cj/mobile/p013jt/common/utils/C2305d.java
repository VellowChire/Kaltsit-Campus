package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.util.Pair;
import java.util.Timer;
import java.util.TimerTask;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2290d;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2425a;
import p007cj.mobile.p013jt.core.modle.C2468g0;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2305d extends TimerTask {

    /* JADX INFO: renamed from: a */
    public final Context f3229a;

    /* JADX INFO: renamed from: b */
    public final C2468g0 f3230b;

    /* JADX INFO: renamed from: c */
    public final Timer f3231c;

    /* JADX INFO: renamed from: d */
    public final Pair f3232d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2425a f3233e;

    /* JADX INFO: renamed from: f */
    public boolean f3234f;

    /* JADX INFO: renamed from: g */
    public int f3235g;

    public C2305d(Context context, C2468g0 c2468g0, Timer timer, Pair<Integer, Integer> pair, InterfaceC2425a interfaceC2425a) {
        this.f3229a = C2317h.m1491a(context);
        this.f3230b = c2468g0;
        this.f3231c = timer;
        this.f3232d = pair;
        this.f3233e = interfaceC2425a;
    }

    /* JADX INFO: renamed from: a */
    public final void m1468a(boolean z) {
        Timer timer = this.f3231c;
        if (timer != null) {
            timer.cancel();
        }
        cancel();
        C2168a.m1338b("--------deeplink cancel timer ");
        if (this.f3234f) {
            C2168a.m1338b("--------deeplink 不需要重复上报 ");
            return;
        }
        this.f3234f = true;
        if (!z) {
            C2168a.m1338b("--------deeplink 目标app已安装 ,但是调起失败 ");
            C2290d c2290d = new C2290d(this.f3230b.f3684a, "deeplink_fail");
            c2290d.f3189d = ((Integer) this.f3232d.first).intValue();
            c2290d.f3190e = ((Integer) this.f3232d.second).intValue();
            C2283b.m1456a(this.f3230b.f3687d.f3776d, c2290d);
            C2343q0.m1543a(this.f3230b.f3684a, 9);
            return;
        }
        C2168a.m1338b("--------deeplink 目标app已安装 ,调起成功 ");
        C2290d c2290d2 = new C2290d(this.f3230b.f3684a, "deeplink_success");
        c2290d2.f3189d = ((Integer) this.f3232d.first).intValue();
        c2290d2.f3190e = ((Integer) this.f3232d.second).intValue();
        C2283b.m1456a(this.f3230b.f3687d.f3777e, c2290d2);
        C2343q0.m1543a(this.f3230b.f3684a, 8);
        if (this.f3233e != null) {
            try {
                C2358y.f3345a.post(new RunnableC2302c(this));
            } catch (Exception e) {
                C2168a.m1338b("post callback to UI thread error: " + e.getMessage());
            }
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            boolean z = C2317h.m1500e(this.f3229a) || C2167f.m1329a().f3048b.get();
            if (this.f3235g >= 50) {
                m1468a(z);
                return;
            }
            C2168a.m1338b("--------deeplink 应用是否在后台 " + z + "; count " + this.f3235g);
            this.f3235g = this.f3235g + 1;
            if (z) {
                m1468a(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
