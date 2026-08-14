package com.kwad.components.p890ad.nativead.p934b;

import android.text.TextUtils;
import android.widget.ImageView;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.C15142b;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13227b extends C13223a {

    /* JADX INFO: renamed from: ea */
    private ImageView f56254ea;

    /* JADX INFO: renamed from: eb */
    private C15142b f56255eb;

    /* JADX INFO: renamed from: ec */
    private Runnable f56256ec = new Runnable() { // from class: com.kwad.components.ad.nativead.b.b.2
        @Override // java.lang.Runnable
        public final void run() {
            C14445a.m66651d(C13227b.this.f56254ea, C13227b.this.f56255eb.getWidth(), C13227b.this.f56255eb.getHeight());
            C13227b.this.f56254ea.setImageDrawable(null);
            KSImageLoader.loadImage(C13227b.this.f56254ea, C13227b.this.f56255eb.getUrl(), C13227b.this.f56229pW.mAdTemplate);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56254ea = (ImageView) findViewById(C14385R.id.ksad_video_first_frame);
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C15142b c15142bM68845bA = C15132a.m68845bA(C15136e.m69168eO(this.f56229pW.mAdTemplate));
        this.f56255eb = c15142bM68845bA;
        if (TextUtils.isEmpty(c15142bM68845bA.getUrl())) {
            return;
        }
        getRootView().post(this.f56256ec);
        this.f56254ea.setVisibility(0);
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.b.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                if (C13227b.this.f56254ea.getVisibility() == 0) {
                    C13227b.this.f56254ea.setVisibility(8);
                }
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        getRootView().removeCallbacks(this.f56256ec);
    }
}
