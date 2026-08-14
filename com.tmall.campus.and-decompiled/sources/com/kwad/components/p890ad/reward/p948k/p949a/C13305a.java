package com.kwad.components.p890ad.reward.p948k.p949a;

import com.kwad.components.core.webview.tachikoma.p1045d.C14159b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p940c.C13262a;
import com.kwad.components.p890ad.reward.p940c.C13263b;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13305a extends C14159b {

    /* JADX INFO: renamed from: Ch */
    private C13290g f56757Ch;

    public C13305a(C13290g c13290g) {
        this.f56757Ch = c13290g;
    }

    /* JADX INFO: renamed from: b */
    public final void m61183b(C13263b c13263b) {
        C13262a.m60954ih().m60958a(this.mAdTemplate, c13263b);
    }

    /* JADX INFO: renamed from: kO */
    public final C13290g m61184kO() {
        return this.f56757Ch;
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.C14159b, com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        super.release();
        this.f56757Ch = null;
    }
}
