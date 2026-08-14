package com.kwad.components.p890ad.splashscreen.p969d;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.components.p890ad.p931k.C13219b;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.C15622j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13493a extends C13219b implements InterfaceC15067c {

    /* JADX INFO: renamed from: CC */
    private String f57869CC;

    /* JADX INFO: renamed from: CF */
    private final List<C15622j.a> f57870CF;

    /* JADX INFO: renamed from: CH */
    private OfflineOnAudioConflictListener f57871CH;

    /* JADX INFO: renamed from: HI */
    public int f57872HI;

    /* JADX INFO: renamed from: KN */
    private boolean f57873KN;

    /* JADX INFO: renamed from: KO */
    public long f57874KO;
    private Context mContext;
    private KsVideoPlayConfig mVideoPlayConfig;
    private VideoPlayerStatus mVideoPlayerStatus;

    /* JADX INFO: renamed from: qO */
    private boolean f57875qO;

    public C13493a(@NonNull AdTemplate adTemplate, @NonNull final DetailVideoView detailVideoView, KsVideoPlayConfig ksVideoPlayConfig) {
        super(adTemplate, detailVideoView);
        this.f57870CF = new ArrayList();
        this.f57871CH = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.splashscreen.d.a.1
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                synchronized (C13493a.this.f57870CF) {
                    try {
                        Iterator it = C13493a.this.f57870CF.iterator();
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
                synchronized (C13493a.this.f57870CF) {
                    try {
                        Iterator it = C13493a.this.f57870CF.iterator();
                        while (it.hasNext()) {
                            ((C15622j.a) it.next()).onAudioBeReleased();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.mVideoPlayConfig = ksVideoPlayConfig;
        this.mContext = detailVideoView.getContext();
        String strM68876bf = C15132a.m68876bf(C15136e.m69168eO(adTemplate));
        this.mVideoPlayerStatus = adTemplate.mVideoPlayerStatus;
        C15136e.m69168eO(adTemplate);
        this.f57872HI = C13501h.m62321aj(adTemplate) ? 2 : 1;
        File fileM68332cO = C15000a.m68327Lx().m68332cO(strM68876bf);
        if (fileM68332cO != null && fileM68332cO.exists()) {
            this.f57869CC = fileM68332cO.getAbsolutePath();
        }
        this.f56183Nx.m64861a(new InterfaceC15171c.e() { // from class: com.kwad.components.ad.splashscreen.d.a.2
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.e
            /* JADX INFO: renamed from: a */
            public final void mo59298a(InterfaceC15171c interfaceC15171c) {
                C14994c.m68247d("SplashPlayModule", " onPrepared");
                detailVideoView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.d.a.2.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        C13505b.m62406mv();
                        AdTemplate adTemplate2 = C13493a.this.mAdTemplate;
                        C13493a c13493a = C13493a.this;
                        C13505b.m62371a(adTemplate2, 1, c13493a.f57872HI, 2, jElapsedRealtime - c13493a.f57874KO, jElapsedRealtime - c13493a.mAdTemplate.showTime);
                        boolean zM71318a = C15609cb.m71318a(detailVideoView, 50, true);
                        C14994c.m68247d("SplashPlayModule", " onPrepared" + zM71318a);
                        if (zM71318a) {
                            C13493a.this.f56183Nx.start();
                        }
                    }
                });
            }
        });
        C13958a.m64675aO(this.mContext).m64676a(this.f57871CH);
    }

    public final long getCurrentPosition() {
        return this.f56183Nx.getCurrentPosition();
    }

    /* JADX INFO: renamed from: by */
    private void m62297by() {
        C14531b c14531bM67013IG = new C14531b.a(this.mAdTemplate).m67014a(this.mVideoPlayerStatus).m67017dQ(this.f57869CC).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67015b(C14530a.m67005cm(this.mAdTemplate)).m67013IG();
        this.f57874KO = SystemClock.elapsedRealtime();
        C13505b.m62406mv();
        C13505b.m62405k(this.mAdTemplate, 1, this.f57872HI);
        this.f56183Nx.m64858a(c14531bM67013IG, this.mDetailVideoView);
        KsVideoPlayConfig ksVideoPlayConfig = this.mVideoPlayConfig;
        if (ksVideoPlayConfig != null) {
            setAudioEnabled(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.f56183Nx.prepareAsync();
    }

    @Override // com.kwad.components.p890ad.p931k.C13219b, com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void resume() {
        super.resume();
        if (this.f57875qO && this.f57873KN) {
            C13958a.m64675aO(this.mContext).m64678bd(false);
            if (C13958a.m64675aO(this.mContext).m64679wD()) {
                this.f57875qO = false;
                setAudioEnabled(false, false);
            }
        }
    }

    @Override // com.kwad.components.p890ad.p931k.C13219b, com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void release() {
        super.release();
        C13958a.m64675aO(this.mContext).m64677b(this.f57871CH);
    }

    /* JADX INFO: renamed from: ah */
    public final void m62301ah(boolean z) {
        this.f57873KN = true;
    }

    /* JADX INFO: renamed from: nQ */
    public final void m62303nQ() {
        if (this.f56183Nx.m64867xm() == null) {
            m62297by();
        }
        this.f56183Nx.start();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void setAudioEnabled(boolean z, boolean z2) {
        this.f57875qO = z;
        if (z && z2) {
            C13958a.m64675aO(this.mContext).m64678bd(true);
        }
        this.f56183Nx.setAudioEnabled(z);
    }

    /* JADX INFO: renamed from: a */
    public final void m62300a(C15622j.a aVar) {
        this.f57870CF.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m62302b(C15622j.a aVar) {
        this.f57870CF.remove(aVar);
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        resume();
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        pause();
    }
}
