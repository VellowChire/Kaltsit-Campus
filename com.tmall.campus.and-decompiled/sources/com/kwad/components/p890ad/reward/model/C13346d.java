package com.kwad.components.p890ad.reward.model;

import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.model.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13346d {
    /* JADX INFO: renamed from: n */
    public static String m61324n(AdInfo adInfo) {
        if (C15132a.m68925cY(adInfo)) {
            return "live";
        }
        if (C15132a.m68880bj(adInfo)) {
            return "image";
        }
        if (!C15132a.m68939cm(adInfo)) {
            return "video";
        }
        return "reward_preview";
    }
}
