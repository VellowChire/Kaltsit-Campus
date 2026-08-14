package com.kwad.components.p890ad.splashscreen.p968c;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.proxy.C13918h;
import com.kwad.components.p890ad.splashscreen.DialogInterfaceOnDismissListenerC13489c;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13491b extends C13918h {

    /* JADX INFO: renamed from: GB */
    private KsSplashScreenAd.SplashScreenAdInteractionListener f57864GB;

    /* JADX INFO: renamed from: dH */
    private AbstractC15066b f57865dH;
    private AdResultData mAdResultData;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: b */
    public static C13491b m62285b(@NonNull AdResultData adResultData, AbstractC15066b abstractC15066b, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        Bundle bundle = new Bundle();
        bundle.putInt("ad_result_cache_idx", C13579f.m63023oU().m63027l(adResultData));
        C13491b c13491b = new C13491b();
        c13491b.setArguments(bundle);
        c13491b.m62284a(abstractC15066b);
        c13491b.setSplashScreenAdListener(splashScreenAdInteractionListener);
        return c13491b;
    }

    private void setSplashScreenAdListener(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        this.f57864GB = splashScreenAdInteractionListener;
    }

    /* JADX INFO: renamed from: a */
    private void m62284a(AbstractC15066b abstractC15066b) {
        this.f57865dH = abstractC15066b;
    }

    private void initData() {
        int i = getArguments().getInt("ad_result_cache_idx");
        if (i > 0) {
            AdResultData adResultDataM63025d = C13579f.m63023oU().m63025d(i, true);
            this.mAdResultData = adResultDataM63025d;
            this.mAdTemplate = C15134c.m69145r(adResultDataM63025d);
        }
    }

    @Override // com.kwad.components.core.proxy.C13918h
    /* JADX INFO: renamed from: nP */
    public final ViewGroup mo62286nP() {
        initData();
        if (this.mAdTemplate == null) {
            C13505b.m62406mv();
            C13505b.m62378a((AdTemplate) null, "adTemplate null", false);
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57864GB;
            if (splashScreenAdInteractionListener != null) {
                splashScreenAdInteractionListener.onAdShowError(0, "data parse error");
            }
            return null;
        }
        return DialogInterfaceOnDismissListenerC13489c.m62270a(this.mContext, this.mAdResultData, false, this.f57865dH, this.f57864GB);
    }
}
