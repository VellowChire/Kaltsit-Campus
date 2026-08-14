package com.kwad.components.core.p1001j;

import androidx.annotation.NonNull;
import com.kwad.sdk.api.KsInnerAd;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.core.j.b */
/* JADX INFO: loaded from: classes5.dex */
final class C13762b implements KsInnerAd {
    private final int aaV;

    @NonNull
    private final AdTemplate mAdTemplate;

    public C13762b(@NonNull AdTemplate adTemplate, int i) {
        this.mAdTemplate = adTemplate;
        this.aaV = i;
    }

    @NonNull
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.sdk.api.KsInnerAd
    public final int getType() {
        return this.aaV;
    }
}
