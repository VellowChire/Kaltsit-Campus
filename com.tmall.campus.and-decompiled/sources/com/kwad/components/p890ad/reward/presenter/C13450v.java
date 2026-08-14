package com.kwad.components.p890ad.reward.presenter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.LayoutRes;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C13450v extends C13385b {

    /* JADX INFO: renamed from: xT */
    private DetailVideoView f57648xT;

    /* JADX INFO: renamed from: xU */
    private ViewGroup f57649xU;

    /* JADX INFO: renamed from: xV */
    private FrameLayout f57650xV;

    /* JADX INFO: renamed from: xW */
    private ImageView f57651xW;

    /* JADX INFO: renamed from: xX */
    private ViewGroup.LayoutParams f57652xX = null;

    /* JADX INFO: renamed from: kf */
    private C14012m f57647kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.v.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            C13450v.this.f57648xT.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.v.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    C13450v.this.f57648xT.setVisibility(0);
                }
            }, 200L);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57648xT = (DetailVideoView) findViewById(C14385R.id.ksad_video_player);
        this.f57649xU = (ViewGroup) findViewById(C14385R.id.ksad_play_right_area);
        this.f57651xW = (ImageView) findViewById(C14385R.id.ksad_play_right_area_bg_img);
        this.f57650xV = (FrameLayout) findViewById(C14385R.id.ksad_play_right_area_container);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m62123jh();
        ViewGroup.LayoutParams layoutParams = this.f57648xT.getLayoutParams();
        if (layoutParams != null) {
            this.f57652xX = new ViewGroup.LayoutParams(layoutParams);
        }
        this.f57143uj.f56633sz.m61281a(this.f57647kf);
        m62124ji();
    }

    /* JADX INFO: renamed from: jh */
    private void m62123jh() {
    }

    /* JADX INFO: renamed from: ji */
    private void m62124ji() {
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        getContext();
        boolean z = !C15564as.m71004VM();
        boolean zM68861bQ = C15132a.m68861bQ(adInfoM69168eO);
        boolean z2 = C15132a.m68917cQ(adInfoM69168eO) && C13256b.m60908hY();
        boolean z3 = C13290g.m61014R(this.f57143uj.mAdTemplate) || C13290g.m61015S(this.f57143uj.mAdTemplate) || zM68861bQ || z2;
        if (z && z3) {
            this.f57649xU.setVisibility(z2 ? 4 : 0);
            if (zM68861bQ) {
                this.f57651xW.setVisibility(8);
                m62122am(C14385R.layout.ksad_playable_end_info);
            } else {
                m62122am(C14385R.layout.ksad_activity_apk_info_landscape);
            }
            if (!C15132a.m68875be(adInfoM69168eO)) {
                this.f57648xT.updateTextureViewGravity(17);
                return;
            } else {
                this.f57648xT.updateTextureViewGravity(21);
                return;
            }
        }
        this.f57649xU.setVisibility(8);
    }

    /* JADX INFO: renamed from: am */
    private void m62122am(@LayoutRes int i) {
        this.f57650xV.addView(C15668m.m71590a(getContext(), i, this.f57650xV, false), -1, -1);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        DetailVideoView detailVideoView;
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f57647kf);
        if (this.f57652xX == null || (detailVideoView = this.f57648xT) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = detailVideoView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.LayoutParams layoutParams2 = this.f57652xX;
            layoutParams.width = layoutParams2.width;
            layoutParams.height = layoutParams2.height;
            this.f57648xT.setLayoutParams(layoutParams);
        }
        DetailVideoView detailVideoView2 = this.f57648xT;
        if (detailVideoView2 != null) {
            detailVideoView2.setVisibility(4);
        }
        this.f57652xX = null;
    }
}
