package p007cj.mobile.p013jt.core.splash;

import android.content.Context;
import android.view.ViewGroup;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2358y;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiSplashAd {

    /* JADX INFO: renamed from: a */
    public final JuTuiSplashListener f3893a;

    /* JADX INFO: renamed from: b */
    public C2549h f3894b;

    public JuTuiSplashAd(Context context, JuTuiAdSlot juTuiAdSlot, JuTuiSplashListener juTuiSplashListener) {
        C2168a.m1335a("create splash ad");
        this.f3893a = juTuiSplashListener;
        m1735a(context, juTuiAdSlot);
    }

    /* JADX INFO: renamed from: a */
    public final void m1735a(Context context, JuTuiAdSlot juTuiAdSlot) {
        C2549h c2549h = new C2549h();
        this.f3894b = c2549h;
        c2549h.m1620a(context, juTuiAdSlot);
    }

    public final void destroy() {
        C2168a.m1335a("Destroying splash ad");
        C2549h c2549h = this.f3894b;
        if (c2549h != null) {
            c2549h.m1740b();
        }
    }

    public final boolean isValid() {
        C2549h c2549h = this.f3894b;
        if (c2549h != null) {
            return c2549h.m1741c();
        }
        return false;
    }

    public void loadAd() {
        if (!JuTuiAdSdk.isInitComplete() || !this.f3894b.m1621a()) {
            JuTuiSplashListener juTuiSplashListener = this.f3893a;
            if (juTuiSplashListener != null) {
                juTuiSplashListener.onNoAd(new AdError.Builder().fromAdErrorCode(AdErrorCode.INIT_FAIL).build());
                return;
            }
            return;
        }
        C2168a.m1335a("Loading splash ad");
        if (C2358y.m1559a()) {
            this.f3894b.m1739a(this.f3893a);
        } else {
            C2358y.f3345a.post(new RunnableC2543b(this));
        }
    }

    public final void show(ViewGroup viewGroup) {
        if (viewGroup == null) {
            C2168a.m1338b("广告容器不能为空！！！");
            JuTuiSplashListener juTuiSplashListener = this.f3893a;
            if (juTuiSplashListener != null) {
                juTuiSplashListener.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_LESS_CONTAINER).build());
                return;
            }
            return;
        }
        C2549h c2549h = this.f3894b;
        if (c2549h != null) {
            if (c2549h.m1621a()) {
                if (C2358y.m1559a()) {
                    this.f3894b.m1738a(viewGroup);
                    return;
                } else {
                    C2358y.f3345a.post(new RunnableC2544c(this, viewGroup));
                    return;
                }
            }
            C2168a.m1338b("展示广告前请,请先初始化SDK");
            JuTuiSplashListener juTuiSplashListener2 = this.f3893a;
            if (juTuiSplashListener2 != null) {
                juTuiSplashListener2.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.INIT_FAIL).build());
            }
        }
    }
}
