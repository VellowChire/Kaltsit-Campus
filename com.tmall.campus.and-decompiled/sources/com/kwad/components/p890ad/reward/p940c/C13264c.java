package com.kwad.components.p890ad.reward.p940c;

import com.kwad.sdk.api.KsRewardVideoAd;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13264c {
    /* JADX INFO: renamed from: il */
    public static C13263b m60965il() {
        return new C13263b(1);
    }

    /* JADX INFO: renamed from: a */
    public static void m60963a(C13263b c13263b, KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        if (rewardAdInteractionListener == null || c13263b == null) {
            return;
        }
        try {
            rewardAdInteractionListener.onExtraRewardVerify(c13263b.getType());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m60964a(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        if (rewardAdInteractionListener == null) {
            return false;
        }
        try {
            for (Method method : rewardAdInteractionListener.getClass().getMethods()) {
                if ("onExtraRewardVerify".equals(method.getName())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
