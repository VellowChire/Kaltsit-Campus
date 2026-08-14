package com.kwad.components.p890ad.draw.p902b;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.p890ad.draw.p901a.C13066d;
import com.kwad.components.p890ad.draw.p903c.C13072a;
import com.kwad.components.p890ad.draw.presenter.p905b.C13077a;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.mvp.AbstractC15470a;
import com.kwad.sdk.service.ServiceProvider;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13070b extends AbstractC15470a {

    /* JADX INFO: renamed from: dB */
    @Nullable
    public KsDrawAd.AdInteractionListener f55095dB;

    /* JADX INFO: renamed from: dR */
    private boolean f55096dR;

    /* JADX INFO: renamed from: dS */
    @Nullable
    public C13072a f55097dS;

    /* JADX INFO: renamed from: dT */
    @Nullable
    public IAdLivePlayModule f55098dT;

    /* JADX INFO: renamed from: dU */
    @Nullable
    public IAdLiveOfflineView f55099dU;

    /* JADX INFO: renamed from: dV */
    @NonNull
    public C13077a f55100dV;

    /* JADX INFO: renamed from: dW */
    @Nullable
    public C13221b f55101dW;

    @Nullable
    public C13609d mApkDownloadHelper;

    @NonNull
    public AdBaseFrameLayout mRootContainer;

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            c13609d.clear();
        }
        IAdLivePlayModule iAdLivePlayModule = this.f55098dT;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.release();
            this.f55098dT = null;
        }
        IAdLiveOfflineView iAdLiveOfflineView = this.f55099dU;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.onDestroy();
            this.f55099dU = null;
        }
        C13072a c13072a = this.f55097dS;
        if (c13072a != null) {
            c13072a.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m59268a(int i, Context context, final int i2, int i3) {
        C13606a.a aVarM63210aN = new C13606a.a(context).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63221as(false).m63210aN(i3);
        IAdLivePlayModule iAdLivePlayModule = this.f55098dT;
        C13606a.m63178a(aVarM63210aN.m63198D(iAdLivePlayModule == null ? 0L : iAdLivePlayModule.getPlayDuration()).m63203aA(true).m63209aM(i2).m63208aL(i).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.draw.b.b.1
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                try {
                    C13070b.this.m59266a(i2, null);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m59266a(int i, C14554b c14554b) {
        if (c14554b == null) {
            c14554b = new C14554b();
        }
        c14554b.m67225ec(i);
        c14554b.m67245f(this.mRootContainer.getTouchCoords());
        C14552c.m67132a(this.mAdTemplate, c14554b, (JSONObject) null);
        KsDrawAd.AdInteractionListener adInteractionListener = this.f55095dB;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        if (this.f55096dR) {
            return;
        }
        C13066d.m59249b(this.mAdTemplate, 1);
        AdTemplate adTemplate = this.mAdTemplate;
        C13066d.m59257h(adTemplate, 1, C15133b.m69008dF(adTemplate) ? 2 : 1);
        this.f55096dR = true;
    }
}
