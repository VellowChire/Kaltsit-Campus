package p007cj.mobile.p013jt.core.reward;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.UUID;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.AbstractC2410a;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.C2412a;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2437m;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2532e extends AbstractC2410a {

    /* JADX INFO: renamed from: c */
    public C2531d f3882c;

    /* JADX INFO: renamed from: a */
    public final void m1731a(Object obj) {
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = (JuTuiRewardVideoAdListener) obj;
        if (!this.f3523a) {
            C2168a.m1339b("RewardAdManager", "Ad manager not initialized");
            if (juTuiRewardVideoAdListener != null) {
                juTuiRewardVideoAdListener.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.INIT_FAIL).build());
                return;
            }
            return;
        }
        if (this.f3524b) {
            C2168a.m1339b("RewardAdManager", "Ad manager already destroyed");
            if (juTuiRewardVideoAdListener != null) {
                juTuiRewardVideoAdListener.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.UNKNOWN).build());
                return;
            }
            return;
        }
        C2531d c2531d = this.f3882c;
        if (c2531d != null) {
            c2531d.f3881h = false;
            c2531d.f3877d = juTuiRewardVideoAdListener;
            c2531d.f3880g = UUID.randomUUID().toString();
            c2531d.f3875b.m1806a(new C2530c(c2531d));
            return;
        }
        C2168a.m1339b("RewardAdManager", "Controller is null when loading ad");
        if (juTuiRewardVideoAdListener != null) {
            juTuiRewardVideoAdListener.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.UNKNOWN).build());
        }
    }

    @Override // p007cj.mobile.p013jt.core.AbstractC2410a
    /* JADX INFO: renamed from: b */
    public final void mo1622b(Context context, JuTuiAdSlot juTuiAdSlot) {
        this.f3882c = new C2531d(new C2411b(context, juTuiAdSlot));
        this.f3523a = true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1733c() {
        C2531d c2531d = this.f3882c;
        if (c2531d == null) {
            return false;
        }
        try {
            if (c2531d.f3879f) {
                return false;
            }
            c2531d.f3874a.f3528b.getClass();
            return c2531d.f3878e;
        } catch (Exception unused) {
            C2168a.m1338b("Error checking validity");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1732b() {
        C2168a.m1336a("RewardAdManager", "Destroying reward ad manager");
        this.f3523a = false;
        this.f3524b = true;
        C2531d c2531d = this.f3882c;
        if (c2531d != null) {
            if (!c2531d.f3881h) {
                c2531d.f3881h = true;
                C2168a.m1335a("Destroying controller");
                c2531d.f3874a.m1624a();
                c2531d.f3876c.f3529a.clear();
                c2531d.f3875b.m1805a();
                c2531d.f3877d = null;
                c2531d.f3879f = false;
                c2531d.f3878e = false;
            }
            this.f3882c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1730a(Activity activity) {
        if (activity == null) {
            C2168a.m1339b("RewardAdManager", "Activity is null when showing ad");
            return;
        }
        C2531d c2531d = this.f3882c;
        if (c2531d != null) {
            C2168a.m1335a("Showing reward ad");
            ArrayList arrayList = c2531d.f3874a.f3527a;
            if (arrayList != null && !arrayList.isEmpty()) {
                c2531d.f3876c.f3529a.put("show_start", Long.valueOf(System.currentTimeMillis()));
                C2168a.m1335a("开始展示广告");
                C2412a c2412a = c2531d.f3874a;
                ArrayList arrayList2 = c2412a.f3527a;
                AbstractC2437m abstractC2437m = (arrayList2 == null || arrayList2.isEmpty()) ? null : (AbstractC2437m) c2412a.f3527a.get(0);
                if (abstractC2437m != null) {
                    abstractC2437m.mo1643a(activity, c2531d.f3880g);
                    return;
                } else {
                    C2168a.m1338b("Ad loader is null");
                    return;
                }
            }
            C2168a.m1338b("No available ad loader");
            JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = c2531d.f3877d;
            if (juTuiRewardVideoAdListener != null) {
                try {
                    juTuiRewardVideoAdListener.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.TIMEOUT).build());
                    return;
                } catch (Exception unused) {
                    C2168a.m1338b("Error notifying listener");
                    return;
                }
            }
            return;
        }
        C2168a.m1339b("RewardAdManager", "Controller is null when showing ad");
    }
}
