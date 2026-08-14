package com.kwad.components.p890ad.draw.presenter;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.components.p890ad.draw.p903c.C13072a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.C15142b;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13076b extends C13069a {

    /* JADX INFO: renamed from: ea */
    private ImageView f55147ea;

    /* JADX INFO: renamed from: eb */
    private C15142b f55148eb;
    private InterfaceC14011l mVideoPlayStateListener = new C14012m() { // from class: com.kwad.components.ad.draw.presenter.b.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlaying() {
            super.onMediaPlaying();
            if (C13076b.this.f55147ea.getVisibility() == 0) {
                C13076b.this.f55147ea.setVisibility(8);
            }
        }
    };

    /* JADX INFO: renamed from: ec */
    private Runnable f55149ec = new Runnable() { // from class: com.kwad.components.ad.draw.presenter.b.2
        @Override // java.lang.Runnable
        public final void run() {
            int width = C13076b.this.getRootView().getWidth();
            ViewGroup.LayoutParams layoutParams = C13076b.this.f55147ea.getLayoutParams();
            int width2 = C13076b.this.f55148eb.getWidth();
            int height = C13076b.this.f55148eb.getHeight();
            if (width2 == 0 || height == 0 || height > width2) {
                layoutParams.width = -1;
                layoutParams.height = -1;
                C13076b.this.f55147ea.setLayoutParams(layoutParams);
            } else {
                layoutParams.width = width;
                layoutParams.height = (int) ((height / (width2 * 1.0f)) * width);
                C13076b.this.f55147ea.setLayoutParams(layoutParams);
                C13076b.this.f55147ea.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
            C13076b.this.f55147ea.setImageDrawable(null);
            KSImageLoader.loadImage(C13076b.this.f55147ea, C13076b.this.f55148eb.getUrl(), C13076b.this.f55094dQ.mAdTemplate);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55147ea = (ImageView) findViewById(C14385R.id.ksad_video_first_frame);
    }

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C15142b c15142bM68845bA = C15132a.m68845bA(C15136e.m69168eO(this.f55094dQ.mAdTemplate));
        this.f55148eb = c15142bM68845bA;
        if (TextUtils.isEmpty(c15142bM68845bA.getUrl())) {
            return;
        }
        getRootView().post(this.f55149ec);
        this.f55147ea.setVisibility(0);
        C13072a c13072a = this.f55094dQ.f55097dS;
        if (c13072a != null) {
            c13072a.mo60550b(this.mVideoPlayStateListener);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        getRootView().removeCallbacks(this.f55149ec);
        C13072a c13072a = this.f55094dQ.f55097dS;
        if (c13072a != null) {
            c13072a.mo60549a(this.mVideoPlayStateListener);
        }
    }
}
