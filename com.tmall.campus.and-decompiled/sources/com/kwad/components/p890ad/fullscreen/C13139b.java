package com.kwad.components.p890ad.fullscreen;

import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13139b {

    /* JADX INFO: renamed from: jM */
    public final boolean f55681jM = C13256b.m60910ia();
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    public C13139b(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
    }

    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    /* JADX INFO: renamed from: da */
    public final AdInfo m59974da() {
        return this.mAdInfo;
    }

    /* JADX INFO: renamed from: db */
    public final boolean m59975db() {
        return C15136e.m69180fa(this.mAdTemplate);
    }
}
