package p007cj.mobile.p013jt.core.interstitial;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.AbstractC2410a;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.C2412a;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2437m;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: renamed from: cj.mobile.jt.core.interstitial.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2452c extends AbstractC2410a {

    /* JADX INFO: renamed from: c */
    public C2451b f3625c;

    /* JADX INFO: renamed from: a */
    public final void m1666a(Object obj) {
        JuTuiInterstitialListener juTuiInterstitialListener = (JuTuiInterstitialListener) obj;
        if (!this.f3523a || this.f3524b) {
            if (juTuiInterstitialListener != null) {
                juTuiInterstitialListener.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.UNKNOWN).build());
                return;
            }
            return;
        }
        C2451b c2451b = this.f3625c;
        if (c2451b != null) {
            c2451b.f3624g = false;
            c2451b.f3621d = juTuiInterstitialListener;
            c2451b.f3619b.m1806a(new C2442a(c2451b));
        }
    }

    @Override // p007cj.mobile.p013jt.core.AbstractC2410a
    /* JADX INFO: renamed from: b */
    public final void mo1622b(Context context, JuTuiAdSlot juTuiAdSlot) {
        this.f3625c = new C2451b(new C2411b(context, juTuiAdSlot));
        this.f3523a = true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1668c() {
        C2451b c2451b = this.f3625c;
        if (c2451b == null || c2451b.f3623f) {
            return false;
        }
        c2451b.f3618a.f3528b.getClass();
        return c2451b.f3622e;
    }

    /* JADX INFO: renamed from: b */
    public final void m1667b() {
        C2168a.m1335a("interstitial destroy");
        this.f3523a = false;
        this.f3524b = true;
        C2451b c2451b = this.f3625c;
        if (c2451b != null) {
            if (!c2451b.f3624g) {
                c2451b.f3624g = true;
                c2451b.f3618a.m1624a();
                c2451b.f3620c.f3529a.clear();
                c2451b.f3619b.m1805a();
                c2451b.f3621d = null;
                c2451b.f3623f = false;
                c2451b.f3622e = false;
            }
            this.f3625c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1665a(Activity activity) {
        C2451b c2451b = this.f3625c;
        if (c2451b != null) {
            C2168a.m1335a("execute show interstitial ad");
            ArrayList arrayList = c2451b.f3618a.f3527a;
            if (arrayList != null && !arrayList.isEmpty()) {
                c2451b.f3620c.f3529a.put("show_start", Long.valueOf(System.currentTimeMillis()));
                C2168a.m1335a("开始展示广告");
                C2412a c2412a = c2451b.f3618a;
                ArrayList arrayList2 = c2412a.f3527a;
                AbstractC2437m abstractC2437m = (arrayList2 == null || arrayList2.isEmpty()) ? null : (AbstractC2437m) c2412a.f3527a.get(0);
                if (abstractC2437m != null) {
                    abstractC2437m.mo1642a(activity);
                    return;
                }
                return;
            }
            JuTuiInterstitialListener juTuiInterstitialListener = c2451b.f3621d;
            if (juTuiInterstitialListener != null) {
                juTuiInterstitialListener.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_TIMEOUT).build());
            }
        }
    }
}
