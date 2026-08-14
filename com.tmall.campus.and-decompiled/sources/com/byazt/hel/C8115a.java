package com.byazt.hel;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.byazt.hel.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 161, 63})
public class C8115a {

    /* JADX INFO: renamed from: vf */
    public static Boolean f35090vf;

    /* JADX INFO: renamed from: vf */
    private static boolean m36489vf() {
        if (f35090vf == null) {
            try {
                MediationConstant.BiddingLossReason biddingLossReason = MediationConstant.BiddingLossReason.LOW_PRICE;
                f35090vf = Boolean.TRUE;
            } catch (Throwable unused) {
                f35090vf = Boolean.FALSE;
            }
        }
        return f35090vf.booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public static Object m36488vf(int i) {
        if (!m36489vf()) {
            return Integer.valueOf(i);
        }
        try {
            if (i == 1) {
                return MediationConstant.BiddingLossReason.LOW_PRICE;
            }
            if (i == 2) {
                return MediationConstant.BiddingLossReason.TIME_OUT;
            }
            if (i == 3) {
                return MediationConstant.BiddingLossReason.NO_AD;
            }
            if (i == 4) {
                return MediationConstant.BiddingLossReason.AD_DATA_ERROR;
            }
            if (i != 10001) {
                return null;
            }
            return MediationConstant.BiddingLossReason.OTHER;
        } catch (Throwable unused) {
            return null;
        }
    }
}
