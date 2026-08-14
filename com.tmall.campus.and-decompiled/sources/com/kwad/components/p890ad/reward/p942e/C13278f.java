package com.kwad.components.p890ad.reward.p942e;

import androidx.annotation.Nullable;
import com.kwad.components.core.p1001j.C13764d;
import com.kwad.sdk.api.KsRewardVideoAd;
import java.util.HashMap;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.e.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13278f {

    /* JADX INFO: renamed from: vo */
    private static final HashMap<String, C13278f> f56573vo = new HashMap<>();
    private KsRewardVideoAd.RewardAdInteractionListener mInteractionListener;

    /* JADX INFO: renamed from: sm */
    private C13764d f56574sm;

    /* JADX INFO: renamed from: vp */
    private KsRewardVideoAd.RewardAdInteractionListener f56575vp;

    @Nullable
    /* JADX INFO: renamed from: N */
    private static C13278f m60988N(String str) {
        return f56573vo.get(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m60993a(String str, KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener, C13764d c13764d) {
        C13278f c13278f = new C13278f();
        c13278f.mInteractionListener = rewardAdInteractionListener;
        c13278f.f56574sm = c13764d;
        c13278f.f56575vp = rewardAdInteractionListener;
        f56573vo.put(str, c13278f);
    }

    /* JADX INFO: renamed from: O */
    public static KsRewardVideoAd.RewardAdInteractionListener m60989O(String str) {
        C13278f c13278fM60988N = m60988N(str);
        if (c13278fM60988N != null) {
            return c13278fM60988N.f56575vp;
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    public static void m60990P(String str) {
        C13278f c13278fM60988N = m60988N(str);
        if (c13278fM60988N != null) {
            c13278fM60988N.f56575vp = c13278fM60988N.mInteractionListener;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static C13764d m60991Q(String str) {
        C13278f c13278fM60988N = m60988N(str);
        if (c13278fM60988N != null) {
            return c13278fM60988N.f56574sm;
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public static void m60992R(String str) {
        C13278f c13278fM60988N = m60988N(str);
        if (c13278fM60988N != null) {
            c13278fM60988N.destroy();
            f56573vo.put(str, null);
        }
    }

    private void destroy() {
        this.mInteractionListener = null;
        this.f56575vp = null;
        C13764d c13764d = this.f56574sm;
        if (c13764d != null) {
            c13764d.destroy();
            this.f56574sm = null;
        }
    }
}
