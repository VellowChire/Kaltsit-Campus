package com.kwad.components.p890ad.splashscreen;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.internal.api.C13758c;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.internal.api.InterfaceC13757b;
import com.kwad.components.p890ad.p920i.C13166b;
import com.kwad.components.p890ad.splashscreen.p966a.AbstractC13486a;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.core.AbstrackKsSplashScreenAd;
import com.kwad.sdk.api.core.KsAdSdkDynamicApi;
import com.kwad.sdk.api.core.fragment.KsFragment;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.api.model.KSAdInfoData;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class KsSplashScreenAdControl extends AbstrackKsSplashScreenAd implements InterfaceC13756a {

    /* JADX INFO: renamed from: Gz */
    private KsScene f57812Gz;

    /* JADX INFO: renamed from: bz */
    private C13758c f57813bz = new C13758c();

    /* JADX INFO: renamed from: dH */
    private AbstractC15066b f57814dH = new AbstractC15066b() { // from class: com.kwad.components.ad.splashscreen.KsSplashScreenAdControl.1
        @Override // com.kwad.sdk.core.p1120j.AbstractC15066b
        /* JADX INFO: renamed from: aP */
        public final void mo59280aP() {
            KsSplashScreenAdControl.this.f57813bz.m63938h(KsSplashScreenAdControl.this);
        }

        @Override // com.kwad.sdk.core.p1120j.AbstractC15066b
        /* JADX INFO: renamed from: aQ */
        public final void mo59281aQ() {
            KsSplashScreenAdControl.this.f57813bz.m63939i(KsSplashScreenAdControl.this);
        }
    };

    @NonNull
    private final AdResultData mAdResultData;

    @NonNull
    private final AdTemplate mAdTemplate;

    @Keep
    public boolean showSplashMiniWindowIfNeeded(Context context, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener, Rect rect) {
        return false;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final boolean supportPushAd() {
        return false;
    }

    public KsSplashScreenAdControl(@NonNull KsScene ksScene, @NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.f57812Gz = ksScene;
        this.mAdTemplate = adResultData.getAdTemplateList().get(0);
        C13166b.m60111gd().m60115a(this);
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public boolean isAdEnable() {
        if (SplashPreloadManager.m62243lZ().m62250h(this.mAdResultData)) {
            return true;
        }
        SplashPreloadManager.m62243lZ();
        return SplashPreloadManager.m62241i(this.mAdResultData);
    }

    @Override // com.kwad.sdk.api.core.AbstrackKsSplashScreenAd
    @Nullable
    public View getView2(Context context, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) throws Throwable {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (context == null || !C15472o.m70427Gs().m70448Fx()) {
            return null;
        }
        C14477c.m66871cg(this.mAdTemplate);
        DialogInterfaceOnDismissListenerC13489c dialogInterfaceOnDismissListenerC13489cM62270a = DialogInterfaceOnDismissListenerC13489c.m62270a(context, this.mAdResultData, true, this.f57814dH, splashScreenAdInteractionListener);
        try {
            C14478d.m66877f(C15136e.m69162eI(this.mAdTemplate), SystemClock.elapsedRealtime() - jElapsedRealtime);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return dialogInterfaceOnDismissListenerC13489cM62270a;
    }

    @NonNull
    @KsAdSdkDynamicApi
    @Keep
    public KsFragment getFragment2(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        C14477c.m66871cg(this.mAdTemplate);
        AbstractC13486a abstractC13486a = (AbstractC13486a) C14513d.m67002f(AbstractC13486a.class);
        if (abstractC13486a != null) {
            return abstractC13486a.mo62255a(this.mAdResultData, this.f57814dH, splashScreenAdInteractionListener);
        }
        return null;
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public boolean isVideo() {
        return C15132a.m68879bi(C15136e.m69168eO(this.mAdResultData.getAdTemplateList().get(0)));
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public int getECPM() {
        return C15132a.m68814aX(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    @Override // com.kwad.sdk.api.BaseKSAd
    public Map<String, Object> getMediaExtraInfo() {
        HashMap map = new HashMap();
        if (C14969e.m68121JP()) {
            map.put(KSATConst.KS_LLS_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return map;
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        C14552c.m67187m(adTemplate, j2);
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        C14552c.m67122a(this.mAdTemplate, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public KSAdInfoData getKSAdInfoData() {
        if (C14969e.m68210a(C14967c.aPU)) {
            return C15132a.m68978dr(C15136e.m69168eO(this.mAdTemplate));
        }
        return null;
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public int getMaterialType() {
        return C15132a.m68881bk(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public int getInteractionType() {
        return C15132a.m68813aW(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: a */
    public final void mo59036a(InterfaceC13757b interfaceC13757b) {
        this.f57813bz.m63936a(interfaceC13757b);
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: b */
    public final void mo59037b(InterfaceC13757b interfaceC13757b) {
        this.f57813bz.m63937b(interfaceC13757b);
    }
}
