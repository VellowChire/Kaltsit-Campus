package com.kwad.components.p890ad.nativead.p934b;

import android.view.View;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.sdk.C14385R;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13235j extends C13223a {

    /* JADX INFO: renamed from: qy */
    private View f56289qy;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56289qy = findViewById(C14385R.id.ksad_video_error_container);
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f56289qy.setVisibility(8);
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.j.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                C13235j.this.m60694fO();
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fO */
    public void m60694fO() {
        if (this.f56289qy.getVisibility() == 0) {
            return;
        }
        this.f56289qy.setVisibility(0);
    }
}
