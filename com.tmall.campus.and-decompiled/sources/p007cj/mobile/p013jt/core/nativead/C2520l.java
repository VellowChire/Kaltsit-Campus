package p007cj.mobile.p013jt.core.nativead;

import android.content.Context;
import p007cj.mobile.p013jt.common.utils.HandlerC2347s0;
import p007cj.mobile.p013jt.core.AbstractC2410a;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.C2416e;
import p007cj.mobile.p013jt.core.modle.C2502u;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2520l extends AbstractC2410a {

    /* JADX INFO: renamed from: c */
    public C2519k f3855c;

    /* JADX INFO: renamed from: a */
    public final void m1726a(JuTuiNativeAdLoadListener juTuiNativeAdLoadListener) {
        int fetchTime;
        C2519k c2519k = this.f3855c;
        if (c2519k != null) {
            C2502u c2502u = c2519k.f3851c;
            if (c2502u != null) {
                c2502u.f3786d.clear();
            }
            HandlerC2347s0 handlerC2347s0 = c2519k.f3853e;
            if (handlerC2347s0 != null) {
                handlerC2347s0.removeCallbacksAndMessages(null);
            }
            C2502u c2502u2 = new C2502u(c2519k.f3852d.f3526b);
            c2519k.f3851c = c2502u2;
            c2519k.f3850b = juTuiNativeAdLoadListener;
            C2416e c2416e = c2519k.f3849a;
            if (c2416e != null) {
                c2416e.m1628a(c2502u2);
            }
            JuTuiAdSlot juTuiAdSlot = c2519k.f3852d.f3526b;
            if (juTuiAdSlot == null || juTuiAdSlot.getFetchTime() == 0) {
                fetchTime = 5000;
            } else {
                JuTuiAdSlot juTuiAdSlot2 = c2519k.f3852d.f3526b;
                fetchTime = juTuiAdSlot2 != null ? juTuiAdSlot2.getFetchTime() : 0;
            }
            c2519k.f3853e.sendEmptyMessageDelayed(100, fetchTime);
        }
    }

    @Override // p007cj.mobile.p013jt.core.AbstractC2410a
    /* JADX INFO: renamed from: b */
    public final void mo1622b(Context context, JuTuiAdSlot juTuiAdSlot) {
        this.f3855c = new C2519k(new C2411b(context, juTuiAdSlot));
        this.f3523a = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m1727b() {
        this.f3523a = false;
        this.f3524b = true;
        C2519k c2519k = this.f3855c;
        if (c2519k != null) {
            C2502u c2502u = c2519k.f3851c;
            if (c2502u != null) {
                c2502u.f3786d.clear();
            }
            HandlerC2347s0 handlerC2347s0 = c2519k.f3853e;
            if (handlerC2347s0 != null) {
                handlerC2347s0.removeCallbacksAndMessages(null);
            }
        }
    }
}
