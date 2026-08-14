package com.kwad.components.core.innerEc.live.p989b.p992c;

import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.widget.swipe.HorizontalSwipeLayout;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13669f extends C13661a {

    /* JADX INFO: renamed from: Wf */
    private HorizontalSwipeLayout f58998Wf;

    /* JADX INFO: renamed from: Wg */
    private final HorizontalSwipeLayout.InterfaceC15654a f58999Wg = new HorizontalSwipeLayout.InterfaceC15654a() { // from class: com.kwad.components.core.innerEc.live.b.c.f.1
        @Override // com.kwad.sdk.widget.swipe.HorizontalSwipeLayout.InterfaceC15654a
        /* JADX INFO: renamed from: sh */
        public final void mo63609sh() {
            if (C13669f.this.f58883Ub.f58903US != null) {
                C13669f.this.f58883Ub.f58903US.m63491ry();
            }
        }

        @Override // com.kwad.sdk.widget.swipe.HorizontalSwipeLayout.InterfaceC15654a
        /* JADX INFO: renamed from: si */
        public final void mo63610si() {
            if (C13669f.this.f58883Ub.f58903US != null) {
                C13669f.this.f58883Ub.f58903US.m63492rz();
            }
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f58998Wf = (HorizontalSwipeLayout) findViewById(C14385R.id.ksad_live_horizontal_swipe_layout);
    }

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f58998Wf.m71536a(this.f58999Wg);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f58998Wf.m71537b(this.f58999Wg);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
    }
}
