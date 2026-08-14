package com.kwad.components.core.page.p1027e;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1005n.p1006a.InterfaceC13772a;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.components.core.video.C14001b;
import com.kwad.components.core.video.C14010k;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15622j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.page.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13869a implements InterfaceC13772a {

    /* JADX INFO: renamed from: CC */
    private String f59360CC;

    /* JADX INFO: renamed from: CE */
    private boolean f59361CE = false;

    /* JADX INFO: renamed from: CF */
    private final List<C15622j.a> f59362CF = new ArrayList();

    /* JADX INFO: renamed from: CH */
    private OfflineOnAudioConflictListener f59363CH = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.core.page.e.a.1
        @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
        public final void onAudioBeOccupied() {
            C13869a.m64304a(C13869a.this, true);
            if (C13869a.this.f59364Nx != null) {
                C13869a.this.f59364Nx.setAudioEnabled(false);
            }
            synchronized (C13869a.this.f59362CF) {
                try {
                    Iterator it = C13869a.this.f59362CF.iterator();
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
            synchronized (C13869a.this.f59362CF) {
                try {
                    Iterator it = C13869a.this.f59362CF.iterator();
                    while (it.hasNext()) {
                        ((C15622j.a) it.next()).onAudioBeReleased();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: Nx */
    private C14001b f59364Nx;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private DetailVideoView mDetailVideoView;
    private KsVideoPlayConfig mVideoPlayConfig;
    private VideoPlayerStatus mVideoPlayerStatus;

    /* JADX INFO: renamed from: qO */
    private boolean f59365qO;

    /* JADX INFO: renamed from: qQ */
    private C14012m f59366qQ;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m64304a(C13869a c13869a, boolean z) {
        c13869a.f59361CE = true;
        return true;
    }

    public C13869a(@NonNull final AdTemplate adTemplate, @NonNull DetailVideoView detailVideoView, KsVideoPlayConfig ksVideoPlayConfig) {
        this.mVideoPlayConfig = ksVideoPlayConfig;
        this.mAdTemplate = adTemplate;
        Context context = detailVideoView.getContext();
        this.mContext = context;
        this.mVideoPlayerStatus = adTemplate.mVideoPlayerStatus;
        this.f59360CC = C14010k.m64917j(context, adTemplate);
        this.mDetailVideoView = detailVideoView;
        this.f59364Nx = new C14001b(detailVideoView, adTemplate);
        m64306by();
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.core.page.e.a.2
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                super.onMediaPlayError(i, i2);
                C13823a.m64115vL().m64142m(adTemplate, i, i2);
            }
        };
        this.f59366qQ = c14012m;
        this.f59364Nx.m64865c(c14012m);
        this.f59364Nx.m64861a(new InterfaceC15171c.e() { // from class: com.kwad.components.core.page.e.a.3
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.e
            /* JADX INFO: renamed from: a */
            public final void mo59298a(InterfaceC15171c interfaceC15171c) {
                try {
                    C13869a.this.f59364Nx.start();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        C13958a.m64675aO(this.mContext).m64676a(this.f59363CH);
    }

    /* JADX INFO: renamed from: by */
    private void m64306by() {
        this.f59364Nx.m64858a(new C14531b.a(this.mAdTemplate).m67017dQ(this.f59360CC).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67014a(this.mVideoPlayerStatus).m67015b(C14530a.m67005cm(this.mAdTemplate)).m67013IG(), this.mDetailVideoView);
        KsVideoPlayConfig ksVideoPlayConfig = this.mVideoPlayConfig;
        if (ksVideoPlayConfig != null) {
            setAudioEnabled(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.f59364Nx.prepareAsync();
    }

    private void resume() {
        this.f59364Nx.resume();
    }

    private void pause() {
        SceneImpl sceneImpl;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.mXiaomiAppStoreDetailViewOpen && (sceneImpl = adTemplate.mAdScene) != null && sceneImpl.getAdStyle() == 2) {
            return;
        }
        this.f59364Nx.pause();
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m64307a(InterfaceC14011l interfaceC14011l) {
        if (interfaceC14011l == null) {
            return;
        }
        this.f59364Nx.m64865c(interfaceC14011l);
    }

    @MainThread
    /* JADX INFO: renamed from: b */
    public final void m64308b(InterfaceC14011l interfaceC14011l) {
        if (interfaceC14011l == null) {
            return;
        }
        this.f59364Nx.m64866d(interfaceC14011l);
    }

    @MainThread
    public final void release() {
        C14001b c14001b = this.f59364Nx;
        if (c14001b != null) {
            c14001b.clear();
            this.f59364Nx.release();
        }
        C13958a.m64675aO(this.mContext).m64677b(this.f59363CH);
    }

    @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
    /* JADX INFO: renamed from: hk */
    public final void mo61101hk() {
        this.f59361CE = false;
        if (this.f59364Nx.m64867xm() == null) {
            m64306by();
        }
    }

    @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
    /* JADX INFO: renamed from: c */
    public final void mo61099c(AbstractC13916f abstractC13916f) {
        resume();
    }

    @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
    /* JADX INFO: renamed from: d */
    public final void mo61100d(AbstractC13916f abstractC13916f) {
        pause();
    }

    @Override // com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
    /* JADX INFO: renamed from: hl */
    public final void mo61102hl() {
        this.f59361CE = false;
        C14001b c14001b = this.f59364Nx;
        if (c14001b != null) {
            c14001b.m64866d(this.f59366qQ);
            this.f59364Nx.release();
        }
    }

    private void setAudioEnabled(boolean z, boolean z2) {
        this.f59365qO = z;
        this.f59364Nx.setAudioEnabled(z);
    }
}
