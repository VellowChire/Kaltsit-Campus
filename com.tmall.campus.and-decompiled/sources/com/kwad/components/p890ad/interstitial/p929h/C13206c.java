package com.kwad.components.p890ad.interstitial.p929h;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.interstitial.AlertDialogC13186d;
import com.kwad.components.p890ad.interstitial.p922b.C13182b;
import com.kwad.components.p890ad.interstitial.p926f.C13193a;
import com.kwad.components.p890ad.interstitial.p926f.C13196b;
import com.kwad.components.p890ad.interstitial.p926f.C13197c;
import com.kwad.components.p890ad.interstitial.p926f.C13198d;
import com.kwad.components.p890ad.interstitial.p926f.C13199e;
import com.kwad.components.p890ad.interstitial.p926f.C13200f;
import com.kwad.components.p890ad.interstitial.p926f.C13201g;
import com.kwad.components.p890ad.interstitial.p926f.p927a.C13195b;
import com.kwad.components.p890ad.interstitial.p928g.C13203b;
import com.kwad.components.p890ad.interstitial.p929h.C13207d;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.h.c */
/* JADX INFO: loaded from: classes5.dex */
public class C13206c extends AbstractC13204a {

    /* JADX INFO: renamed from: ce */
    public KsAdVideoPlayConfig f56114ce;

    /* JADX INFO: renamed from: ls */
    public KsInterstitialAd.AdInteractionListener f56115ls;

    /* JADX INFO: renamed from: lx */
    public AlertDialogC13186d f56116lx;
    protected AdInfo mAdInfo;

    @NonNull
    public AdResultData mAdResultData;

    @NonNull
    protected AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: mN */
    protected C13197c f56117mN;

    /* JADX INFO: renamed from: mR */
    private boolean f56118mR;

    /* JADX INFO: renamed from: mS */
    private C13197c.a f56119mS;

    /* JADX INFO: renamed from: mU */
    private AbstractC14174g f56120mU;

    /* JADX INFO: renamed from: nb */
    private int f56121nb;

    /* JADX INFO: renamed from: oA */
    @Nullable
    protected C13196b f56122oA;

    /* JADX INFO: renamed from: oB */
    private boolean f56123oB;

    /* JADX INFO: renamed from: oC */
    public ViewGroup f56124oC;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m60452a(C13206c c13206c, boolean z) {
        c13206c.f56123oB = false;
        return false;
    }

    public C13206c(@NonNull Context context) {
        this(context, null);
    }

    public C13206c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f56121nb = -1;
        this.f56120mU = new AbstractC14174g() { // from class: com.kwad.components.ad.interstitial.h.c.1
            @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14169b
            /* JADX INFO: renamed from: x */
            public final void mo60054x(String str) {
                if ("tk_interstitial".equals(str)) {
                    C13206c.m60452a(C13206c.this, false);
                    C13196b c13196b = C13206c.this.f56122oA;
                    if (c13196b != null) {
                        c13196b.m70403oe();
                    }
                    C13206c c13206c = C13206c.this;
                    c13206c.f56122oA = c13206c.m60454fg();
                    C13206c c13206c2 = C13206c.this;
                    c13206c2.f56122oA.m70398N(c13206c2.f56124oC);
                    C13206c c13206c3 = C13206c.this;
                    c13206c3.f56122oA.m70404q(c13206c3.f56117mN);
                }
            }

            @Override // com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g
            /* JADX INFO: renamed from: a */
            public final void mo60053a(String str, long j, long j2, long j3) {
                C13206c c13206c = C13206c.this;
                C13197c c13197c = c13206c.f56117mN;
                c13197c.f56018na = true;
                try {
                    if (c13206c.f56116lx.mStartRenderTime > 0) {
                        C14478d.m66875b(C15136e.m69162eI(c13197c.mAdTemplate), 2, SystemClock.elapsedRealtime() - C13206c.this.f56116lx.mStartRenderTime);
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
        this.f56124oC = (ViewGroup) C15668m.inflate(context, getLayoutId(), this);
    }

    public int getLayoutId() {
        return C14385R.layout.ksad_interstitial;
    }

    public void setTkLoadListenerAdapter(AbstractC14174g abstractC14174g) {
        this.f56120mU = abstractC14174g;
    }

    /* JADX INFO: renamed from: ff */
    private C13197c m60453ff() {
        C13197c c13197c = new C13197c();
        c13197c.m60338a(this.mAdResultData);
        c13197c.setAdTemplate(this.mAdTemplate);
        c13197c.f56004ls = this.f56115ls;
        c13197c.f56005lx = this.f56116lx;
        c13197c.mApkDownloadHelper = new C13609d(this.mAdTemplate);
        c13197c.f56000ce = this.f56114ce;
        c13197c.f55999cB = new TextureViewSurfaceTextureListenerC15175a(this.mContext);
        KSFrameLayout kSFrameLayout = (KSFrameLayout) this.f56124oC.findViewById(C14385R.id.ksad_container);
        c13197c.f56001gp = kSFrameLayout;
        C13203b c13203b = new C13203b(kSFrameLayout, C14969e.m68146Jx());
        c13197c.f56003lq = c13203b;
        c13203b.m65462Aa();
        c13197c.f56019nb = this.f56121nb;
        c13197c.f56009mR = this.f56118mR;
        c13197c.f56010mS = this.f56119mS;
        c13197c.f56012mU = this.f56120mU;
        c13197c.f56006mO = m60451a(this.mContext, C15136e.m69168eO(this.mAdTemplate), c13197c);
        return c13197c;
    }

    /* JADX INFO: renamed from: a */
    private C13207d m60451a(Context context, AdInfo adInfo, C13197c c13197c) {
        boolean zM60330a = C13197c.m60330a(this.mContext, adInfo);
        C13207d.a aVar = new C13207d.a();
        aVar.m60488w(zM60330a);
        aVar.m60489x(!c13197c.m60333M(context) && C13182b.m60209dP());
        aVar.m60485ac(C13182b.m60210dQ());
        aVar.m60490y((C15132a.m68873bc(adInfo) && C15564as.m71004VM()) ? false : true);
        return new C13207d(context, aVar);
    }

    @NonNull
    /* JADX INFO: renamed from: fg */
    public final C13196b m60454fg() {
        C13196b c13196b = new C13196b();
        if (this.f56123oB) {
            c13196b.m70401a(new C13195b());
        } else {
            if (C15132a.m68879bi(this.mAdInfo)) {
                c13196b.m70401a(new C13200f());
            }
            c13196b.m70401a(new C13201g());
            c13196b.m70401a(new C13198d());
            if (C15132a.m68812aV(this.mAdInfo)) {
                c13196b.m70401a(new C13193a());
            }
            if (this.f56117mN.m60333M(getContext())) {
                c13196b.m70401a(new C13199e());
            }
            try {
                if (this.f56116lx.mStartRenderTime > 0) {
                    C14478d.m66875b(C15136e.m69162eI(this.f56117mN.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.f56116lx.mStartRenderTime);
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        return c13196b;
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    public void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.f56115ls = adInteractionListener;
        C13197c c13197c = this.f56117mN;
        if (c13197c != null) {
            c13197c.f56004ls = adInteractionListener;
        }
    }

    public void setAggregateAdView(boolean z) {
        this.f56118mR = z;
        C13197c c13197c = this.f56117mN;
        if (c13197c != null) {
            c13197c.f56009mR = z;
        }
    }

    public void setAdAggregateClickActionListener(C13197c.a aVar) {
        this.f56119mS = aVar;
        C13197c c13197c = this.f56117mN;
        if (c13197c != null) {
            c13197c.f56010mS = aVar;
        }
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    /* JADX INFO: renamed from: a */
    public final void mo60193a(@NonNull AdResultData adResultData, AlertDialogC13186d alertDialogC13186d, @NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, int i) {
        mo60204a(adResultData, i);
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.realShowType = 2;
        this.f56114ce = ksAdVideoPlayConfig;
        this.f56116lx = alertDialogC13186d;
        this.f56123oB = C15133b.m69014dJ(adTemplate);
        this.f56115ls = adInteractionListener;
        this.f56117mN = m60453ff();
        if (this.f56122oA == null) {
            this.f56122oA = m60454fg();
        }
        this.f56122oA.m70398N(this.f56124oC);
        this.f56122oA.m70404q(this.f56117mN);
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    /* JADX INFO: renamed from: a */
    public final void mo60194a(@NonNull AdResultData adResultData, AlertDialogC13186d alertDialogC13186d, @NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, int i, boolean z) {
        mo60204a(adResultData, i);
        this.mAdTemplate.realShowType = 2;
        this.f56114ce = ksAdVideoPlayConfig;
        this.f56116lx = alertDialogC13186d;
        this.f56123oB = z;
        this.f56115ls = adInteractionListener;
        this.f56117mN = m60453ff();
        if (this.f56122oA == null) {
            this.f56122oA = m60454fg();
        }
        this.f56122oA.m70398N(this.f56124oC);
        this.f56122oA.m70404q(this.f56117mN);
    }

    /* JADX INFO: renamed from: a */
    public void mo60204a(AdResultData adResultData, int i) {
        List<AdTemplate> adTemplateList = adResultData.getAdTemplateList();
        if (adTemplateList != null && i < adTemplateList.size()) {
            this.mAdTemplate = adTemplateList.get(i);
        } else {
            this.mAdTemplate = C15134c.m69145r(adResultData);
        }
        this.mAdResultData = C15134c.m69142a(adResultData, this.mAdTemplate);
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
    }

    public void setAggregateShowTriggerType(int i) {
        this.f56121nb = i;
        C13197c c13197c = this.f56117mN;
        if (c13197c != null) {
            c13197c.f56019nb = i;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C13197c c13197c = this.f56117mN;
        if (c13197c != null) {
            c13197c.release();
        }
        C13196b c13196b = this.f56122oA;
        if (c13196b != null) {
            c13196b.destroy();
        }
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    /* JADX INFO: renamed from: dH */
    public final void mo60195dH() {
        C13196b c13196b = this.f56122oA;
        if (c13196b != null) {
            c13196b.mo60324dY();
        }
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.AbstractC13204a
    /* JADX INFO: renamed from: dI */
    public final void mo60196dI() {
        C13196b c13196b = this.f56122oA;
        if (c13196b != null) {
            c13196b.mo60325dZ();
        }
    }

    /* JADX INFO: renamed from: fh */
    public final void m60455fh() {
        C13197c c13197c = this.f56117mN;
        if (c13197c == null || !c13197c.f56017mZ) {
            return;
        }
        c13197c.m60347ea();
    }

    /* JADX INFO: renamed from: fi */
    public final void m60456fi() {
        C13197c c13197c = this.f56117mN;
        if (c13197c != null) {
            if (this.f56123oB || c13197c.f56017mZ) {
                c13197c.m60348eb();
            }
        }
    }

    /* JADX INFO: renamed from: fj */
    public final void m60457fj() {
        if (this.f56117mN != null) {
            this.f56117mN.m60340a(new C13197c.c(this.mContext).m60361l(true).m60353X(1).m60363n(true).m60352W(2));
        }
    }

    /* JADX INFO: renamed from: fk */
    public final boolean m60458fk() {
        C13197c c13197c = this.f56117mN;
        if (c13197c != null) {
            return c13197c.f56018na;
        }
        return false;
    }
}
