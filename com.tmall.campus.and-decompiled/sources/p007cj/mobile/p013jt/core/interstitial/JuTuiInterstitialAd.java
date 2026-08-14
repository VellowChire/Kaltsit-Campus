package p007cj.mobile.p013jt.core.interstitial;

import android.app.Activity;
import android.content.Context;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2358y;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiInterstitialAd {

    /* JADX INFO: renamed from: a */
    public final JuTuiAdSlot f3601a;

    /* JADX INFO: renamed from: b */
    public final JuTuiInterstitialListener f3602b;

    /* JADX INFO: renamed from: c */
    public C2452c f3603c;

    public JuTuiInterstitialAd(Context context, JuTuiAdSlot juTuiAdSlot, JuTuiInterstitialListener juTuiInterstitialListener) {
        this.f3601a = juTuiAdSlot;
        this.f3602b = juTuiInterstitialListener;
        m1660a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m1660a(Context context) {
        C2452c c2452c = new C2452c();
        this.f3603c = c2452c;
        c2452c.m1620a(context, this.f3601a);
    }

    public final void destroy() {
        C2168a.m1335a("Destroying interstitial ad");
        C2452c c2452c = this.f3603c;
        if (c2452c != null) {
            c2452c.m1667b();
        }
    }

    public final boolean isValid() {
        C2452c c2452c = this.f3603c;
        if (c2452c != null) {
            return c2452c.m1668c();
        }
        return false;
    }

    public void loadAd() {
        if (this.f3603c.m1621a()) {
            C2168a.m1335a("load interstitial ad");
            if (C2358y.m1559a()) {
                this.f3603c.m1666a(this.f3602b);
            } else {
                C2358y.f3345a.post(new RunnableC2453d(this));
            }
        }
    }

    public void show(Activity activity) {
        C2168a.m1335a("show interstitial ad");
        if (activity == null || activity.isFinishing()) {
            C2168a.m1338b("上下文无效");
            JuTuiInterstitialListener juTuiInterstitialListener = this.f3602b;
            if (juTuiInterstitialListener != null) {
                juTuiInterstitialListener.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_INVALID_CONTAINER).build());
                return;
            }
            return;
        }
        C2452c c2452c = this.f3603c;
        if (c2452c != null) {
            if (c2452c.m1621a()) {
                if (C2358y.m1559a()) {
                    this.f3603c.m1665a(activity);
                    return;
                } else {
                    C2358y.f3345a.post(new RunnableC2454e(this, activity));
                    return;
                }
            }
            C2168a.m1338b("展示广告前请,请先初始化SDK");
            JuTuiInterstitialListener juTuiInterstitialListener2 = this.f3602b;
            if (juTuiInterstitialListener2 != null) {
                juTuiInterstitialListener2.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.INIT_FAIL).build());
            }
        }
    }
}
