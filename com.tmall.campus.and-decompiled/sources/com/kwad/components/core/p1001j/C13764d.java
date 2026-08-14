package com.kwad.components.core.p1001j;

import androidx.annotation.Nullable;
import com.kwad.sdk.api.KsInnerAd;

/* JADX INFO: renamed from: com.kwad.components.core.j.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13764d {

    @Nullable
    private Object aaW;

    public C13764d(Object obj) {
        this.aaW = obj;
    }

    /* JADX INFO: renamed from: c */
    public final void m63953c(C13763c c13763c) {
        if (this.aaW == null || c13763c == null || c13763c.getHost() == null) {
            return;
        }
        try {
            ((KsInnerAd.KsInnerAdInteractionListener) this.aaW).onAdClicked((KsInnerAd) c13763c.getHost());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m63954d(C13763c c13763c) {
        if (this.aaW == null || c13763c == null || c13763c.getHost() == null) {
            return;
        }
        try {
            ((KsInnerAd.KsInnerAdInteractionListener) this.aaW).onAdShow((KsInnerAd) c13763c.getHost());
        } catch (Exception unused) {
        }
    }

    public final void destroy() {
        this.aaW = null;
    }
}
