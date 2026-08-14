package com.kwad.components.p890ad.reward.p953m;

import android.content.Context;
import androidx.annotation.MainThread;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.video.C14001b;
import com.kwad.components.core.video.C14010k;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.components.p890ad.p931k.C13219b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15622j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.m.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13341d extends C13219b implements C13290g.a {

    /* JADX INFO: renamed from: CC */
    private String f56812CC;

    /* JADX INFO: renamed from: CD */
    private AtomicBoolean f56813CD;

    /* JADX INFO: renamed from: CE */
    private boolean f56814CE;

    /* JADX INFO: renamed from: CF */
    private final List<C15622j.a> f56815CF;

    /* JADX INFO: renamed from: CG */
    private final List<Object> f56816CG;

    /* JADX INFO: renamed from: CH */
    private OfflineOnAudioConflictListener f56817CH;
    private Context mContext;
    private KsVideoPlayConfig mVideoPlayConfig;
    private VideoPlayerStatus mVideoPlayerStatus;

    /* JADX INFO: renamed from: nK */
    private boolean f56818nK;

    /* JADX INFO: renamed from: qO */
    private boolean f56819qO;

    /* JADX INFO: renamed from: qQ */
    private C14012m f56820qQ;

    /* JADX INFO: renamed from: uj */
    private C13290g f56821uj;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m61268a(C13341d c13341d, boolean z) {
        c13341d.f56814CE = true;
        return true;
    }

    public C13341d(C13290g c13290g, DetailVideoView detailVideoView) {
        super(c13290g.mAdTemplate, detailVideoView);
        this.f56813CD = new AtomicBoolean(false);
        this.f56814CE = false;
        this.f56818nK = false;
        this.f56815CF = new ArrayList();
        this.f56816CG = new ArrayList();
        this.f56817CH = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.reward.m.d.1
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                C13341d.m61268a(C13341d.this, true);
                if (C13341d.this.f56183Nx != null) {
                    C13341d.this.f56183Nx.setAudioEnabled(false);
                }
                synchronized (C13341d.this.f56815CF) {
                    try {
                        Iterator it = C13341d.this.f56815CF.iterator();
                        while (it.hasNext()) {
                            ((C15622j.a) it.next()).onAudioBeOccupied();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
                synchronized (C13341d.this.f56815CF) {
                    try {
                        Iterator it = C13341d.this.f56815CF.iterator();
                        while (it.hasNext()) {
                            ((C15622j.a) it.next()).onAudioBeReleased();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.f56821uj = c13290g;
        this.mContext = c13290g.mContext;
        this.mVideoPlayConfig = c13290g.mVideoPlayConfig;
        this.mVideoPlayerStatus = this.mAdTemplate.mVideoPlayerStatus;
        this.f56812CC = getVideoUrl();
    }

    private String getVideoUrl() {
        if (m61274lq()) {
            return "";
        }
        return C14010k.m64917j(this.mContext, this.mAdTemplate);
    }

    /* JADX INFO: renamed from: lo */
    public final void m61277lo() {
        if (this.f56813CD.get()) {
            return;
        }
        this.f56813CD.set(true);
        m61270by();
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.reward.m.d.2
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                super.onMediaPlayError(i, i2);
                C13823a.m64115vL().m64142m(C13341d.this.mAdTemplate, i, i2);
            }
        };
        this.f56820qQ = c14012m;
        this.f56183Nx.m64865c(c14012m);
        this.f56183Nx.m64861a(new InterfaceC15171c.e() { // from class: com.kwad.components.ad.reward.m.d.3
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.e
            /* JADX INFO: renamed from: a */
            public final void mo59298a(InterfaceC15171c interfaceC15171c) {
                try {
                    C14962b.m68046LW();
                    if (C14962b.isAppOnForeground()) {
                        C13341d.this.f56183Nx.start();
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        this.f56183Nx.start();
        C13958a.m64675aO(this.mContext).m64676a(this.f56817CH);
    }

    /* JADX INFO: renamed from: by */
    private void m61270by() {
        if (m61274lq()) {
            return;
        }
        this.f56183Nx.m64858a(new C14531b.a(this.mAdTemplate).m67017dQ(this.f56812CC).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67014a(this.mVideoPlayerStatus).m67015b(C14530a.m67005cm(this.mAdTemplate)).m67013IG(), this.mDetailVideoView);
        KsVideoPlayConfig ksVideoPlayConfig = this.mVideoPlayConfig;
        if (ksVideoPlayConfig != null) {
            setAudioEnabled(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.f56183Nx.prepareAsync();
    }

    @Override // com.kwad.components.p890ad.p931k.C13219b, com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void resume() {
        this.f56818nK = false;
        if (!this.f56813CD.get() || this.f56183Nx == null || m61274lq() || C13290g.m61025b(this.f56821uj)) {
            return;
        }
        super.resume();
    }

    @Override // com.kwad.components.p890ad.p931k.C13219b, com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void pause() {
        if (!this.f56813CD.get() || this.f56183Nx == null || m61274lq()) {
            return;
        }
        super.pause();
    }

    private void stop() {
        pause();
        this.f56818nK = true;
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    @Deprecated
    public final void skipToEnd() {
        C14001b c14001b;
        if (!this.f56813CD.get() || (c14001b = this.f56183Nx) == null) {
            return;
        }
        c14001b.onPlayStateChanged(9);
        stop();
    }

    @Override // com.kwad.components.p890ad.p931k.C13219b, com.kwad.components.p890ad.p931k.AbstractC13218a
    @MainThread
    public final void release() {
        super.release();
        C13958a.m64675aO(this.mContext).m64677b(this.f56817CH);
    }

    @Override // com.kwad.components.p890ad.p931k.C13219b, com.kwad.components.p890ad.p931k.AbstractC13218a
    public final long getPlayDuration() {
        if (this.f56813CD.get()) {
            return super.getPlayDuration();
        }
        return 0L;
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void setAudioEnabled(boolean z, boolean z2) {
        this.f56819qO = z;
        if (!this.f56813CD.get() || this.f56183Nx == null) {
            return;
        }
        if (z && z2) {
            C13958a.m64675aO(this.mContext).m64678bd(true);
        }
        this.f56183Nx.setAudioEnabled(z);
    }

    /* JADX INFO: renamed from: a */
    public final void m61275a(C15622j.a aVar) {
        this.f56815CF.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m61276b(C15622j.a aVar) {
        this.f56815CF.remove(aVar);
    }

    /* JADX INFO: renamed from: lp */
    public final void m61278lp() {
        Iterator<Object> it = this.f56816CG.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hp */
    public final void mo61108hp() {
        this.f56814CE = false;
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hq */
    public final void mo61109hq() {
        if (this.f56818nK) {
            return;
        }
        resume();
        if (this.f56819qO || (C13256b.m60898hO() && this.f56814CE)) {
            C13958a.m64675aO(this.mContext).m64678bd(C13256b.m60898hO());
            if (C13256b.m60898hO() && this.f56814CE) {
                this.f56814CE = false;
                this.f56819qO = true;
                setAudioEnabled(true, false);
            } else {
                if (this.f56821uj.f56631sx || !C13958a.m64675aO(this.mContext).m64679wD()) {
                    return;
                }
                this.f56819qO = false;
                setAudioEnabled(false, false);
            }
        }
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hr */
    public final void mo61110hr() {
        pause();
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.a
    /* JADX INFO: renamed from: hs */
    public final void mo61111hs() {
        C14001b c14001b;
        this.f56814CE = false;
        if (!this.f56813CD.get() || (c14001b = this.f56183Nx) == null) {
            return;
        }
        c14001b.m64866d(this.f56820qQ);
        this.f56183Nx.release();
    }

    /* JADX INFO: renamed from: lq */
    private boolean m61274lq() {
        return C15132a.m68925cY(C15136e.m69168eO(this.mAdTemplate));
    }
}
