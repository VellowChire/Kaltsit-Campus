package com.kwad.components.core.innerEc.live.p989b.p992c;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.p994d.C13698b;
import com.kwad.components.core.innerEc.live.p994d.InterfaceC13697a;
import com.kwad.components.core.innerEc.live.video.p1000a.InterfaceC13726c;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.info.IHostLivePlayerState;
import com.kwad.sdk.utils.C15550ae;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13667d extends C13661a {

    /* JADX INFO: renamed from: UR */
    private C13698b f58950UR;

    /* JADX INFO: renamed from: VB */
    private boolean f58951VB;

    /* JADX INFO: renamed from: VC */
    private boolean f58952VC;

    /* JADX INFO: renamed from: VD */
    private final InterfaceC13726c f58953VD = new InterfaceC13726c() { // from class: com.kwad.components.core.innerEc.live.b.c.d.1
        @Override // com.kwad.components.offline.api.core.adInnerEc.fullAdLive.listener.IHostLivePlayerStateChangeListener
        public final void onStateChange(@NonNull IHostLivePlayerState iHostLivePlayerState) {
            if (iHostLivePlayerState == IHostLivePlayerState.PLAYING) {
                C13667d.m63570a(C13667d.this, true);
            }
        }
    };

    /* JADX INFO: renamed from: VE */
    private final InterfaceC13697a f58954VE = new InterfaceC13697a() { // from class: com.kwad.components.core.innerEc.live.b.c.d.2
        @Override // com.kwad.components.core.innerEc.live.p994d.InterfaceC13697a
        /* JADX INFO: renamed from: sd */
        public final void mo63573sd() {
            C15550ae.m70826W(C13667d.this.getContext(), "直播间加载失败，请稍后重试");
            C13667d.this.getActivity().finish();
        }

        @Override // com.kwad.components.core.innerEc.live.p994d.InterfaceC13697a
        /* JADX INFO: renamed from: aE */
        public final void mo63572aE() {
            C13667d.m63571b(C13667d.this, true);
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63570a(C13667d c13667d, boolean z) {
        c13667d.f58951VB = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m63571b(C13667d c13667d, boolean z) {
        c13667d.f58952VC = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13662b c13662b = this.f58883Ub;
        this.f58950UR = c13662b.f58902UR;
        c13662b.f58894UI.m63782a(this.f58953VD);
        this.f58950UR.m63734a(this.f58954VE);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f58950UR.m63735b(this.f58954VE);
        this.f58883Ub.f58894UI.m63784b(this.f58953VD);
    }
}
