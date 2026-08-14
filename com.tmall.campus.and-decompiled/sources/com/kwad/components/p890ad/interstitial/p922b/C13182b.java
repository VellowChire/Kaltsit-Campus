package com.kwad.components.p890ad.interstitial.p922b;

import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13182b {
    /* JADX INFO: renamed from: dO */
    public static boolean m60208dO() {
        return C13181a.f55919mw.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: dP */
    public static boolean m60209dP() {
        return C13181a.f55913mq.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: dQ */
    public static int m60210dQ() {
        return C13181a.f55914mr.getValue().intValue();
    }

    /* JADX INFO: renamed from: dR */
    public static boolean m60211dR() {
        return C13181a.f55915ms.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: dS */
    public static boolean m60212dS() {
        return C13181a.f55916mt.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: b */
    public static int m60207b(AdInfo adInfo) {
        int iM68776N;
        int iIntValue = C13181a.f55917mu.getValue().intValue();
        if (C15132a.m68879bi(adInfo)) {
            iM68776N = C15132a.m68776N(adInfo);
            if (iIntValue != 0) {
                return Math.min(iIntValue, iM68776N);
            }
        } else {
            iM68776N = 60;
            if (iIntValue <= 60 && iIntValue > 0) {
                return iIntValue;
            }
        }
        return iM68776N;
    }

    /* JADX INFO: renamed from: dT */
    public static boolean m60213dT() {
        return C13181a.f55918mv.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: dU */
    public static boolean m60214dU() {
        return C13181a.f55920mx.getValue().intValue() == 1;
    }
}
