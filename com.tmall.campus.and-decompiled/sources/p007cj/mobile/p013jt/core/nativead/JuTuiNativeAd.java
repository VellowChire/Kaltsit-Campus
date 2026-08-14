package p007cj.mobile.p013jt.core.nativead;

import android.content.Context;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2358y;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiNativeAd {

    /* JADX INFO: renamed from: a */
    public final C2520l f3803a;

    /* JADX INFO: renamed from: b */
    public final JuTuiNativeAdLoadListener f3804b;

    public JuTuiNativeAd(Context context, JuTuiAdSlot juTuiAdSlot, JuTuiNativeAdLoadListener juTuiNativeAdLoadListener) {
        C2168a.m1335a("create native ad");
        this.f3804b = juTuiNativeAdLoadListener;
        C2520l c2520l = new C2520l();
        this.f3803a = c2520l;
        c2520l.m1620a(context, juTuiAdSlot);
    }

    public void destroy() {
        C2168a.m1335a("Destroying native ad");
        C2520l c2520l = this.f3803a;
        if (c2520l != null) {
            c2520l.m1727b();
        }
    }

    public void loadAd() {
        if (!JuTuiAdSdk.isInitComplete()) {
            JuTuiNativeAdLoadListener juTuiNativeAdLoadListener = this.f3804b;
            if (juTuiNativeAdLoadListener != null) {
                juTuiNativeAdLoadListener.onAdLoadFail(new AdError.Builder().fromAdErrorCode(AdErrorCode.INIT_FAIL).build());
                return;
            }
            return;
        }
        if (!this.f3803a.m1621a()) {
            JuTuiNativeAdLoadListener juTuiNativeAdLoadListener2 = this.f3804b;
            if (juTuiNativeAdLoadListener2 != null) {
                juTuiNativeAdLoadListener2.onAdLoadFail(new AdError.Builder().fromAdErrorCode(AdErrorCode.INIT_FAIL).build());
                return;
            }
            return;
        }
        C2168a.m1335a("Loading native ad");
        if (C2358y.m1559a()) {
            this.f3803a.m1726a(this.f3804b);
        } else {
            C2358y.f3345a.post(new RunnableC2518j(this));
        }
    }
}
