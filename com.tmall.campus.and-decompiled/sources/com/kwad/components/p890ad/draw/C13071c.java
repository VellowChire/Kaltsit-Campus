package com.kwad.components.p890ad.draw;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.internal.api.C13758c;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.internal.api.InterfaceC13757b;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.p890ad.draw.p901a.C13066d;
import com.kwad.components.p890ad.draw.view.C13091b;
import com.kwad.components.p890ad.draw.view.C13092c;
import com.kwad.components.p890ad.draw.view.ViewOnClickListenerC13090a;
import com.kwad.components.p890ad.p920i.C13166b;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.api.core.AbstractKsDrawAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.wrapper.C15668m;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13071c extends AbstractKsDrawAd implements InterfaceC13756a {

    /* JADX INFO: renamed from: dB */
    @Nullable
    private KsDrawAd.AdInteractionListener f55105dB;

    /* JADX INFO: renamed from: dC */
    private C13091b f55106dC;

    /* JADX INFO: renamed from: dD */
    private ViewOnClickListenerC13090a f55107dD;

    /* JADX INFO: renamed from: dE */
    private C13092c f55108dE;

    /* JADX INFO: renamed from: dG */
    private FrameLayout f55110dG;
    private AdInfo mAdInfo;

    @NonNull
    private AdResultData mAdResultData;

    @NonNull
    private AdTemplate mAdTemplate;
    private long startTime;

    /* JADX INFO: renamed from: dF */
    private boolean f55109dF = false;

    /* JADX INFO: renamed from: bz */
    private C13758c f55104bz = new C13758c();

    /* JADX INFO: renamed from: dH */
    private final AbstractC15066b f55111dH = new AbstractC15066b() { // from class: com.kwad.components.ad.draw.c.2
        @Override // com.kwad.sdk.core.p1120j.AbstractC15066b
        /* JADX INFO: renamed from: aP */
        public final void mo59280aP() {
            C13071c.this.f55104bz.m63938h(C13071c.this);
        }

        @Override // com.kwad.sdk.core.p1120j.AbstractC15066b
        /* JADX INFO: renamed from: aQ */
        public final void mo59281aQ() {
            C13071c.this.f55104bz.m63939i(C13071c.this);
        }
    };

    /* JADX INFO: renamed from: dI */
    private final KsDrawAd.AdInteractionListener f55112dI = new KsDrawAd.AdInteractionListener() { // from class: com.kwad.components.ad.draw.c.3
        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public final void onAdClicked() {
            if (C13071c.this.f55105dB != null) {
                C13071c.this.f55105dB.onAdClicked();
            }
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public final void onAdShow() {
            if (C13071c.this.f55105dB != null) {
                C13071c.this.f55105dB.onAdShow();
            }
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public final void onVideoPlayStart() {
            if (C13071c.this.f55105dB != null) {
                try {
                    C13071c.this.f55105dB.onVideoPlayStart();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public final void onVideoPlayPause() {
            if (C13071c.this.f55105dB != null) {
                try {
                    C13071c.this.f55105dB.onVideoPlayPause();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public final void onVideoPlayResume() {
            if (C13071c.this.f55105dB != null) {
                try {
                    C13071c.this.f55105dB.onVideoPlayResume();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public final void onVideoPlayEnd() {
            if (C13071c.this.f55105dB != null) {
                try {
                    C13071c.this.f55105dB.onVideoPlayEnd();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public final void onVideoPlayError() {
            if (C13071c.this.f55105dB != null) {
                try {
                    C13071c.this.f55105dB.onVideoPlayError();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.ad.draw.c$a */
    public interface a {
        /* JADX INFO: renamed from: aN */
        void mo59278aN();

        /* JADX INFO: renamed from: aO */
        void mo59279aO();
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final boolean supportPushAd() {
        return true;
    }

    public C13071c(@NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        this.mAdTemplate = adTemplateM69145r;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplateM69145r);
        this.mAdInfo = adInfoM69168eO;
        KSImageLoader.preloadImage(C15132a.m68845bA(adInfoM69168eO).getUrl(), this.mAdTemplate);
        C13166b.m60111gd().m60115a(this);
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final int getECPM() {
        return C15132a.m68814aX(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        C14552c.m67187m(adTemplate, j2);
    }

    @Override // com.kwad.sdk.api.BaseKSAd
    public final Map<String, Object> getMediaExtraInfo() {
        HashMap map = new HashMap();
        if (C14969e.m68121JP()) {
            map.put(KSATConst.KS_LLS_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return map;
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        C14552c.m67122a(this.mAdTemplate, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.core.AbstractKsDrawAd
    @Nullable
    public final View getDrawView2(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (context == null || !C15472o.m70427Gs().m70448Fx()) {
            return null;
        }
        if (m59273aM()) {
            return this.f55110dG;
        }
        this.f55110dG = new FrameLayout(context);
        C13066d.m59259m(this.mAdTemplate);
        this.startTime = SystemClock.elapsedRealtime();
        try {
            context = C15668m.wrapContextIfNeed(context);
            if (C15133b.m69008dF(this.mAdTemplate)) {
                m59270a(context, this.f55110dG);
            } else {
                m59275b(context, this.f55110dG);
                C13066d.m59250b(this.mAdTemplate, SystemClock.elapsedRealtime() - this.startTime, 1, 1, true);
            }
        } catch (Throwable th) {
            if (C15472o.m70427Gs().m70445Fu()) {
                RuntimeException runtimeException = new RuntimeException("context:" + context.getClass().getName() + "--classloader:" + context.getClass().getClassLoader());
                runtimeException.addSuppressed(th);
                C13066d.m59253c(this.mAdTemplate, SystemClock.elapsedRealtime() - this.startTime, th.getMessage());
                C13589a.reportSdkCaughtException(runtimeException);
            } else {
                throw th;
            }
        }
        if (!m59273aM()) {
            return null;
        }
        try {
            C14478d.m66877f(C15136e.m69162eI(this.mAdTemplate), SystemClock.elapsedRealtime() - jElapsedRealtime);
        } catch (Throwable th2) {
            ServiceProvider.reportSdkCaughtException(th2);
        }
        return this.f55110dG;
    }

    /* JADX INFO: renamed from: aM */
    private boolean m59273aM() {
        FrameLayout frameLayout = this.f55110dG;
        return frameLayout != null && frameLayout.getChildCount() == 1;
    }

    /* JADX INFO: renamed from: a */
    private void m59270a(final Context context, final ViewGroup viewGroup) {
        if (this.f55108dE == null) {
            C13092c c13092c = new C13092c(context);
            this.f55108dE = c13092c;
            c13092c.setPageExitListener(this.f55111dH);
            this.f55108dE.setAdInteractionListener(this.f55105dB);
            this.f55108dE.setTKLoadStateListener(new a() { // from class: com.kwad.components.ad.draw.c.1
                @Override // com.kwad.components.p890ad.draw.C13071c.a
                /* JADX INFO: renamed from: aN */
                public final void mo59278aN() {
                    try {
                        C14478d.m66875b(C15136e.m69162eI(C13071c.this.mAdTemplate), 2, SystemClock.elapsedRealtime() - C13071c.this.startTime);
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                    C13066d.m59250b(C13071c.this.mAdTemplate, SystemClock.elapsedRealtime() - C13071c.this.startTime, 2, 2, false);
                }

                @Override // com.kwad.components.p890ad.draw.C13071c.a
                /* JADX INFO: renamed from: aO */
                public final void mo59279aO() {
                    viewGroup.removeAllViews();
                    C13071c.this.m59275b(context, viewGroup);
                    C13066d.m59250b(C13071c.this.mAdTemplate, SystemClock.elapsedRealtime() - C13071c.this.startTime, 1, 2, true);
                }
            });
            this.f55108dE.m59495c(this.mAdResultData);
        }
        m59271a(viewGroup, this.f55108dE);
    }

    /* JADX INFO: renamed from: a */
    private static void m59271a(ViewGroup viewGroup, View view) {
        if (viewGroup == null || view == null || view.getParent() != null) {
            return;
        }
        viewGroup.removeAllViews();
        viewGroup.addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m59275b(Context context, ViewGroup viewGroup) {
        if (C15132a.m68925cY(this.mAdInfo)) {
            if (this.f55107dD == null) {
                ViewOnClickListenerC13090a viewOnClickListenerC13090a = new ViewOnClickListenerC13090a(context, this.mAdTemplate);
                this.f55107dD = viewOnClickListenerC13090a;
                viewOnClickListenerC13090a.setPageExitListener(this.f55111dH);
                this.f55107dD.setAdInteractionListener(this.f55105dB);
                this.f55107dD.m59444bE();
            } else {
                C14994c.m68254i("KSDrawAdControl", "mDrawAdLiveView is not null");
            }
            m59271a(viewGroup, this.f55107dD);
            return;
        }
        if (this.f55106dC == null) {
            C13091b c13091b = new C13091b(context);
            this.f55106dC = c13091b;
            c13091b.setPageExitListener(this.f55111dH);
            this.f55106dC.setAdInteractionListener(this.f55105dB);
            this.f55106dC.m59468o(this.mAdTemplate);
        } else {
            C14994c.m68254i("KSDrawAdControl", "mDrawVideoView is not null");
        }
        m59271a(viewGroup, this.f55106dC);
        try {
            C14478d.m66875b(C15136e.m69162eI(this.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.startTime);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f55105dB = adInteractionListener;
        C13091b c13091b = this.f55106dC;
        if (c13091b != null) {
            c13091b.setAdInteractionListener(adInteractionListener);
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final int getMaterialType() {
        return C15132a.m68881bk(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final int getInteractionType() {
        return C15132a.m68813aW(C15136e.m69168eO(this.mAdTemplate));
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final void setVideoSoundEnable(boolean z) {
        C13091b c13091b = this.f55106dC;
        if (c13091b != null) {
            c13091b.setVideoSound(z);
        }
        ViewOnClickListenerC13090a viewOnClickListenerC13090a = this.f55107dD;
        if (viewOnClickListenerC13090a != null) {
            viewOnClickListenerC13090a.setVideoSound(z);
        }
        C13092c c13092c = this.f55108dE;
        if (c13092c != null) {
            c13092c.setVideoSound(z);
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final void controlPlayerStatus() {
        this.f55109dF = true;
        C13091b c13091b = this.f55106dC;
        if (c13091b != null) {
            c13091b.m59467bQ();
        }
        C13092c c13092c = this.f55108dE;
        if (c13092c != null) {
            c13092c.m59494bQ();
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final void play() {
        if (this.f55109dF) {
            C13091b c13091b = this.f55106dC;
            if (c13091b != null) {
                c13091b.play();
            }
            C13092c c13092c = this.f55108dE;
            if (c13092c != null) {
                c13092c.m59493L(1);
            }
        }
    }

    @Override // com.kwad.sdk.api.KsDrawAd
    public final void pause() {
        if (this.f55109dF) {
            C13091b c13091b = this.f55106dC;
            if (c13091b != null) {
                c13091b.pause();
            }
            C13092c c13092c = this.f55108dE;
            if (c13092c != null) {
                c13092c.m59493L(2);
            }
        }
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: a */
    public final void mo59036a(InterfaceC13757b interfaceC13757b) {
        this.f55104bz.m63936a(interfaceC13757b);
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: b */
    public final void mo59037b(InterfaceC13757b interfaceC13757b) {
        this.f55104bz.m63937b(interfaceC13757b);
    }
}
