package com.kwad.components.p890ad.draw.p903c;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.video.C14001b;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.p890ad.p931k.C13219b;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15627o;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13072a extends C13219b {

    /* JADX INFO: renamed from: fA */
    private boolean f55118fA;

    /* JADX INFO: renamed from: fB */
    private int f55119fB;

    /* JADX INFO: renamed from: fC */
    public boolean f55120fC;

    /* JADX INFO: renamed from: fD */
    public int f55121fD;

    /* JADX INFO: renamed from: fE */
    private boolean f55122fE;

    /* JADX INFO: renamed from: fF */
    private final InterfaceC15067c f55123fF;

    /* JADX INFO: renamed from: fw */
    private long f55124fw;

    /* JADX INFO: renamed from: fx */
    private C14205c f55125fx;

    /* JADX INFO: renamed from: fy */
    private C14530a f55126fy;

    /* JADX INFO: renamed from: fz */
    private boolean f55127fz;
    private Context mContext;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m59285a(C13072a c13072a, boolean z) {
        c13072a.f55122fE = true;
        return true;
    }

    public C13072a(@NonNull AdTemplate adTemplate, @NonNull C14205c c14205c, @NonNull DetailVideoView detailVideoView) {
        super(adTemplate, detailVideoView);
        this.f55118fA = false;
        this.f55119fB = -1;
        this.f55120fC = true;
        this.f55121fD = 0;
        this.f55123fF = new InterfaceC15067c() { // from class: com.kwad.components.ad.draw.c.a.3
            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bz */
            public final void mo59300bz() {
                if (C13072a.this.f55126fy == null) {
                    C13072a c13072a = C13072a.this;
                    c13072a.f55126fy = C14530a.m67005cm(c13072a.mAdTemplate);
                    C13072a.this.f56183Nx.m64857a(C13072a.this.f55126fy);
                }
                if (C13072a.this.f55122fE || C13072a.this.f55127fz || !C13072a.this.m59287bv()) {
                    return;
                }
                C13072a.this.resume();
            }

            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bA */
            public final void mo59299bA() {
                C13072a.this.pause();
            }
        };
        this.f55124fw = C15132a.m68821ae(C15136e.m69168eO(this.mAdTemplate));
        this.f55125fx = c14205c;
        this.mContext = detailVideoView.getContext();
        m59288by();
        if (C15132a.m68935ci(C15136e.m69168eO(this.mAdTemplate))) {
            this.f56183Nx.setVolume(0.0f, 0.0f);
            this.f55118fA = true;
        }
        this.f56183Nx.m64861a(new InterfaceC15171c.e() { // from class: com.kwad.components.ad.draw.c.a.1
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.e
            /* JADX INFO: renamed from: a */
            public final void mo59298a(InterfaceC15171c interfaceC15171c) {
                try {
                    C13072a.this.start(C15627o.m71409fs(C13072a.this.mAdTemplate));
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }

    /* JADX INFO: renamed from: bu */
    public final void m59294bu() {
        long jM71409fs = C15627o.m71409fs(this.mAdTemplate);
        if (this.f56183Nx.m64867xm() == null) {
            m59288by();
        }
        start(jM71409fs);
        this.f55125fx.mo65466a(this.f55123fF);
        mo60550b((InterfaceC14011l) new C14012m() { // from class: com.kwad.components.ad.draw.c.a.2
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                C13072a.m59285a(C13072a.this, true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void start(long j) {
        if (this.f55125fx.mo59205ah() && m59287bv() && !this.f55122fE) {
            this.f56183Nx.m64857a(new C14530a(this.mAdTemplate, j));
            this.f56183Nx.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bv */
    public boolean m59287bv() {
        int i = this.f55121fD;
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return this.f55120fC;
        }
        return false;
    }

    public final void setVideoSound(boolean z) {
        C14001b c14001b = this.f56183Nx;
        if (c14001b == null) {
            return;
        }
        if (z) {
            c14001b.setVolume(1.0f, 1.0f);
            this.f55118fA = false;
        } else {
            c14001b.setVolume(0.0f, 0.0f);
            this.f55118fA = true;
        }
        this.f55119fB = 1;
    }

    /* JADX INFO: renamed from: bw */
    public final void m59295bw() {
        this.f55126fy = null;
        this.f55125fx.mo65467b(this.f55123fF);
        this.f56183Nx.release();
    }

    /* JADX INFO: renamed from: g */
    public final void m59297g(boolean z) {
        this.f55127fz = z;
    }

    /* JADX INFO: renamed from: bx */
    public final boolean m59296bx() {
        return this.f55122fE;
    }

    /* JADX INFO: renamed from: by */
    private void m59288by() {
        this.f56183Nx.m64858a(new C14531b.a(this.mAdTemplate).m67017dQ(C15136e.m69170eQ(this.mAdTemplate)).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67014a(this.mAdTemplate.mVideoPlayerStatus).m67015b(new C14530a(this.mAdTemplate, System.currentTimeMillis())).m67013IG(), this.mDetailVideoView);
        this.f56183Nx.prepareAsync();
        if (this.f55119fB != -1 || this.f55118fA) {
            setVideoSound(!this.f55118fA);
        }
    }

    @Override // com.kwad.components.p890ad.p931k.C13219b, com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void resume() {
        super.resume();
        C13958a.m64675aO(this.mContext).m64678bd(false);
    }
}
