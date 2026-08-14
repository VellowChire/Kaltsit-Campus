package com.kwad.components.p890ad.reward.retryReward;

import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.model.KSAdInfoData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15600bz;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13458e {

    /* JADX INFO: renamed from: BH */
    private Object f57673BH;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.e$a */
    public static class a {

        /* JADX INFO: renamed from: BI */
        private static final C13458e f57674BI = new C13458e(0);
    }

    public /* synthetic */ C13458e(byte b) {
        this();
    }

    private C13458e() {
    }

    /* JADX INFO: renamed from: kI */
    public static C13458e m62147kI() {
        return a.f57674BI;
    }

    /* JADX INFO: renamed from: e */
    public final void m62149e(Object obj) {
        try {
            if (m62148kJ() && (obj instanceof KsRewardVideoAd.KSAdRewardRetryTaskListener)) {
                this.f57673BH = obj;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public final void onAdRewardRetryTaskNotify(KSAdInfoData kSAdInfoData) {
        try {
            if (m62148kJ()) {
                Object obj = this.f57673BH;
                if (obj instanceof KsRewardVideoAd.KSAdRewardRetryTaskListener) {
                    ((KsRewardVideoAd.KSAdRewardRetryTaskListener) obj).onAdRewardRetryTaskNotify(kSAdInfoData);
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: kJ */
    public static boolean m62148kJ() {
        return C15600bz.m71285aE(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion(), "4.9.20.1");
    }
}
