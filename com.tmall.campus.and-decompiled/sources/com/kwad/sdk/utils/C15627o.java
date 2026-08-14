package com.kwad.sdk.utils;

import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.sdk.utils.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C15627o {
    public static long boK = -1;

    /* JADX INFO: renamed from: fp */
    public static void m71406fp(AdTemplate adTemplate) {
        if (adTemplate != null) {
            adTemplate.mVisibleTimeParam = boK;
            adTemplate.mOutClickTimeParam = boK;
        }
    }

    /* JADX INFO: renamed from: fq */
    public static void m71407fq(AdTemplate adTemplate) {
        if (adTemplate != null) {
            adTemplate.mOutClickTimeParam = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: fr */
    public static void m71408fr(AdTemplate adTemplate) {
        if (adTemplate != null) {
            adTemplate.mVisibleTimeParam = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: fs */
    public static long m71409fs(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return System.currentTimeMillis();
        }
        long j = adTemplate.mOutClickTimeParam;
        return j > 0 ? j : adTemplate.mVisibleTimeParam;
    }
}
