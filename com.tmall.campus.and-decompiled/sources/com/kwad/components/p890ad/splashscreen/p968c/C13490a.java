package com.kwad.components.p890ad.splashscreen.p968c;

import android.content.Context;
import com.kwad.components.p890ad.splashscreen.p966a.AbstractC13486a;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.core.fragment.KsFragment;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.response.model.AdResultData;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13490a extends AbstractC13486a {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return AbstractC13486a.class;
    }

    @Override // com.kwad.components.p890ad.splashscreen.p966a.AbstractC13486a
    /* JADX INFO: renamed from: a */
    public final KsFragment mo62255a(AdResultData adResultData, AbstractC15066b abstractC15066b, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        return C13491b.m62285b(adResultData, abstractC15066b, splashScreenAdInteractionListener);
    }
}
