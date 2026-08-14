package p007cj.mobile.p013jt.core.splash;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.AbstractC2410a;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.C2412a;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2437m;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2549h extends AbstractC2410a {

    /* JADX INFO: renamed from: c */
    public C2548g f3917c;

    /* JADX INFO: renamed from: a */
    public final void m1739a(JuTuiSplashListener juTuiSplashListener) {
        if (!this.f3523a || this.f3524b) {
            if (juTuiSplashListener != null) {
                juTuiSplashListener.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.UNKNOWN).build());
            }
        } else {
            C2548g c2548g = this.f3917c;
            if (c2548g != null) {
                c2548g.f3916g = false;
                c2548g.f3910a = juTuiSplashListener;
                c2548g.f3913d.m1806a(new C2547f(c2548g));
            }
        }
    }

    @Override // p007cj.mobile.p013jt.core.AbstractC2410a
    /* JADX INFO: renamed from: b */
    public final void mo1622b(Context context, JuTuiAdSlot juTuiAdSlot) {
        this.f3917c = new C2548g(new C2411b(context, juTuiAdSlot));
        this.f3523a = true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1741c() {
        C2548g c2548g = this.f3917c;
        if (c2548g == null || c2548g.f3915f) {
            return false;
        }
        c2548g.f3912c.f3528b.getClass();
        return c2548g.f3914e;
    }

    /* JADX INFO: renamed from: b */
    public final void m1740b() {
        this.f3523a = false;
        this.f3524b = true;
        C2548g c2548g = this.f3917c;
        if (c2548g != null) {
            if (!c2548g.f3916g) {
                c2548g.f3916g = true;
                c2548g.f3912c.m1624a();
                c2548g.f3911b.f3529a.clear();
                c2548g.f3913d.m1805a();
                c2548g.f3910a = null;
                c2548g.f3915f = false;
                c2548g.f3914e = false;
            }
            this.f3917c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1738a(ViewGroup viewGroup) {
        if (this.f3523a && !this.f3524b) {
            C2548g c2548g = this.f3917c;
            if (c2548g != null) {
                C2168a.m1335a("execute show splash ad");
                ArrayList arrayList = c2548g.f3912c.f3527a;
                if (arrayList != null && !arrayList.isEmpty()) {
                    c2548g.f3911b.f3529a.put("show_start", Long.valueOf(System.currentTimeMillis()));
                    C2168a.m1335a("开始展示广告");
                    c2548g.f3912c.getClass();
                    C2412a c2412a = c2548g.f3912c;
                    ArrayList arrayList2 = c2412a.f3527a;
                    AbstractC2437m abstractC2437m = (arrayList2 == null || arrayList2.isEmpty()) ? null : (AbstractC2437m) c2412a.f3527a.get(0);
                    if (abstractC2437m != null) {
                        abstractC2437m.mo1645a(viewGroup);
                        return;
                    }
                    return;
                }
                JuTuiSplashListener juTuiSplashListener = c2548g.f3910a;
                if (juTuiSplashListener != null) {
                    juTuiSplashListener.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.TIMEOUT).build());
                    return;
                }
                return;
            }
            return;
        }
        C2168a.m1339b("SplashAdManager", "广告管理器未初始化或已销毁");
    }
}
