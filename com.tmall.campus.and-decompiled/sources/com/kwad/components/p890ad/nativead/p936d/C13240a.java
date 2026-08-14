package com.kwad.components.p890ad.nativead.p936d;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.p1003l.C13767a;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.components.p890ad.nativead.C13244g;
import com.kwad.components.p890ad.p931k.C13219b;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15627o;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13240a extends C13219b {

    /* JADX INFO: renamed from: cA */
    private boolean f56385cA;

    /* JADX INFO: renamed from: cM */
    private OfflineOnAudioConflictListener f56386cM;

    /* JADX INFO: renamed from: ce */
    private KsAdVideoPlayConfig f56387ce;

    /* JADX INFO: renamed from: fF */
    private final InterfaceC15067c f56388fF;

    /* JADX INFO: renamed from: fU */
    private C13767a.b f56389fU;

    /* JADX INFO: renamed from: fx */
    private C14205c f56390fx;
    private boolean hasNoCache;
    private final AdInfo mAdInfo;
    private Context mContext;

    /* JADX INFO: renamed from: qO */
    private boolean f56391qO;

    /* JADX INFO: renamed from: qP */
    private boolean f56392qP;

    /* JADX INFO: renamed from: qQ */
    private C14012m f56393qQ;

    /* JADX INFO: renamed from: qR */
    private int f56394qR;

    /* JADX INFO: renamed from: qS */
    private long f56395qS;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m60778a(C13240a c13240a, int i) {
        c13240a.f56394qR = 3;
        return 3;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m60786c(C13240a c13240a, boolean z) {
        c13240a.f56385cA = false;
        return false;
    }

    public C13240a(@NonNull final AdTemplate adTemplate, C14205c c14205c, @NonNull DetailVideoView detailVideoView, @Nullable KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        super(adTemplate, detailVideoView);
        this.hasNoCache = false;
        this.f56388fF = new InterfaceC15067c() { // from class: com.kwad.components.ad.nativead.d.a.4
            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bz */
            public final void mo59300bz() {
                C13767a.m63956tm().m63957a(C13240a.this.getCurrentVoiceItem());
                C13240a.this.m60791fV();
            }

            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bA */
            public final void mo59299bA() {
                C13767a.m63956tm().m63958c(C13240a.this.f56389fU);
                C13240a.this.pause();
            }
        };
        this.f56386cM = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.nativead.d.a.6
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                C13240a.m60786c(C13240a.this, false);
                C13240a.this.setAudioEnabled(false);
            }
        };
        if (c14205c == null) {
            View view = (View) detailVideoView.getParent();
            c14205c = new C13244g(view == null ? detailVideoView : view);
        }
        this.f56390fx = c14205c;
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        if ((ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) && ((KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig).getVideoSoundValue() != 0) {
            this.f56391qO = ksAdVideoPlayConfig.isVideoSoundEnable();
        } else {
            this.f56391qO = C15132a.m68934ch(adInfoM69168eO);
        }
        this.f56387ce = ksAdVideoPlayConfig;
        this.mContext = detailVideoView.getContext();
        if (ksAdVideoPlayConfig != null) {
            try {
                this.hasNoCache = ksAdVideoPlayConfig.isNoCache();
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.d.a.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                super.onMediaPlayError(i, i2);
                C13823a.m64115vL().m64142m(adTemplate, i, i2);
            }
        };
        this.f56393qQ = c14012m;
        this.f56183Nx.m64865c(c14012m);
        m60784by();
        this.f56183Nx.m64861a(new InterfaceC15171c.e() { // from class: com.kwad.components.ad.nativead.d.a.2
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.e
            /* JADX INFO: renamed from: a */
            public final void mo59298a(InterfaceC15171c interfaceC15171c) {
                try {
                    if (C13240a.this.m60792fW() && C13240a.this.f56390fx.mo59205ah() && C13240a.this.m60790fU()) {
                        C13240a.this.f56183Nx.m64857a(C14530a.m67005cm(C13240a.this.mAdTemplate));
                        C13767a.m63956tm().m63957a(C13240a.this.getCurrentVoiceItem());
                        C13240a.this.f56183Nx.start(C13240a.this.f56395qS);
                    }
                } catch (Throwable th2) {
                    ServiceProvider.reportSdkCaughtException(th2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fU */
    public boolean m60790fU() {
        int i = this.f56394qR;
        return (i == 3 || i == 2) ? false : true;
    }

    /* JADX INFO: renamed from: bu */
    public final void m60800bu() {
        C15627o.m71408fr(this.mAdTemplate);
        if (this.f56183Nx.m64867xm() == null) {
            m60784by();
        }
        if (m60792fW() && this.f56390fx.mo59205ah()) {
            this.f56183Nx.m64857a(C14530a.m67005cm(this.mAdTemplate));
            C13767a.m63956tm().m63957a(getCurrentVoiceItem());
            this.f56183Nx.start(this.f56395qS);
        }
        this.f56183Nx.m64865c(new C14012m() { // from class: com.kwad.components.ad.nativead.d.a.3
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j, long j2) {
                if (j != 0) {
                    C13240a.this.f56395qS = j2;
                }
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                super.onMediaPlayCompleted();
                C13240a.this.f56395qS = 0L;
                C13240a.m60778a(C13240a.this, 3);
            }
        });
        this.f56390fx.mo65466a(this.f56388fF);
    }

    /* JADX INFO: renamed from: bw */
    public final void m60801bw() {
        C15627o.m71406fp(this.mAdTemplate);
        this.f56390fx.mo65467b(this.f56388fF);
        this.f56183Nx.release();
        C13767a.m63956tm().m63958c(this.f56389fU);
        C13958a.m64675aO(this.mContext).m64677b(this.f56386cM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fV */
    public void m60791fV() {
        int i = this.f56394qR;
        if (i == 1) {
            start();
            return;
        }
        if (i == 2) {
            pause();
        } else if (i == 3) {
            stop();
        } else {
            resume();
        }
    }

    private void start() {
        if (this.f56392qP) {
            resume();
        } else {
            m60802fX();
        }
    }

    private void stop() {
        this.f56183Nx.complete();
    }

    /* JADX INFO: renamed from: by */
    private void m60784by() {
        this.f56183Nx.m64859a(new C14531b.a(this.mAdTemplate).m67017dQ(C15136e.m69170eQ(this.mAdTemplate)).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67014a(this.mAdTemplate.mVideoPlayerStatus).m67016bD(this.hasNoCache).m67015b(C14530a.m67005cm(this.mAdTemplate)).m67013IG(), true, true, this.mDetailVideoView);
        setAudioEnabled(m60795h(this.f56391qO));
        if (m60792fW()) {
            this.f56183Nx.prepareAsync();
            C13958a.m64675aO(this.mContext).m64676a(this.f56386cM);
        }
    }

    @Override // com.kwad.components.p890ad.p931k.C13219b, com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void resume() {
        C13767a.m63956tm().m63957a(getCurrentVoiceItem());
        setAudioEnabled(m60795h(this.f56391qO));
        if (m60792fW()) {
            this.f56183Nx.start(this.f56395qS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m60795h(boolean z) {
        if (!z) {
            return false;
        }
        if (this.f56389fU != null) {
            C13767a.m63956tm();
            if (!C13767a.m63955b(this.f56389fU)) {
                return false;
            }
        }
        if (!C14969e.m68219hO()) {
            if (C13958a.m64675aO(this.mContext).m64680wE()) {
                return !C13958a.m64675aO(this.mContext).m64679wD();
            }
            return C13958a.m64675aO(this.mContext).m64678bd(false);
        }
        if (!this.f56385cA) {
            this.f56385cA = C13958a.m64675aO(this.mContext).m64678bd(true);
        }
        return this.f56385cA;
    }

    /* JADX INFO: renamed from: af */
    public final void m60799af(int i) {
        this.f56394qR = i;
        if (this.f56390fx.mo59205ah()) {
            m60791fV();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudioEnabled(boolean z) {
        this.f56183Nx.setAudioEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fW */
    public boolean m60792fW() {
        if (this.f56392qP) {
            return true;
        }
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.f56387ce;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 1) {
                return C15562aq.isNetworkConnected(this.mContext);
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 2) {
                return C15562aq.isWifiConnected(this.mContext);
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 3) {
                return false;
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                return C15562aq.isWifiConnected(this.mContext) || (kSAdVideoPlayConfigImpl.isDataFlowAutoStart() && C15562aq.isMobileConnected(this.mContext));
            }
        }
        if (C15132a.m68936cj(this.mAdInfo) && C15562aq.isNetworkConnected(this.mContext)) {
            return true;
        }
        return C15132a.m68937ck(this.mAdInfo) && C15562aq.isWifiConnected(this.mContext);
    }

    /* JADX INFO: renamed from: fX */
    public final void m60802fX() {
        this.f56392qP = true;
        this.mAdInfo.isAllowVideoAutoPlay = true;
        if (this.f56390fx.mo59205ah()) {
            C15627o.m71407fq(this.mAdTemplate);
            this.f56183Nx.m64857a(C14530a.m67005cm(this.mAdTemplate));
            C13767a.m63956tm().m63957a(getCurrentVoiceItem());
            this.f56183Nx.start(this.f56395qS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C13767a.b getCurrentVoiceItem() {
        if (this.f56389fU == null) {
            this.f56389fU = new C13767a.b(new C13767a.c() { // from class: com.kwad.components.ad.nativead.d.a.5
                @Override // com.kwad.components.core.p1003l.C13767a.c
                /* JADX INFO: renamed from: bL */
                public final void mo59447bL() {
                    C13240a c13240a = C13240a.this;
                    c13240a.setAudioEnabled(c13240a.m60795h(c13240a.f56391qO));
                }
            });
        }
        return this.f56389fU;
    }
}
