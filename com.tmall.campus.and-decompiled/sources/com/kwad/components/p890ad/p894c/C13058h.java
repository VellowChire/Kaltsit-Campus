package com.kwad.components.p890ad.p894c;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.p890ad.p894c.p897c.C13047c;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.ad.c.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13058h implements InterfaceC13048d, KsBannerAd {

    /* JADX INFO: renamed from: ce */
    private final KsAdVideoPlayConfig f55076ce = new KSAdVideoPlayConfigImpl();

    @NonNull
    private AdResultData mAdResultData;

    @NonNull
    private AdTemplate mAdTemplate;

    @Override // com.kwad.sdk.api.KsBannerAd
    public final boolean supportPushAd() {
        return false;
    }

    public C13058h(@NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    @Override // com.kwad.sdk.api.KsBannerAd
    public final int getECPM() {
        return C15132a.m68814aX(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.sdk.api.KsBannerAd
    public final void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    @Override // com.kwad.sdk.api.KsBannerAd
    public final void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        C14552c.m67187m(adTemplate, j2);
    }

    @Override // com.kwad.sdk.api.KsBannerAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        C14552c.m67122a(this.mAdTemplate, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsBannerAd
    public final int getMaterialType() {
        return C15132a.m68881bk(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.sdk.api.KsBannerAd
    public final int getInteractionType() {
        return C15132a.m68813aW(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.sdk.api.KsBannerAd
    public final View getView(Context context, KsBannerAd.BannerAdInteractionListener bannerAdInteractionListener, KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C13059i c13059i = null;
        if (context == null || !C15472o.m70427Gs().m70448Fx()) {
            return null;
        }
        try {
            C13047c.m59117ax();
            C14477c.m66871cg(this.mAdTemplate);
            C13059i c13059i2 = new C13059i(context, this.mAdResultData, ksAdVideoPlayConfig);
            try {
                c13059i2.setBannerAdListener(bannerAdInteractionListener);
                c13059i2.setBannerUpdateAdResultDataListener(this);
                C14478d.m66877f(C15136e.m69162eI(this.mAdTemplate), SystemClock.elapsedRealtime() - jElapsedRealtime);
                return c13059i2;
            } catch (Throwable th) {
                th = th;
                c13059i = c13059i2;
                ServiceProvider.reportSdkCaughtException(th);
                return c13059i;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.sdk.api.BaseKSAd
    public final Map<String, Object> getMediaExtraInfo() {
        HashMap map = new HashMap();
        if (C14969e.m68121JP()) {
            map.put(KSATConst.KS_LLS_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return map;
    }

    @Override // com.kwad.components.p890ad.p894c.InterfaceC13048d
    /* JADX INFO: renamed from: b */
    public final void mo59126b(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }
}
