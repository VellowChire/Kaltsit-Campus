package com.kwad.components.p890ad.p894c;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.AbstractC15470a;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13042b extends AbstractC15470a {

    /* JADX INFO: renamed from: bQ */
    public FrameLayout f54975bQ;

    /* JADX INFO: renamed from: bR */
    public a f54976bR;

    /* JADX INFO: renamed from: bS */
    public KsAdVideoPlayConfig f54977bS;

    /* JADX INFO: renamed from: bT */
    public List<AdTemplate> f54978bT;

    /* JADX INFO: renamed from: bU */
    public long f54979bU;

    /* JADX INFO: renamed from: bV */
    private KsBannerAd.BannerAdInteractionListener f54980bV;

    /* JADX INFO: renamed from: bW */
    private InterfaceC13048d f54981bW;

    /* JADX INFO: renamed from: bX */
    public StyleTemplate f54982bX;

    /* JADX INFO: renamed from: bY */
    public boolean f54983bY = false;
    public AdResultData mAdResultData;

    @NonNull
    public SceneImpl mAdScene;
    public Context mContext;

    /* JADX INFO: renamed from: com.kwad.components.ad.c.b$a */
    public interface a {
        /* JADX INFO: renamed from: ad */
        void mo59063ad();
    }

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
    }

    /* JADX INFO: renamed from: a */
    public final void m59057a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m59054a(AdTemplate adTemplate) {
        AdMatrixInfo.AdBannerTKInfo adBannerTKInfoM69045dZ;
        return C14969e.m68118JM() && (adBannerTKInfoM69045dZ = C15133b.m69045dZ(adTemplate)) != null && !TextUtils.isEmpty(adBannerTKInfoM69045dZ.templateId) && adBannerTKInfoM69045dZ.renderType == 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m59056a(KsBannerAd.BannerAdInteractionListener bannerAdInteractionListener) {
        this.f54980bV = bannerAdInteractionListener;
    }

    public final void setBannerUpdateAdResultDataListener(InterfaceC13048d interfaceC13048d) {
        this.f54981bW = interfaceC13048d;
    }

    /* JADX INFO: renamed from: a */
    public final void m59055a(a aVar) {
        this.f54976bR = aVar;
    }

    @MainThread
    /* JADX INFO: renamed from: aa */
    public final void m59058aa() {
        this.mAdTemplate.converted = true;
        KsBannerAd.BannerAdInteractionListener bannerAdInteractionListener = this.f54980bV;
        if (bannerAdInteractionListener != null) {
            bannerAdInteractionListener.onAdShow();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: ab */
    public final void m59059ab() {
        this.mAdTemplate.converted = true;
        KsBannerAd.BannerAdInteractionListener bannerAdInteractionListener = this.f54980bV;
        if (bannerAdInteractionListener != null) {
            bannerAdInteractionListener.onAdClicked();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: ac */
    public final void m59060ac() {
        KsBannerAd.BannerAdInteractionListener bannerAdInteractionListener = this.f54980bV;
        if (bannerAdInteractionListener != null) {
            bannerAdInteractionListener.onAdClose();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: c */
    public final void m59062c(int i, String str) {
        KsBannerAd.BannerAdInteractionListener bannerAdInteractionListener = this.f54980bV;
        if (bannerAdInteractionListener != null) {
            bannerAdInteractionListener.onAdShowError(0, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m59061b(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        this.f54981bW.mo59126b(adTemplate);
    }
}
