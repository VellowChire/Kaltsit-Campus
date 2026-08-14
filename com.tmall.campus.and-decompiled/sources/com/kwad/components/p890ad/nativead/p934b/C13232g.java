package com.kwad.components.p890ad.nativead.p934b;

import android.widget.ImageView;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13232g extends C13223a {

    /* JADX INFO: renamed from: qs */
    private ImageView f56277qs;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_video_cover_image);
        this.f56277qs = imageView;
        C13223a.m60617a(imageView, "NativePlayEndCoverPresenter R.id.ksad_video_cover_image is null");
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.g.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                C13232g.this.m60673fM();
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                C13232g.this.m60674fN();
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
        this.f56277qs.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fM */
    public void m60673fM() {
        KSImageLoader.loadImage(this.f56277qs, C15132a.m68817aa(C15136e.m69168eO(this.f56229pW.mAdTemplate)), this.f56229pW.mAdTemplate);
        this.f56277qs.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fN */
    public void m60674fN() {
        if (this.f56277qs.getVisibility() == 0) {
            this.f56277qs.setVisibility(8);
        }
    }
}
